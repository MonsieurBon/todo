# Product

<!-- impeccable:product-schema 1 -->

## Platform

web

## Users

Its owner, every day, plus the few people they share lists with, who use the same interface. It is a
personal tool that others can be let into, not a product for strangers. The repository is public
and anyone may self-host it, but nobody designs for that operator: the README addresses them.

An AI assistant is a second kind of user. It reaches the same board over the MCP server and never
sees the web app.

## Product Purpose

A One Minute To-Do List: every task lives in one of three urgency zones (Critical Now,
Opportunity Now, Over the Horizon). Soft caps say when a zone holds more than it should, and a
review sweep asks again about each task at that zone's rhythm (hourly, daily, weekly). It
succeeds when Critical Now stays honest: short enough to finish today, and trusted because
everything else has a place and gets looked at again.

## Positioning

It follows Michael Linenberger's 1MTD method rather than being a generic task list. The zones,
the caps and the sweep are the product. Caps count across everything the user can see, so making
another list never gets around them. A cap warns and never blocks.

## Operating Context

- Phone and desktop count equally. On the phone it is an installed PWA: capture through the
  Android share target and the home-screen shortcuts, the board at a glance, and Critical Now as
  a notification. On the desktop: long markdown notes, sweeping with several tasks selected,
  filtering by list and topic.
- It is opened at any hour, often at night.
- It works offline for reading, capturing and completing. Moving, deferring and editing need a
  connection, and the UI says so where it matters.
- Lists are sharing boundaries; labels ("topics") are subjects. A deferral hides a task until a
  date without moving it.

## Capabilities and Constraints

- Sections: Board, Review sweep, Capture, Lists. Plus account, sign-out and the Critical Now
  notification toggle.
- Sign-in is delegated to the identity provider (Keycloak). The app has no login form.
- A completed task is read-only.
- Built with Angular, standalone components and signals. The components are currently Angular
  Material (M3). That is the current state, not a commitment: it may be themed or replaced.
- Product limits the UI must respect live in the API contract (`src/main/webapp/api/openapi.json`)
  and are pinned for the client in `src/main/webapp/app/api/model.ts`.

## Brand Commitments

- Name: **Todo**, served at todo.ethy.ch. Manifest line: "Three zones, honest caps, and a review
  sweep."
- **Faithful to 1MTD.** Zone names, soft caps and the sweep follow the method. Bringing the UI
  back in line with the method is a correction, never a style choice.
- **No web fonts, no fetched assets.** Everything renders the same with no connection, so type
  comes from the system font stack.
- **Follows the device theme.** Light and dark come from the OS, with no in-app toggle.
- Voice, as it shows in the shipped copy (seen there, not confirmed as binding): plain, calm and
  explanatory. It says what is going on and why, never nags, and treats a warning as advice
  ("Nothing is blocked — but something here belongs further down").

## Evidence on Hand

- App icons, favicon and notification badge: `public/icons/`, `public/favicon.ico`.
- Real copy for every zone meaning, empty state, offline note and warning in the templates under
  `src/main/webapp/app/`.
- No testimonials, users, metrics or marketing material exist. Do not invent any.

## Product Principles

1. **The method decides.** When a design idea conflicts with 1MTD, the method wins.
2. **Advise, don't block.** Caps, warnings and the sweep inform the user's judgement and never
   take the decision away.
3. **Capture costs seconds.** Getting a thought out of your head beats filing it perfectly.
4. **Honest about the connection.** Say what works offline and what doesn't, and never fake
   success.
5. **A calm tool.** Opened many times a day, often at night: nothing should demand attention that
   the user's own Critical Now doesn't.
