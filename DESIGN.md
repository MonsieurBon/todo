---
name: Todo
description: Three zones, honest caps, and a review sweep.
colors:
  quiet-azure: "#005cbb"
  quiet-azure-dark: "#abc7ff"
  on-quiet-azure: "#ffffff"
  on-quiet-azure-dark: "#002f65"
  azure-wash: "#d7e3ff"
  azure-wash-dark: "#00458f"
  on-azure-wash: "#00458f"
  on-azure-wash-dark: "#d7e3ff"
  slate-wash: "#dae2f9"
  slate-wash-dark: "#3e4759"
  on-slate-wash: "#3e4759"
  on-slate-wash-dark: "#dae2f9"
  lamp-amber: "#ffdcc7"
  lamp-amber-dark: "#723600"
  on-lamp-amber: "#723600"
  on-lamp-amber-dark: "#ffdcc7"
  over-cap: "#ba1a1a"
  over-cap-dark: "#ffb4ab"
  over-cap-wash: "#ffdad6"
  over-cap-wash-dark: "#93000a"
  on-over-cap-wash: "#93000a"
  on-over-cap-wash-dark: "#ffdad6"
  page: "#faf9fd"
  page-dark: "#121316"
  chrome: "#efedf0"
  chrome-dark: "#1f2022"
  raised: "#e9e7eb"
  raised-dark: "#292a2c"
  inset: "#e3e2e6"
  inset-dark: "#343537"
  ink: "#1a1b1f"
  ink-dark: "#e3e2e6"
  ink-muted: "#44474e"
  ink-muted-dark: "#e0e2ec"
  hairline: "#c4c6d0"
  hairline-dark: "#44474e"
typography:
  page-title:
    fontFamily: "system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "1.5rem"
    fontWeight: 400
    lineHeight: "2rem"
  bar-title:
    fontFamily: "system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "1rem"
    fontWeight: 500
    lineHeight: "1.5rem"
    letterSpacing: "0.009rem"
  zone-heading:
    fontFamily: "system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "0.875rem"
    fontWeight: 500
    lineHeight: "1.25rem"
    letterSpacing: "0.06em"
  task-title:
    fontFamily: "system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "1rem"
    fontWeight: 400
    lineHeight: "1.5rem"
    letterSpacing: "0.031rem"
  body:
    fontFamily: "system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "0.875rem"
    fontWeight: 400
    lineHeight: "1.25rem"
    letterSpacing: "0.016rem"
  body-small:
    fontFamily: "system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "0.75rem"
    fontWeight: 400
    lineHeight: "1rem"
    letterSpacing: "0.025rem"
  label:
    fontFamily: "system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "0.875rem"
    fontWeight: 500
    lineHeight: "1.25rem"
    letterSpacing: "0.006rem"
  label-small:
    fontFamily: "system-ui, -apple-system, Segoe UI, Roboto, sans-serif"
    fontSize: "0.688rem"
    fontWeight: 500
    lineHeight: "1rem"
    letterSpacing: "0.031rem"
  notes-mono:
    fontFamily: "monospace"
rounded:
  xs: "4px"
  sm: "8px"
  lg: "16px"
  dialog: "28px"
  full: "9999px"
spacing:
  xs: "0.25rem"
  sm: "0.5rem"
  md: "0.75rem"
  lg: "1rem"
  xl: "1.5rem"
  xxl: "2rem"
components:
  button-filled:
    backgroundColor: "{colors.quiet-azure}"
    textColor: "{colors.on-quiet-azure}"
    rounded: "{rounded.full}"
    typography: "{typography.label}"
    height: "40px"
    padding: "0 24px"
  button-tonal:
    backgroundColor: "{colors.slate-wash}"
    textColor: "{colors.on-slate-wash}"
    rounded: "{rounded.full}"
    typography: "{typography.label}"
    height: "40px"
    padding: "0 24px"
  button-text:
    textColor: "{colors.quiet-azure}"
    rounded: "{rounded.full}"
    typography: "{typography.label}"
    height: "40px"
    padding: "0 12px"
  chip:
    backgroundColor: "{colors.raised}"
    textColor: "{colors.ink-muted}"
    rounded: "{rounded.full}"
    typography: "{typography.label-small}"
    padding: "0.05rem 0.4rem"
  chip-topic:
    backgroundColor: "{colors.slate-wash}"
    textColor: "{colors.on-slate-wash}"
  chip-zone:
    backgroundColor: "{colors.azure-wash}"
    textColor: "{colors.on-azure-wash}"
  chip-attention:
    backgroundColor: "{colors.lamp-amber}"
    textColor: "{colors.on-lamp-amber}"
  task-row:
    textColor: "{colors.ink}"
    typography: "{typography.task-title}"
    padding: "0.15rem 0.25rem 0.15rem 0"
  cap-warning:
    backgroundColor: "{colors.over-cap-wash}"
    textColor: "{colors.on-over-cap-wash}"
    rounded: "{rounded.sm}"
    typography: "{typography.body-small}"
    padding: "0.5rem 0.75rem"
  notice-attention:
    backgroundColor: "{colors.lamp-amber}"
    textColor: "{colors.on-lamp-amber}"
    rounded: "{rounded.sm}"
    typography: "{typography.body-small}"
    padding: "0.6rem 0.75rem"
  tab-bar:
    backgroundColor: "{colors.chrome}"
    textColor: "{colors.ink-muted}"
    typography: "{typography.label-small}"
    padding: "0.35rem 0"
  tab-bar-active:
    textColor: "{colors.quiet-azure}"
  selection-bar:
    backgroundColor: "{colors.raised}"
    rounded: "{rounded.lg}"
    padding: "0.25rem 0.75rem 0.75rem"
---

# Design System: Todo

## Overview

**Creative North Star:** "The Quiet Ledger"

Todo is a ledger kept in order. The three zones are its columns, the load counts its balance,
and every row an entry. Structure and numbers carry the meaning, and nothing on the page is there
to decorate. The mood is quiet, warm and personal: a tool you open many times a day, often at
night, that never raises its voice above what your own Critical Now asks for.

Density is that of a well-kept list. Rows rather than cards, hairline rules between entries, and
small-caps-like zone headings that step back so the entries come forward. Colour appears only
where it means something: where you are, what needs attention, and what is over its cap.

The system is built on Angular Material (M3). It is themed through Material's system tokens, and
the hues are Material's generated azure and orange palettes. That palette is **provisional**: it
reads cooler and more stock than the warm, personal mood calls for, and a later colour pass may
replace it. What a colour *means* stays fixed; which hue carries that meaning may change.

**Key Characteristics:**

- Flat, tonally layered surfaces. Only things that float (menus, dialogs, the review's selection
  bar) cast a shadow.
- The system font stack only, no web fonts. Monospace for markdown notes and code.
- Every colour comes as a light/dark pair and follows the device, with no in-app toggle.
- Rows divided by hairlines, zones by a heavier rule.
- Restrained controls: text and tonal by default, filled for the commit action.
- Custom stroke icons, inlined, so nothing waits on the network.

## Colors

Cool neutrals and a calm mid-blue, with one warm amber reserved for attention. Every token is a
pair (`light-dark()`), generated by `mat.theme` from `mat.$azure-palette` (primary) and
`mat.$orange-palette` (tertiary) in `src/main/webapp/styles.scss`. Component styles reference
the `--mat-sys-*` role, never a literal hex.

### Primary

- **Quiet Azure** (`--mat-sys-primary`): where you are and what commits. The active tab, links in
  notes, and the filled button's container.
- **Azure Wash** (`--mat-sys-primary-container`): the zone chip, shown when a task is seen outside
  its zone (the filtered board, the review).

### Secondary

- **Slate Wash** (`--mat-sys-secondary-container`): topic chips, the person chips on a shared
  list, the "new version is ready" bar, a selected row in the review, and the tonal button.

### Tertiary

- **Lamp Amber** (`--mat-sys-tertiary-container`): attention without alarm. The "waiting to sync"
  and "due" chips, the connection bar under the toolbar, and the offline notes on Capture and
  Review.

### Neutral

- **Page** (`--mat-sys-surface`): the document background.
- **Chrome** (`--mat-sys-surface-container`): the sticky header and the bottom tab bar, one step
  off the page.
- **Raised** (`--mat-sys-surface-container-high`): the default chip and the selection bar.
- **Inset** (`--mat-sys-surface-container-highest`): code and preformatted blocks in notes.
- **Ink** (`--mat-sys-on-surface`): body text and task titles.
- **Ink Muted** (`--mat-sys-on-surface-variant`): zone headings, load counts, hints, empty
  states, completed titles, inactive tabs.
- **Hairline** (`--mat-sys-outline-variant`): row dividers, zone header rules, the tab bar's top
  edge, table borders, blockquote bars.

### Over-cap and refusal

- **Over Cap** (`--mat-sys-error`): a load count over its soft cap (at weight 600), and a field
  that is too long.
- **Over-Cap Wash** (`--mat-sys-error-container`): the cap warning inside a zone, the problem
  banner, and the "can't load all its parts" bar.

### Named Rules

**The Provisional Palette Rule.** The hues are Material's generated defaults, and a warmer palette
may replace them once the owner agrees to it. Every role above keeps its meaning then, and every
token stays a light/dark pair.

**The Meaning-Only Rule.** Colour is never decoration. Azure says *here* or *commit*, slate says
*topic* or *selected*, amber says *notice this*, red says *over the cap* or *refused*. Everything
else is neutral.

**The Advice-Not-Alarm Rule.** Over-cap is styled as something to notice: a tinted note and a
red count. It never blocks, never sits in a modal, and never has to be cleared to continue.

**The Pair Rule.** No colour is defined for one scheme only. Light and dark follow the device.

## Typography

**Display Font:** none. The app has no display role.
**Body Font:** `system-ui` (with `-apple-system`, `Segoe UI`, `Roboto`, `sans-serif`)
**Label/Mono Font:** `monospace`, for the notes textarea and code in rendered notes.

**Character:** whatever the device writes in. Familiar, legible, and identical online and off.
The hierarchy comes from size and weight steps on Material's M3 scale, not from a typeface.

### Hierarchy

- **Page Title** (400, 1.5rem, 2rem): the `h1` on Capture and Lists. The board has none, because
  its zones are its headings.
- **Bar Title** (500, 1rem, 1.5rem): the toolbar's name and the selection bar's count.
- **Zone Heading** (500, 0.875rem, 1.25rem, 0.06em tracking, uppercase, Ink Muted): the name of a
  zone on the board and in the review. Also the weight of headings inside notes, without the
  uppercase.
- **Task Title** (400, 1rem, 1.5rem): one task per row, truncated to a single line; a list's name.
- **Body** (400, 0.875rem, 1.25rem): the document default.
- **Body Small** (400, 0.75rem, 1rem): cap warnings, zone meanings, offline notes, intros.
- **Label** (500, 0.875rem, 1.25rem): load counts, banners, buttons.
- **Label Small** (500, 0.688rem, 1rem): chips and tab labels.

### Named Type Rules

**The System Font Rule.** No web fonts and no icon font, ever. A font that arrives late is worse
than one that never left the device.

**The Tabular Count Rule.** Every count (load, task number) uses `font-variant-numeric:
tabular-nums`, so a ledger's figures line up.

## Layout

One centred column, at most 56rem wide, padded 0.5rem × 0.75rem with 6rem at the bottom to clear
the tab bar. The header (toolbar plus any status bars) is sticky at the top. A fixed four-item
tab bar sits at the bottom on every screen size, within reach of the thumb, and the four
destinations are the whole app.

Zones stack vertically, 1.5rem apart. A row's actions are buttons where the row is at least 36rem
wide and a "more" menu below that. The row's own width decides (a container query), not the
device's. A dialog that shows or edits a task widens to 48rem from a 600px viewport; one that asks
a short question stays narrow, at most 28rem. Below 600px in either direction, a task's title in its
dialog clamps to three lines so the notes keep the height.

Spacing uses a rem rhythm (0.25, 0.5, 0.75, 1, 1.5, 2rem), with smaller in-component offsets
where a control needs them. Safe-area insets pad the body and the tab bar for an installed PWA.

**The Container-Decides Rule.** Anything that folds by width folds by its container's width, so
a narrow window on a desktop gets the phone's layout.

## Elevation & Depth

Flat at rest. Depth is conveyed by tonal steps: the page, then Chrome for the header and tab bar,
then Raised and Inset for chips and code. Shadows belong only to things that float above the
ledger: Material's menus and dialogs at their own levels, and the review's selection bar at
`--mat-sys-level3`.

**The Flat Ledger Rule.** Entries never lift. A task, a zone or a list is a row on the page, not a
card above it.

## Shapes

Rows and zones are square-edged and separated by rules: a 1px Hairline between entries and a 2px
Hairline under each zone's header. Rounded shapes are reserved for things that are not entries:
fully rounded chips and buttons, 8px notes and warnings, a 16px selection bar, 4px inline code,
and Material's 28px dialogs.

## Components

### Buttons

Refined and restrained.

- **Shape:** fully rounded (9999px), Material M3 at density 0.
- **Filled:** Quiet Azure, for the one action that commits a form, a dialog or a bar.
- **Tonal:** Slate Wash, for the alternatives beside a filled button (the review's other moves,
  Try again).
- **Text:** for secondary actions and filter triggers (the list and topic menus on the board).
- **Icon buttons:** for row actions, sync, account, dismiss, and expand/collapse. They always
  carry an `aria-label`.

### Asking before a deletion

A deletion can't be undone, so one dialog asks first, the same for a task and a list. It names what
goes, clamped to three lines, and says what is lost. Delete is Filled, never red: red means over the
cap or refused. Cancel holds the focus, so an Enter pressed by reflex deletes nothing.

### Chips

- **Style:** fully rounded, Label Small, 0.05rem × 0.4rem. Default on Raised with Ink Muted text.
  They wrap anywhere, so a long topic never pushes out of its container.
- **Variants:** topic (Slate Wash), zone (Azure Wash), waiting and due (Lamp Amber), task number
  (no container, tabular figures), list name and deferral (default).
- **Editing:** topic entry uses Material's chip grid with autocomplete.

### Inputs / Fields

- **Style:** Material form fields (fill appearance) with a label and a persistent hint. The notes
  textarea is monospace.
- **Error:** a length overrun shows as a red hint ("Too long by n."), not `mat-error`. It is
  advice, shown while typing.

### Navigation

- **Header:** the toolbar on Chrome shows the app's name at Title weight, then sync and account.
  Status bars stack beneath it: connection (Lamp Amber), update ready (Slate Wash), broken update
  and problem (Over-Cap Wash).
- **Tab bar:** four icon-over-label links (Board, Review, Capture, Lists) on Chrome with a
  Hairline top edge. Inactive in Ink Muted, active in Quiet Azure. No indicator pill.

### Task Row (signature)

The ledger entry. A full-width button holding the single-line title and a row of chips beneath it,
followed by the row's actions. It is divided from the next by a Hairline. States: pending (75%
opacity), deferred (60%), done (line-through, Ink Muted), selected in review (Slate Wash
background). The body reads as text even though it is a button.

### Zone Section (signature)

A zone heading, its load count ("4 / 5", tabular, turning Over Cap red and bold past the cap),
and, when it is over, the cap warning beneath. An empty zone shows its meaning in Body Small Ink
Muted in place of rows. Over the Horizon alone can collapse.

### Selection Bar

The review's floating bar for acting on several tasks: Raised, 16px corners, level-3 shadow,
fixed above the tab bar, with its actions three to a row in a grid.

### Icons

Custom inline SVG on a 24-unit grid: 1.8 stroke, round caps and joins, no fill, `currentColor`.
Defined in `src/main/webapp/app/core/icons.ts`. A new icon matches that stroke.

## Do's and Don'ts

### Do

- **Do** reference colours through the `--mat-sys-*` roles, so a palette change reaches
  everything at once.
- **Do** give every new colour a light and a dark value.
- **Do** use Lamp Amber for something to notice and Over Cap only for over-cap or refused.
- **Do** separate entries with a 1px Hairline and zones with 2px.
- **Do** use tabular figures for every count.
- **Do** let user text wrap anywhere (`overflow-wrap: anywhere`) and truncate a row's title to one
  line.
- **Do** fold actions by container width, at 36rem for a row.
- **Do** draw new icons as inline strokes at 1.8 width with round caps.

### Don't

- **Don't** load a web font, an icon font or any remote asset.
- **Don't** add a theme toggle.
- **Don't** turn tasks or zones into cards or give them a shadow.
- **Don't** make a cap warning blocking, modal or dismissable-to-proceed.
- **Don't** use colour as ornament. A hue that means nothing doesn't belong.
- **Don't** hard-code hex values in component styles.
