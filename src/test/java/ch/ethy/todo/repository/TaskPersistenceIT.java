package ch.ethy.todo.repository;

import static org.assertj.core.api.Assertions.assertThat;

import ch.ethy.todo.IntegrationTest;
import ch.ethy.todo.domain.Recurrence;
import ch.ethy.todo.domain.RecurrenceUnit;
import ch.ethy.todo.domain.Task;
import ch.ethy.todo.domain.TaskList;
import ch.ethy.todo.domain.TaskState;
import ch.ethy.todo.domain.TaskZone;
import ch.ethy.todo.domain.User;
import java.time.Instant;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MySQLContainer;

/**
 * Hibernate validating the entities against the real migration is the point: the schema is
 * hand-written, so nothing else catches it drifting from the mappings.
 *
 * <p>{@code @DataJpaTest} rather than {@code @SpringBootTest}: the full context would reach for the
 * IdP's issuer metadata at startup.
 */
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class TaskPersistenceIT {

  private static final MySQLContainer<?> MYSQL = IntegrationTest.MYSQL;

  @DynamicPropertySource
  static void datasource(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.url", MYSQL::getJdbcUrl);
    registry.add("spring.datasource.username", MYSQL::getUsername);
    registry.add("spring.datasource.password", MYSQL::getPassword);
    registry.add("spring.jpa.hibernate.ddl-auto", () -> "validate");
    registry.add("spring.flyway.enabled", () -> "true");
  }

  @Autowired private jakarta.persistence.EntityManager entityManager;
  @Autowired private UserRepository users;
  @Autowired private TaskListRepository lists;
  @Autowired private TaskRepository tasks;

  private User owner;
  private TaskList inbox;

  /**
   * The domain treats two topics as one when the strings are equal, and nothing in Java says which
   * collation makes that true of the column as well - it just is, and a later migration could
   * quietly make it false. Anything that folds at all would let the domain keep two spellings the
   * key calls one, and the second insert would be refused with the write lost - silently, on the
   * path a capture takes.
   *
   * <p>Only a code-point comparison has nothing to enumerate. Every alternative folds something,
   * and the last round of this was spent discovering that the list is longer than it looks.
   */
  @Test
  @DisplayName("the label column is collated so that equal strings, and only those, are one topic")
  void labelIdentityIsExact() {
    Object collation =
        entityManager
            .createNativeQuery(
                """
                select collation_name from information_schema.columns
                where table_schema = database()
                  and table_name = 'task_label' and column_name = 'label'
                """)
            .getSingleResult();

    assertThat(collation).isEqualTo("utf8mb4_0900_bin");
  }

  @BeforeEach
  void setUp() {
    owner = users.save(new User("idp-subject-1", "fabian@example.com", "Fabian"));
    inbox = new TaskList(owner, "Inbox");
    inbox.markAsInbox();
    inbox = lists.save(inbox);
  }

  @Test
  @DisplayName("a user is found by their IdP subject")
  void findByExternalId() {
    assertThat(users.findByExternalId("idp-subject-1")).contains(owner);
    assertThat(users.findByExternalId("nobody")).isEmpty();
  }

  @Test
  @DisplayName("the inbox is findable, because a capture-only client cannot choose a list")
  void findsInbox() {
    assertThat(lists.findByOwnerAndInboxIsTrue(owner)).contains(inbox);
  }

  @Test
  @DisplayName("a task survives a round trip with its zone and state intact")
  void roundTrip() {
    Task task = new Task("Renew passport", TaskZone.OPPORTUNITY_NOW, java.time.Instant.now());
    task.notes("Check the photo requirements");
    task.dueDate(LocalDate.of(2026, 12, 1));
    inbox.add(task);
    tasks.saveAndFlush(task);

    Task loaded = tasks.findById(task.id()).orElseThrow();
    assertThat(loaded.title()).isEqualTo("Renew passport");
    assertThat(loaded.notes()).isEqualTo("Check the photo requirements");
    assertThat(loaded.zone()).isEqualTo(TaskZone.OPPORTUNITY_NOW);
    assertThat(loaded.state()).isEqualTo(TaskState.TODO);
    assertThat(loaded.dueDate()).isEqualTo(LocalDate.of(2026, 12, 1));
    assertThat(loaded.createdAt()).isNotNull();
  }

  @Test
  @DisplayName("a task keeps how often it repeats, and one that does not repeat reads back so")
  void recurrenceRoundTrip() {
    Task repeating =
        new Task("Water the plants", TaskZone.OPPORTUNITY_NOW, java.time.Instant.now());
    repeating.recurrence(new Recurrence(2, RecurrenceUnit.WEEKS));
    Task once = new Task("Renew passport", TaskZone.OPPORTUNITY_NOW, java.time.Instant.now());
    inbox.add(repeating);
    inbox.add(once);
    tasks.saveAndFlush(repeating);
    tasks.saveAndFlush(once);
    entityManager.clear();

    assertThat(tasks.findById(repeating.id()).orElseThrow().recurrence())
        .isEqualTo(new Recurrence(2, RecurrenceUnit.WEEKS));
    assertThat(tasks.findById(once.id()).orElseThrow().recurrence()).isNull();
  }

  @Test
  @DisplayName("emoji survive, which they did not under the old 3-byte utf8 schema")
  void utf8mb4() {
    Task task = new Task("Buy 🎂 for the party", TaskZone.CRITICAL_NOW, java.time.Instant.now());
    inbox.add(task);
    tasks.saveAndFlush(task);

    assertThat(tasks.findById(task.id()).orElseThrow().title()).isEqualTo("Buy 🎂 for the party");
  }

  /**
   * The domain counts characters, the column bytes, and utf8mb4 spends up to four on one. So the
   * column has to hold the limit in the widest characters there are, not in the ones a test types.
   */
  @Test
  @DisplayName("notes as long as the domain allows fit the column, in four-byte characters")
  void longestNotesFit() {
    String notes = "😀".repeat(Task.MAX_NOTES_LENGTH);
    Task task = new Task("Decide on the rain sensor", TaskZone.OVER_THE_HORIZON, Instant.now());
    task.notes(notes);
    inbox.add(task);
    tasks.saveAndFlush(task);
    entityManager.clear();

    assertThat(tasks.findById(task.id()).orElseThrow().notes()).isEqualTo(notes);
  }

  @Test
  @DisplayName("completed tasks drop off the board unless asked for")
  void completedTasksAreHidden() {
    Task task = new Task("Take out the bins", TaskZone.CRITICAL_NOW, java.time.Instant.now());
    inbox.add(task);
    tasks.saveAndFlush(task);

    assertThat(tasks.findOnBoard(owner, false)).hasSize(1);

    task.complete(LocalDate.now(), java.time.Instant.now());
    tasks.saveAndFlush(task);

    assertThat(tasks.findOnBoard(owner, false)).isEmpty();
    assertThat(tasks.findOnBoard(owner, true)).hasSize(1);
  }

  @Test
  @DisplayName("the board comes back ordered by zone urgency")
  void orderedByZoneUrgency() {
    Task horizon = new Task("Learn the cello", TaskZone.OVER_THE_HORIZON, java.time.Instant.now());
    Task critical = new Task("File the tax return", TaskZone.CRITICAL_NOW, java.time.Instant.now());
    Task opportunity =
        new Task("Book a haircut", TaskZone.OPPORTUNITY_NOW, java.time.Instant.now());

    inbox.add(horizon);
    inbox.add(critical);
    inbox.add(opportunity);
    tasks.saveAllAndFlush(java.util.List.of(horizon, critical, opportunity));

    assertThat(tasks.findOnBoard(owner, false))
        .extracting(Task::zone)
        .containsExactly(
            TaskZone.CRITICAL_NOW, TaskZone.OPPORTUNITY_NOW, TaskZone.OVER_THE_HORIZON);
  }

  @Test
  @DisplayName("a shared list is visible to the member but a private one is not")
  void sharing() {
    User other = users.save(new User("idp-subject-2", "someone@example.com", "Someone"));
    TaskList private_ = lists.save(new TaskList(owner, "Private"));

    inbox.share(other);
    lists.saveAndFlush(inbox);

    assertThat(lists.findAllAccessibleBy(other))
        .extracting(TaskList::name)
        .containsExactly("Inbox");
    assertThat(lists.findAllAccessibleBy(owner))
        .extracting(TaskList::name)
        .containsExactlyInAnyOrder("Inbox", "Private");
    assertThat(private_.isAccessibleBy(other)).isFalse();
  }
}
