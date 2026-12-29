import { ChangeDetectionStrategy, Component, inject } from '@angular/core';
import { MatButton } from '@angular/material/button';
import {
  MAT_DIALOG_DATA,
  MatDialog,
  MatDialogActions,
  MatDialogClose,
  MatDialogContent,
  MatDialogTitle,
} from '@angular/material/dialog';
import { firstValueFrom } from 'rxjs';

interface Deletion {
  name: string;
  consequence: string;
}

@Component({
  selector: 'app-delete-dialog',
  imports: [MatButton, MatDialogActions, MatDialogClose, MatDialogContent, MatDialogTitle],
  template: `
    <h2 mat-dialog-title>
      <span class="question">Delete "{{ deletion.name }}"?</span>
    </h2>
    <mat-dialog-content id="delete-consequence">
      {{ deletion.consequence }} This can't be undone.
    </mat-dialog-content>
    <mat-dialog-actions align="end">
      <button matButton type="button" class="cancel" mat-dialog-close>Cancel</button>
      <button matButton="filled" type="button" [mat-dialog-close]="true">Delete</button>
    </mat-dialog-actions>
  `,
  styles: `
    .question {
      display: -webkit-box;
      -webkit-box-orient: vertical;
      -webkit-line-clamp: 3;
      overflow: hidden;
      overflow-wrap: anywhere;
    }
  `,
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class DeleteDialog {
  static async confirmed(dialog: MatDialog, name: string, consequence = ''): Promise<boolean> {
    const ref = dialog.open<DeleteDialog, Deletion, boolean>(DeleteDialog, {
      data: { name, consequence },
      role: 'alertdialog',
      ariaDescribedBy: 'delete-consequence',
      maxWidth: 'min(28rem, 100vw - 32px)',
      // Cancel, so an Enter pressed by reflex deletes nothing.
      autoFocus: '.cancel',
    });
    return (await firstValueFrom(ref.afterClosed())) === true;
  }

  protected readonly deletion = inject<Deletion>(MAT_DIALOG_DATA);
}
