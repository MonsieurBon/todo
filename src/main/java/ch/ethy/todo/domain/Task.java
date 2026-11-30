package ch.ethy.todo.domain;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.text.Normalizer;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(
    name = "task",
    indexes = @Index(name = "idx_task_list_zone_state", columnList = "task_list_id, zone, state"),
    uniqueConstraints =
        @UniqueConstraint(
            name = "uq_task_list_client_ref",
            columnNames = {"task_list_id", "client_ref"}))
public class Task {

  public static final int MAX_TITLE_LENGTH = 255;
  public static final int MAX_LABEL_LENGTH = 64;
  public static final int MAX_CLIENT_REF_LENGTH = 64;

  public static final int MAX_NOTES_LENGTH = 100_000;

  /** The last day a MySQL {@code DATE} holds. */
  public static final LocalDate LAST_DATE = LocalDate.of(9999, 12, 31);

  /** Letters, digits and hyphens. Anything else is refused rather than rewritten. */
  private static final Pattern ALLOWED = Pattern.compile("[\\p{L}\\p{Nd}-]+");

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "task_list_id", nullable = false)
  private TaskList taskList;

  /**
   * Set by the web app for offline captures. A replayed create cannot tell a lost request from a
   * lost response; matching on this turns the second one into a lookup instead of a duplicate.
   */
  @Column(name = "client_ref", length = MAX_CLIENT_REF_LENGTH, updatable = false)
  private String clientRef;

  @Column(nullable = false, length = MAX_TITLE_LENGTH)
  private String title;

  @Column(columnDefinition = "mediumtext")
  private String notes;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 32)
  private TaskZone zone;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 16)
  private TaskState state = TaskState.TODO;

  @Column(name = "defer_until")
  private LocalDate deferUntil;

  @Column(name = "due_date")
  private LocalDate dueDate;

  @Embedded private Recurrence recurrence;

  /** Strings rather than an entity: a label with an owner has no clean answer on a shared list. */
  @ElementCollection(fetch = FetchType.LAZY)
  @CollectionTable(name = "task_label", joinColumns = @JoinColumn(name = "task_id"))
  @Column(name = "label", nullable = false, length = MAX_LABEL_LENGTH)
  private Set<String> labels = new LinkedHashSet<>();

  /** Manual ordering within a zone. Lower sorts first. */
  @Column(name = "sort_order", nullable = false)
  private int position;

  @Column(name = "last_reviewed_at")
  private Instant lastReviewedAt;

  @CreationTimestamp
  @Column(name = "created_at", nullable = false, updatable = false)
  private Instant createdAt;

  @UpdateTimestamp
  @Column(name = "updated_at", nullable = false)
  private Instant updatedAt;

  protected Task() {
    // for JPA
  }

  /** Choosing the zone is the attention a review asks for, as {@link #moveTo} is. */
  public Task(String title, TaskZone zone, Instant capturedAt) {
    title(title);
    placeIn(zone);
    this.lastReviewedAt = capturedAt;
  }

  public Long id() {
    return id;
  }

  public TaskList taskList() {
    return taskList;
  }

  void assignTo(TaskList taskList) {
    this.taskList = taskList;
  }

  public String clientRef() {
    return clientRef;
  }

  /** Blank is treated as absent: an empty string would deduplicate every task against itself. */
  public void clientRef(String clientRef) {
    mustBeOpen();
    this.clientRef =
        clientRef == null || clientRef.isBlank()
            ? null
            : Lengths.atMost(MAX_CLIENT_REF_LENGTH, "A client reference", clientRef.trim());
  }

  public int position() {
    return position;
  }

  public void position(int position) {
    mustBeOpen();
    this.position = position;
  }

  public Instant lastReviewedAt() {
    return lastReviewedAt;
  }

  public Instant createdAt() {
    return createdAt;
  }

  public Instant updatedAt() {
    return updatedAt;
  }

  public String title() {
    return title;
  }

  public final void title(String title) {
    mustBeOpen();
    if (title == null || title.isBlank()) {
      throw new IllegalArgumentException("A task needs a title");
    }
    this.title = Lengths.atMost(MAX_TITLE_LENGTH, "A task title", title.trim());
  }

  public String notes() {
    return notes;
  }

  public void notes(String notes) {
    mustBeOpen();
    this.notes = notes == null ? null : Lengths.atMost(MAX_NOTES_LENGTH, "Notes", notes);
  }

  public TaskZone zone() {
    return zone;
  }

  public TaskState state() {
    return state;
  }

  public LocalDate deferUntil() {
    return deferUntil;
  }

  public LocalDate dueDate() {
    return dueDate;
  }

  public void dueDate(LocalDate dueDate) {
    mustBeOpen();
    if (dueDate != null && dueDate.isAfter(LAST_DATE)) {
      throw new IllegalArgumentException("Cannot be due beyond " + LAST_DATE + ": " + dueDate);
    }
    this.dueDate = dueDate;
  }

  public Recurrence recurrence() {
    return recurrence;
  }

  /** Null for a task that does not repeat. Not a review: it says nothing about where it belongs. */
  public void recurrence(Recurrence recurrence) {
    mustBeOpen();
    this.recurrence = recurrence;
  }

  public boolean isOpen() {
    return state == TaskState.TODO;
  }

  /** Refuses any change to a completed task; {@link #reopen()} is the way back. */
  private void mustBeOpen() {
    if (!isOpen()) {
      throw new TaskCompletedException(
          "Task " + id + " is completed; reopen it before changing it");
    }
  }

  /**
   * A repeating task hands its setting on to the copy this returns, so completing it again - a
   * replayed request - finds nothing left to copy, and reopening it does not bring the setting
   * back. The copy belongs in this task's list; adding it there is the caller's.
   */
  public Optional<Task> complete(LocalDate today, Instant now) {
    Task next = recurrence == null ? null : nextOccurrence(today, now);
    this.state = TaskState.DONE;
    this.deferUntil = null;
    this.recurrence = null;
    return Optional.ofNullable(next);
  }

  /**
   * A due date carries the schedule, and how long the copy can stay hidden is the user's to decide;
   * without one, hiding it for an interval is what makes it come back when it is next due.
   */
  private Task nextOccurrence(LocalDate today, Instant now) {
    Task next = new Task(title, zone, now);
    next.notes = notes;
    next.labels.addAll(labels);
    next.recurrence = recurrence;
    if (dueDate != null) {
      next.dueDate = recurrence.after(dueDate);
      if (next.dueDate.isAfter(LAST_DATE)) {
        throw new TaskStateException(
            "repeat_out_of_range",
            "Task " + id + " would next be due beyond " + LAST_DATE + "; move its due date first");
      }
    } else {
      next.deferUntil = recurrence.after(today);
    }
    return next;
  }

  public void reopen() {
    this.state = TaskState.TODO;
  }

  /** Deciding where a task belongs is the attention a review asks for, so it counts as one. */
  public void moveTo(TaskZone zone, Instant decidedAt) {
    mustBeOpen();
    placeIn(zone);
    this.deferUntil = null;
    this.lastReviewedAt = decidedAt;
  }

  private void placeIn(TaskZone zone) {
    if (zone == null) {
      throw new IllegalArgumentException("A task needs a zone");
    }
    this.zone = zone;
  }

  /** Deciding when to see a task again counts as a review, as moving it does. */
  public void deferUntil(LocalDate until, LocalDate today, Instant decidedAt) {
    mustBeOpen();
    if (until == null) {
      throw new IllegalArgumentException("A deferral needs a date");
    }
    if (until.isBefore(today)) {
      throw new IllegalArgumentException("Cannot defer into the past: " + until);
    }
    if (until.isAfter(LAST_DATE)) {
      throw new IllegalArgumentException("Cannot defer beyond " + LAST_DATE + ": " + until);
    }
    this.deferUntil = until;
    this.lastReviewedAt = decidedAt;
  }

  /** Deciding to see a task now is a review, as deciding when to see it again is. */
  public void undefer(Instant decidedAt) {
    mustBeOpen();
    this.deferUntil = null;
    this.lastReviewedAt = decidedAt;
  }

  public boolean isVisibleOn(LocalDate today) {
    return deferredUntil(today) == null;
  }

  /** The date that still hides this task; none once it has come, though nothing clears it. */
  public LocalDate deferredUntil(LocalDate today) {
    return deferUntil != null && deferUntil.isAfter(today) ? deferUntil : null;
  }

  public Set<String> labels() {
    return java.util.Collections.unmodifiableSet(labels);
  }

  public void addLabel(String label) {
    mustBeOpen();
    labels.add(normaliseLabel(label));
  }

  public void removeLabel(String label) {
    mustBeOpen();
    labels.remove(normaliseLabel(label));
  }

  public boolean hasLabel(String label) {
    return labels.contains(normaliseLabel(label));
  }

  public void labels(Collection<String> replacements) {
    mustBeOpen();
    Set<String> next = new LinkedHashSet<>();
    replacements.forEach(label -> next.add(normaliseLabel(label)));
    labels.clear();
    labels.addAll(next);
  }

  /**
   * A topic is letters, digits and hyphens - nothing else, and never rewritten to fit. What is
   * refused is refused out loud, because the slug this replaced used to rewrite silently and that
   * is how "Fix Roof" became "fix-roof" and an emoji became the word "list".
   *
   * <p>The narrowness is what keeps a topic's identity simple. Everything outside this set is
   * either invisible - a soft hyphen or a variation selector carried in by a paste, which would
   * make two topics that look identical - or a separator the capture form needs for itself. The
   * column compares code points, so two topics are the same exactly when their spellings are, and
   * no character can make Java and the database disagree about that.
   *
   * <p>Letters here means letters that stand on their own. A script that writes a letter as a base
   * plus a separate combining mark - Devanagari, Thai, Arabic or Hebrew with vowel marks - is
   * refused, and that is a deliberate narrowness rather than an oversight: this is the one field
   * with the restriction, and a title and notes take any language at all.
   */
  public static String normaliseLabel(String label) {
    String tidied = tidyLabel(label);
    if (tidied.isEmpty()) {
      throw new IllegalArgumentException("A label needs a name");
    }
    if (!ALLOWED.matcher(tidied).matches()) {
      throw new IllegalArgumentException(
          "A label may hold only letters, digits and hyphens, but this one is \"" + tidied + "\"");
    }
    return Lengths.atMost(MAX_LABEL_LENGTH, "A label", tidied);
  }

  /**
   * The tidying, without the rules about what a topic may be called: for looking one up rather than
   * naming one, where anything unusable is simply a filter nothing matches.
   *
   * <p>NFC because a composed accent and a combining one are the same text, and would otherwise be
   * two topics that look identical. It is the only rewriting a topic gets.
   */
  public static String tidyLabel(String label) {
    return label == null ? "" : Normalizer.normalize(label, Normalizer.Form.NFC).strip();
  }

  public void markReviewed(Instant at) {
    mustBeOpen();
    this.lastReviewedAt = at;
  }

  public boolean isReviewDue(Instant now) {
    return lastReviewedAt == null || !lastReviewedAt.plus(zone.reviewInterval()).isAfter(now);
  }
}
