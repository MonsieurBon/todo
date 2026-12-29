import { TestBed } from '@angular/core/testing';
import { MatDialog } from '@angular/material/dialog';
import { Mock, afterEach, describe, expect, it, vi } from 'vitest';
import { DeleteDialog } from './delete-dialog';

describe('asking before something is deleted', () => {
  let answer: Mock<(confirmed: boolean) => void>;

  const dialog = (): HTMLElement => document.querySelector('[role="alertdialog"]')!;
  const button = (label: string): HTMLButtonElement =>
    [...dialog().querySelectorAll('button')].find((b) => b.textContent!.trim() === label)!;

  const asked = async (consequence?: string) => {
    answer = vi.fn();
    void DeleteDialog.confirmed(TestBed.inject(MatDialog), 'Fix the tile', consequence).then(
      answer,
    );
    await vi.waitFor(() => expect(document.activeElement).toBe(button('Cancel')));
  };

  afterEach(() => TestBed.inject(MatDialog).closeAll());

  it('names what goes, and says that it is for good', async () => {
    await asked();

    expect(dialog().querySelector('h2')!.textContent).toContain('Delete "Fix the tile"?');
    expect(dialog().textContent).toContain("This can't be undone.");
  });

  it('says what else goes with it', async () => {
    await asked('Every task on it goes too.');

    expect(dialog().textContent).toContain("Every task on it goes too. This can't be undone.");
  });

  it('is described by its consequence, for a screen reader to read out', async () => {
    await asked();

    const described = document.getElementById(dialog().getAttribute('aria-describedby')!);
    expect(described!.textContent).toContain("This can't be undone.");
  });

  it('answers yes only to Delete', async () => {
    await asked();
    button('Delete').click();

    await vi.waitFor(() => expect(answer).toHaveBeenCalledWith(true));
  });

  /** Focus starts there too, so an Enter pressed by reflex deletes nothing. */
  it('answers no to Cancel', async () => {
    await asked();
    button('Cancel').click();

    await vi.waitFor(() => expect(answer).toHaveBeenCalledWith(false));
  });

  it('answers no when it is dismissed', async () => {
    await asked();
    TestBed.inject(MatDialog).closeAll();

    await vi.waitFor(() => expect(answer).toHaveBeenCalledWith(false));
  });
});
