# Changelog — 白い熊 予定表 (fork) and Fossify Calendar (upstream)

This file carries **both** histories. The 白い熊 予定表 fork releases come first, newest first;
everything below the `# Changelog` heading further down is Fossify Calendar's own changelog,
kept verbatim.

## 白い熊 予定表 1.12.2+012 — 2026-12-04
Built on Fossify Calendar 1.12.2.

### Fixes & behavior
- **A new to-do is untimed by default.** The to-do editor opens a new to-do with "All-day" switched
  on and the time field hidden, so a to-do belongs to its day until a time is asked for. Switching
  "All-day" off brings back the time the editor was opened with. Existing to-dos and duplicates of
  them keep what they had.

### Packaging
- Version **1.12.2+012**, version code 250012. Signed release APK
  `shiroikuma-yotehyo_1.12.2+012_arm64-v8a.apk`.

## 白い熊 予定表 1.12.2+011 — 2026-11-23
Built on Fossify Calendar 1.12.2.

### Major features
- **App's language.** The UI page has a section "App's language": a list of "System default" and the
  84 languages the app carries, each under its own name. The choice applies to this app only, on
  every Android version, and the app restarts into it. The system language and Android's own per-app
  language screen are left alone. The Settings rows "Language" and "Use English language" are gone;
  an install that had "Use English language" on stays in English.
- **Full Japanese.** The 176 strings of the fork that had no Japanese translation have one — the UI
  page, Export / Import, automation, the time-zone features, the + menu. The patched Commons closes
  its own gap of 16 strings.
- **Appointment and To-do.** In English an event is now an "appointment" and a task a "to-do", in
  every string: the + menu, the editors, the type chooser, filters, settings, notifications, the
  widget name. Other languages keep their own words.

### UI & theming
- **The + menu.** "Add appointment" is above "Add to-do", the two are 8 dp apart and equally wide,
  and both sit in one framed panel. Two new colour roles: the panel's border and its ground.
- **Section icons on the UI page.** Every section has an icon on its heading and the same icon on
  its chip in the index. The chips stay as wide as their content.
- **Seven icon colours, each with one meaning:** yellow for the base of the app and its settings,
  green for controls, light blue for words, heavy blue for the frame, orange where the app reaches
  out (export, dialogs, menus, widgets), red for Maintenance, rose for toasts. The seven are
  settable under Settings pages → "Section icons of this page". The default section order keeps two
  of one colour apart; an order already dragged is kept.
- **Menu icon colours.** Three defaults moved to colours that are easier to tell apart: about a
  person is light blue `#00B0FF`, synchronises / resets is heavy green `#00A550`, locks is rose
  `#FF3D7F`. A colour set on the UI page is kept.
- **Icons sized by their label.** The icons of the UI page's headings, chips and rows, and of the
  Settings screen's rows, are 1.25 × the label's text size and never under 18 dp, and sit on the
  label's first line.

### Fixes & behavior
- The event-list widget's "No upcoming appointments" line is set by the app, so it follows the
  app's language and not the system's.

### Packaging
- Version **1.12.2+011**, version code 250011. Builds `+003` to `+010` were steps on the way and
  were not released.
- Patched Fossify Commons **7.1.3-sk2**.

## 白い熊 予定表 1.12.2+002 — 2026-11-22
Built on Fossify Calendar 1.12.2.

The fork moves from upstream 1.10.3 to **1.12.2**, taking four upstream releases at once (1.11.0,
1.12.0, 1.12.1, 1.12.2). Every fork feature is carried over. The version code moves to the `25xxxx`
band, so this installs over any 1.10.3 build.

### From upstream (Fossify Calendar 1.11.0 – 1.12.2)
- **Manage holidays.** "Add holidays" in the menu is now "Manage holidays": one dialog lists every
  country, with the public, regional and other holiday sets of each, and holidays can be removed
  again as well as added. A one-time notice explains the change on the first start after the update.
- Holidays for more countries, and updated holiday data.
- A new current-time marker in the week view — a drawn line with a dot.
- The monthly widgets follow the app's "show a grid" setting; the widget's own grid switch is gone.
- No padding round the monthly widget, no clipped text in the event-list widget, and correct
  placement of multi-day events in the monthly widget.
- CalDAV sync fixed on Android 11 and later; the stuck zoom level of the week view fixed.
- Updated translations.

### UI & theming
- **The week view's current-time marker keeps the "today" colour role.** Upstream draws it in the
  text colour; here it follows the same settable role as the highlighted day.
- **"Manage holidays" is a pill row of the menu**, with its icon, like every other action.
- **The Manage holidays dialog lists the chosen countries first, set off from the rest** by a line
  in the list-divider role. Its buttons are pills and its check boxes take the selection-mark roles.
- The holiday calendar the app creates starts in the fork's default holiday colour.

### Fixes & behavior
- The styling of the monthly widget's own grid switch is removed with the switch.

### Packaging
- Version **1.12.2+002**, version code 250002. Build `+001` was the first build of the 1.12.2 line
  and was not released.
- Patched Fossify Commons stays **7.1.3-sk1**; upstream Calendar builds against Commons 7.1.3 too.
- Upstream's build updates come along: Android Gradle Plugin 9.4.1, KSP 2.3.12, Room 2.8.5,
  WorkManager 2.12.0.

## 白い熊 予定表 1.10.3+090 — 2026-11-22
Built on Fossify Calendar 1.10.3.

The app moves to the Commons 7 line of the shared library. Nothing changes on screen.

### Packaging
- **Patched Fossify Commons 7.1.3-sk1** replaces 6.1.6-sk19. It is every fork patch of the 6.1.6
  line (`sk1`–`sk19`: no "fake version" check, the role colours, pill buttons and switches, themed
  toasts and menus, renrakusaki's private contacts, …) replayed onto upstream Commons 7.1.3.
- **`is_google_play_build` replaces `hide_google_relations`.** Commons 7 renamed the flavour switch
  and inverted its meaning; the foss and gplay flavours define the new one and the two places that
  read it ("More apps from us" in the menu, one FAQ entry) follow. The foss build shows neither, as
  before.
- The unused `pretend_thank_you_installed` switch is gone, with the "thank you" feature locks that
  Commons 7 removed upstream.

### Fixes & behavior
- **No support prompt.** Commons 7 adds a timed donation / rating prompt upstream; in the patched
  library it does nothing, so the app never asks.

## 白い熊 予定表 1.10.3+089 — 2026-11-21
Built on Fossify Calendar 1.10.3.

Every colour of the app is now a settable role and none is written in XML; the UI page folds, has a
chip index, and shows an icon on every row.

### UI & theming
- **Every colour is a role, set on the UI page.** The role table grows from about 40 to **86 roles**
  of the app's own, beside the roles of the shared commons library, which are shown too. No layout,
  style or in-app drawable carries a colour any more and `colors.xml` is gone; the app's shapes are
  built in code. The defaults are the two primaries, pure yellow `#FFFF00` on black `#000000`, and
  every default equals what the item showed before.
- **New roles of their own for:** the calendar views (background, heading, arrows, day numbers, week
  number, hours, the tapped slot, the ring round the selected day), the year view, the event list,
  the event and task editors (row icons, attendees icon, map button), the + menu, the keyboard time
  entry, the Manage calendars list, the quick filter, the time zone list, the ring round every colour
  drop, the Export / Import panel, the font picker, the widget setup screens, the Settings screen's
  headings and values, and warnings.
- **The 白い熊 予定表 UI page is a folding accordion with a chip index.** Under the App settings pill
  sits a wrapping grid of small chips, one per section: a tap unfolds the section and scrolls to it,
  a long-press drags the chip — the chips reorder live under the finger and the sections follow.
  Every section is folded by default; order and fold state are remembered and travel in the UI
  export.
- **An icon on every row of the UI page**, coloured by what the row does.
- **Maintenance** (new section): **Reset section order** and **Reset all colours**.
- The former "Calendar" section is split into **Calendar views**, **Day boxes**, **Events** and
  **Event and task editors**; the commons roles appear in **Text**, **Text fields and pickers**,
  **Buttons**, **Dialogs**, **Switches**, **Check boxes and radio buttons**, **Menus**, **Lists**,
  **Bars** and **Toasts**.
- **Settings screen:** an icon on every row; rows that open a screen or a panel are outlined pills
  with ›; **Delete all events and tasks** is a red pill.
- **Deleting confirms in red:** an event, a calendar and "delete all" confirm with a red pill.
- **Switches** read four roles — outline and dot, on and off. **Menu rows** read the menu row frame
  and divider roles; *Refresh CalDAV calendars* has a green icon.
- **Date pickers are the app family's own picker** in an ordinary themed dialog, instead of the
  platform's. It follows the app's first day of the week; "Go to date" in the month view shows month
  and year only, in the year view the year only.
- **The keyboard time entry** takes the time-picker roles and two of its own (digit box frame and
  ground).
- The week view's thin frame lines follow the grid-line colour instead of a fixed grey.
- A colour swatch's tick is drawn in a colour readable on the swatch.

### Fixes & behavior
- **Customize colors is removed** from Settings; the UI page replaces it. Colour overrides stored by
  earlier builds are moved to the new roles at start and after an import.
- An export written by an older build still imports: its colour keys are moved to the roles.

### Packaging
- Built against the patched commons **6.1.6-sk19** (was sk14).
- The default colours of the calendars the app creates (birthdays, anniversaries, holidays) moved
  from resources to code; they are unchanged.

## 白い熊 予定表 1.10.3+085 — 2026-11-17
Built on Fossify Calendar 1.10.3.

The black-yellow theme, applied in full: menus, switches, dialog buttons and the UI settings page all
say at a glance what can be pressed.

### UI & theming
- **Menus: every action row is a full-width outlined pill** with its icon inside at the left and a ›
  when it opens something — in every menu: the main screen's ⋮, the editors' and selection bars'
  overflow, a calendar's ⋮ on Manage calendars, and the commons screens. Icons are coloured by what
  the row does: share, duplicate and print orange; add birthdays / anniversaries cyan; delete red
  (its frame and label too); everything else the accent. Disabled rows are dimmed to 38 %, checkable
  rows stay plain with a small outlined switch, and group dividers are a clear darker-yellow line.
  A calendar's ⋮ moves up instead of scrolling while the screen has room.
- **Switches are outlined pills with a dot** on every screen of the app (Settings, the event and task
  editors, widget setup, the UI page): accent when on, an opaque darker yellow (`#8C8C00`) when off,
  never filled; the dot slides across.
- **Dialog buttons are outlined pills:** the confirming button bold with a 3 dp frame, the others
  thin. On by default; Dialogs → Pill buttons turns them off.
- **白い熊 予定表 UI page:** a new **App settings ›** link as the first thick pill; **Export / Import ›**
  the section's main pill with its status beneath; all-files access a thin pill with ›; Regenerate
  a thin pill. A switch with an explanation is one block — bold label, dim-gold explanation, thin
  dim-gold rule down its left. Explanations are dim gold, not faded text, and every row is only as
  tall as its content.
- **Settings:** the "白い熊 予定表 UI" entry is a bold, thick pill with › instead of a bare heading.
- **The + menu** is two bare outlined pills, **Add task** and **Add event**, above the button. The
  same pills replace the Event / Task radio dialog wherever a day or an hour is tapped to add
  something (month, week, week grid, day).
- **The 設定 shortcut is gone from the top bar.** Settings is in ⋮; the UI page opens with a
  long-press on ⋮ or from the pill at the top of Settings.
- New colour roles: **Menus** (the four icon roles) and **Settings pages** (explanations and their
  rule; a switch that is off). The "Settings shortcut (設定)" role is gone with the shortcut.

### Fixes & behavior
- **The month view stacks a day's events like the week and day views:** all-day first, then by
  start time. A flight leaving at 23:55 no longer sits above one leaving at 19:20 because it runs
  past midnight.

### Packaging
- Patched Fossify Commons `6.1.6-sk10` → `6.1.6-sk14` (pill dialog buttons, sk12).

## 白い熊 予定表 1.10.3+078 — 2026-11-03
Built on Fossify Calendar 1.10.3.

Time zones are now built for travel — a flight can leave in one zone and land in another, and every
view says so clearly — and the controls across the app become outlined pills.

### Major features
- **Departure and arrival zones, done properly.** Each of an event's two wall clocks is read in its
  own zone, at the event's own date — so a summer flight entered in November gets the summer offset —
  and what you type is what the ticket prints. Moving the start keeps the real duration, shown on the
  end zone's clock. Rotating the screen no longer shifts a two-zone event's times.
- **Day view and event list: 発 / 着 lines.** The title is no longer cluttered with a zone note. Under
  the start–end on the device clock come two aligned lines — 発 with the departure city, its local
  time and an outlined zone tag (CET, TRT, JST…), 着 with the arrival city, local time, tag, the time
  difference (時差＋二時間) and 翌日 / 前日 when it lands on another local date. An event in a single
  foreign zone gets one 現地 line with its local start–end and its difference from here. City names
  come from ICU in the display language (プラハ, イスタンブール), the times follow the event-time format.
- **Editor: start and end cards.** Start (発) and end (着) each sit in a thin dim-gold frame holding
  their date, time and zone, so a zone visibly belongs to its own time. The zone rows read
  "イスタンブール · TRT · UTC+3". The end zone follows the start until you set it apart; "⟲ same as
  start" brings it back. Between the cards a live line gives the real duration, the arrival on the
  departure clock and the 時差 — or, red with ⚠, warns that the arrival falls before the departure.
- **Zone picker.** Recently picked zones on top; search by city name (English, device language,
  Japanese), zone code, GMT offset, or one of ~350 IATA airport codes (`PRG`, `IST`, `TFS`…), and
  airport cities that are not zone cities ("tenerife"). Rows show city · code · UTC offset.
- **Home time zone and travel banner.** A new setting under the timezone option. While the device
  clock reads differently from it, the day view shows a framed banner: where you are, home with its
  current time, and the 時差. Included in settings export / import.
- **Grid markers.** ✈ before the title of a two-zone event, 🌐 before one in a foreign zone, in the
  month view, both week views and the day boxes.
- **Reminders say where.** A reminder for an event in another zone carries the 発 / 着 / 現地 lines.
- **The arrival zone travels.** CalDAV reads and writes the provider's end-timezone column (the sync
  adapter turns it into `DTEND;TZID`); ICS export writes a two-zone event as `DTSTART;TZID=…` /
  `DTEND;TZID=…`, and ICS import takes both zones from their TZIDs (it used to give every imported
  event the device zone).

### UI & theming
- **Outlined pills in the event editor:** date, time and zone fields, and the calendar, reminder,
  repetition (rule and limit), status, access-level, availability and colour rows.
- **The + menu** is a yellow-framed panel with Event (main pill, 3 dp, bold) and Task (regular pill);
  tapping either opens it and closes the menu. **The + button** is an unfilled round pill with a 3 dp
  ring and a yellow icon, no shadow.
- **Centred month grid.** The week number moved from its own column into the top-left corner of each
  week's first date strip (small, dim gold; today's week in the today colour), and the grid has an
  even margin left, right and below, with outer lines on every edge.
- **More room for the month.** No padding above or below the month name; the search bar is 40 dp high
  (from 56) with 15 sp text (unless a Search-text size is set), and the grid takes the freed height.
- New colour roles in 白い熊 予定表 UI → Time zones: **Time zone lines** (dim gold, with font) and
  **Time zone tags and next-day marker** (accent).

### Packaging
- No database change: the existing `end_time_zone` column is used; an end zone equal to the start is
  now stored empty, so it follows the start.

## 白い熊 予定表 1.10.3+072 — 2026-11-02
Built on Fossify Calendar 1.10.3.

The monthly view gets real day boxes and visible weekends, both views frame weekends, days off and
holidays the same way, 休み becomes fully configurable, and the app reads private contacts from our
Contacts fork.

### Major features
- **Boxed days in the monthly view.** Every day sits in a thin 1 dp yellow box, drawn as one shared
  grid so each line is drawn once and two neighbours can never cover each other's edge; the weekday
  name row is part of the grid. The box takes the day-box border colour when you have set one, the
  accent otherwise — that slot's inherited default is the dim grid-line colour, which read as no box.
- **Framed special days, in both views.** A weekend, a day off (休み) or a holiday gets a 2 dp frame
  in its colour drawn 2 dp *inside* the yellow box, and its date strip filled in the same colour with
  the date on it — so the yellow box and the coloured frame both stay visible. The weekly view's day
  boxes draw the same: yellow outline, inner coloured frame, filled date header. In the monthly view
  the Sat/Sun weekday names are filled too. Today keeps its thick border; a special today carries its
  coloured frame and strip inside it.
- **Whole-day frame per calendar.** The calendar editor has a new **Whole-day frame** swatch: every
  day holding an entry of that calendar is framed and its date strip filled in that colour — red for
  国民祝日. "Default" means no frame. It travels with the category export / import.
- **休み, configurable and calendar-independent.** A new **休み (days off)** subsection of 白い熊
  予定表 UI: an on/off switch, the entry title to match (default 休み, exact, surrounding spaces
  ignored), the entry's text colour and font, its background, the day's frame and date-strip colour,
  and the date colour. A 休み entry looks the same whichever calendar it is filed under — the week,
  month and day views and the event list all follow — and it never brings in its calendar's frame.
  On one day a framed calendar outranks 休み, and 休み outranks a weekend.
- **Private contacts from our Contacts fork.** Birthdays and anniversaries of contacts kept private in
  shiroikuma-renrakusaki ("Phone storage (not visible by other apps)") now reach the contact-events
  calendars; until now no fork could see them. renrakusaki decides who may read them, by package
  name — this app is on its list by default.

### UI & theming
- **Weekends are visible in the monthly view.** The Sat/Sun letters and day numbers were painted in
  the weekend highlight colour, which is also the weekly view's weekend *header background* — black
  on black on this palette. They now use that colour only while it shows on the background, and the
  weekend text colour otherwise.
- **Today's weekday name no longer vanishes** into a black today highlight in the monthly header row.
- **Monthly bars use the category styling** the other views already had: with a category background
  set, the bar is filled with it and the title takes the category's colour (yellow on blue for 休み);
  the category's font family and weight apply too. Long titles are cut with the font they are drawn in.

### Fixes & behaviour
- **Views refresh after a calendar edit.** Saving a calendar in Manage calendars, or changing a 休み
  setting, makes the monthly and weekly views reload on return; they used to keep the old styling
  until the app was restarted.

### Packaging
- Built against the patched Fossify Commons `6.1.6-sk10` (from `-sk9`), which reads private contacts
  from shiroikuma-renrakusaki first.
- Database version 13 → 14 (one new column on calendars, migrated in place; no data is touched).

## 白い熊 予定表 1.10.3+061 — 2026-10-11
Built on Fossify Calendar 1.10.3.

The last white surface in the app is gone: every flash message is now black with yellow text and a
rounded yellow border.

### UI & theming
- **Flash messages follow the palette.** Saving a new entry flashed 「Saving…」 as the stock Android
  toast — black text on a white bubble, the one piece of white left in a black-and-yellow app. Every
  flash the app raises is one of those, the app's own and the ones raised for it by dialogs, file
  pickers and permission refusals alike, so they were all white. They are now drawn with the app's
  own colours: a background fill in the background slot, text in the primary slot, a 2 dp stroke in
  the same accent and an 8 dp corner radius — black with yellow text and a rounded yellow border on
  the default palette, and whatever you have set those slots to otherwise.
- One limit is Android's, not ours: a flash raised while **nothing of the app is on screen** — from
  a reminder receiver or a background worker — stays the system bubble, because Android 11 and up
  silently drops a custom flash view from a backgrounded app and a themed one would show nothing at
  all. With the app on screen, every flash is themed, wherever in the app it comes from.
- **The contextual action bar is black with yellow controls.** Long-pressing an event, a day's entry
  or a calendar to select it used to raise a grey bar with a white title and a grey back arrow. The
  bar, its title, its icons, the back arrow and the overflow button now take the app's own colours in
  every theme mode, and the overflow and popup menus behind it are pure black with a 2 dp yellow
  border instead of the platform's grey card.

### Packaging
- Built against the patched Fossify Commons `6.1.6-sk9` (from `-sk3`), which is where the themed
  flashes and the black/yellow action bar live; this app needed no code of its own for either.

## 白い熊 予定表 1.10.3+060 — 2026-09-24
Built on Fossify Calendar 1.10.3.

Today is findable again in the monthly view.

### UI & theming
- **Today's cell now carries a border.** The monthly view marked today with a filled circle behind
  the day number, painted in the today-highlight colour — with that slot set to black on a black
  background the circle is invisible and the day number merely turns white, which is easy to lose
  in a cell carrying three or four event bars. Today's whole cell is stroked instead: drawn after
  the event bars, because their backgrounds are opaque and a multi-day bar runs edge to edge, and
  inset by half its stroke so the full thickness stays inside the cell rather than straddling the
  neighbouring grid line. It dims when today falls in a greyed adjacent month, and is skipped in
  the compact 月+日 grid, which draws no boxes at all.
- **One setting marks today in both views.** The border takes its colour and thickness from the
  very slots the weekly view already draws its day boxes with — 今日のボックスの枠線 and its
  thickness row — so 月 and 週 mark today identically and no new setting appeared. Both were still
  at their inherited defaults (the dim grid-line colour at 1 dp, which would have read as one more
  grid line), so a one-time seed sets them to blue `#2979FF` at 3 dp, blue being the one hue the
  black/yellow palette leaves unused. It writes only while the slot and its thickness are
  untouched, so a customisation already made is never overwritten, and both stay editable under
  今日のボックス.

### Fixes
- **The current week's number stopped disappearing.** The week column read 36, 37, 38, nothing,
  40, 41 — the label for the week holding today was painted in the today-highlight colour too,
  black on black. That colour is now picked by visibility: the today highlight first, then the
  today box border accent, and the plain text colour as a last resort, judged after blending the
  colour's alpha over the background rather than on its raw RGB, so the label cannot be lost again.
- The circle behind the day number is untouched and still follows the today highlight, so setting
  that slot to a visible colour gives both cues at once.

## 白い熊 予定表 1.10.3+059 — 2026-09-12
Built on Fossify Calendar 1.10.3.

A restore onto a new phone no longer loses calendars from view.

### Fixes
- **Every calendar comes back after a restore onto another phone.** A calendar's id is this
  phone's auto-increment number, and the old phone's numbers were being applied verbatim: the
  events import re-created each calendar under a fresh id, then the general settings landed the
  old phone's "shown calendars" set over them, so any calendar whose number differed — typically
  after a deleted calendar had left a gap — was filtered out of every view and looked unrestored,
  its events sitting in the database the whole time. Calendar ids now travel in the export only to
  be translated: the shown, quick-filter, auto-backup and default-calendar settings are remapped
  old id → new id **by calendar title** on import.
- **Import order is now calendars → events → settings**, so every title the export names has been
  given this phone's id before the settings that refer to it are applied, and events land in
  calendars that already carry their type, colour and font.
- **Synced calendars keep their visibility on a same-phone restore.** An id the export does not
  list (a CalDAV calendar's — those belong to their account) is kept as it is, unless this phone has
  since handed that very number to one of the listed local calendars, where keeping it would show
  or hide the wrong one. A default calendar that maps to nothing is left as the phone has it.
- **A calendar created by the calendars import starts shown.** It now goes through the same helper
  the app's own "add calendar" uses, so it is visible and quick-filterable at once; the direct
  database insert left it hidden until an event landed in it.
- Exports written before ids travelled import exactly as before; for one of those, ticking the
  missing calendar under the main menu's filter brings its events back.

## 白い熊 予定表 1.10.3+058 — 2026-09-04
Built on Fossify Calendar 1.10.3.

Sister-app automation moves to contract v2. The headline is that this app can now be backed up
**with its data** and restored onto a wiped phone, which is what required the gate to open by
default: a pasted secret cannot survive the wipe it is meant to help you recover from.

### Major features
- **Automation answers out of the box.** The master switch now ships **on**, and the authorization
  token became a separate, opt-in switch — 「Use authorization token?」, off by default — so a
  sister app can drive this app's backup with nothing configured. The token itself still exists,
  still regenerates, and still never travels inside a backup; its row is hidden until the switch
  asks for it, and the secret is not even generated until then. Turning automation off remains the
  way to close this app off entirely.
- **A token sent to this app while it is not asking for one is ignored, never refused.** Tokens
  live in task arguments that outlive the setting they were pasted for, so refusing one would turn
  a single switch into half a batch mysteriously failing.
- **A data door that can restore this app on a clean phone.** A new `ContentProvider` at
  `shiroikuma.yotehyo.automation` answers `describe` / `export` / `import` / `cancel`. `describe`
  reports what this app holds without exporting anything, so a backup app can draw its row and
  judge compatibility before streaming a byte. The archive itself moves through a
  `ParcelFileDescriptor` **the caller opens** — not a path — so the backup app can encrypt and
  checksum it as one of its own files, and the descriptor stops working the moment it is closed.
- **The door knows who is knocking.** Callers are checked three ways: an exact package name (never
  a prefix — a package name is not a namespace anyone owns, and a sideloaded app may call itself
  anything), a cross-check against the uid the kernel reports, and a **pinned signing certificate**,
  which is what still holds on a phone where the real caller is not installed yet.
- **Importing is possible only through that door.** The broadcast receiver is exported without a
  permission, so an import action there would let any app on the phone overwrite this one's data.
- **The backup says which half of a calendar it is keeping.** The `describe` header names local
  events and tasks, their reminders and repeat rules as what is preserved, and states plainly that
  synced-account (CalDAV) calendars are not — those come back from the account itself.

### Fixes
- **Automation replies were never being delivered.** The manifest's `<queries>` named only
  `org.fossify.*` packages, so on Android 11+ package-visibility filtering silently discarded every
  reply broadcast this fork has ever sent: the export ran, wrote correctly, and was never heard of.
  Both sister callers are now named.
- **Progress broadcasts had the same fault in a different shape.** They fell back to an implicit
  broadcast when no reply package was supplied, and since API 26 an implicit broadcast reaches no
  manifest-declared receiver at all. Progress is now sent only when it can actually be addressed.
- **A restore could report success over data that never reached disk.** The backup app force-stops
  an app the instant an import reports success — deliberately, since a live process would write its
  cached preferences back out and undo the import — and that kill leaves an asynchronous write
  nowhere to land. The settings import now commits synchronously, and the import ends with a
  barrier commit that also flushes writes made by shared-library setters this app does not own.
- **Turning automation off could silently fail to stick.** Now that the switch defaults to on, a
  lost write reopens the door rather than leaving it shut, so the three gate settings are written
  synchronously.
- **A retried backup request could kill the app.** The data service returned early — on a stale job
  id, or a restart with no request — before calling `startForeground()`, which the platform requires
  once a foreground start has been requested, on pain of killing the process.
- An import no longer needs an Activity, so it can run into an app that has deliberately never been
  launched; and a large archive is spooled to disk and checked for completeness before anything is
  written.

### Packaging
- `FOREGROUND_SERVICE` no longer stops at API 32, and `FOREGROUND_SERVICE_SPECIAL_USE` is declared,
  as the data door's service requires.

## 白い熊 予定表 1.10.3+056 — 2026-09-03
Built on Fossify Calendar 1.10.3.

### Major features
- **Tick a task off from the calendar.** The icon on every task row is now a checkbox — an empty
  box, a ticked box once done. One tap writes the completion and restyles the row in place,
  struck through and dimmed, with no navigation. Works in both places task rows are drawn, the
  agenda list and the day view, and keys the completion on the occurrence actually tapped, so a
  repeating task's other occurrences are untouched.
- **Unfinished tasks roll over to today.** A one-off task still unticked once its own day is over
  moves forward to today, keeping its clock time, and keeps moving each day until it is ticked —
  so a task set for a day is either done or still in front of you. Ticking it freezes it on the
  day it was completed. It is a real move: `start_ts`/`end_ts` are rewritten, reminders reschedule
  onto the new day, and a CalDAV task is pushed upstream. Repeating tasks are left alone, since
  their occurrences come from the repetition rule rather than the stored timestamp.
- **Fixed entries.** Not everything shaped like a task is a to-do — a record of something that
  happened on its date should stay on that date. A "Fixed entry" switch in the task editor, under
  the date and time, marks one: no checkbox in either list, no "Mark completed" button, no
  mark-completed action on its notification, and the rollover skips it. Turning it on also clears
  any completion the entry picked up while it was a plain task.

### Behavior
- The rollover runs at most once a day, from the single fetch path every view and both widgets go
  through, so it happens whether the app is opened, a widget refreshes, or the day flips while the
  app sits open. It never unfilters a hidden calendar, and refreshes the widgets once rather than
  once per moved task.
- Clock times survive a DST change across a rollover.

### Settings
- **Settings → Tasks → "Roll unfinished tasks over to today"**, on by default, and carried by
  settings export/import. Switching it back on catches up immediately instead of waiting a day.

## 白い熊 予定表 1.10.3+053 — 2026-08-01
Built on Fossify Calendar 1.10.3.

### UI
- Event and task editors: the calendar (account) selector sits directly under the description —
  one of the first decisions about an entry, rather than something to scroll past reminders,
  repetition, attendees and status to reach.

### Packaging
- The fork build counter is zero-padded to three digits everywhere it is rendered as text — the
  `versionName`, the APK filename and the release tag (`+001`, `+053`). Unpadded counters sort
  wrongly in a file list, burying the newest build; three digits fixes the order up to `+999`,
  which the version-code multiplier already caps the counter at. The `versionCode` keeps the plain
  integer, so in-place updates keep working. Nothing already built was renamed.

## 白い熊 予定表 1.10.3+50 — 2026-07-31
Built on Fossify Calendar 1.10.3.

### Integrations
- `LIST_CATEGORIES` states, per item, whether it should start ticked in the caller's picker,
  rather than leaving the picker to guess.
- An export can be **cancelled mid-flight**, and it takes its half-written archive with it, so a
  cancelled backup leaves the directory exactly as it found it.

## 白い熊 予定表 1.10.3+49 — 2026-07-25
Built on Fossify Calendar 1.10.3.

### Integrations
- **Headless backup over a token-gated intent.** The same category export, runnable without
  touching the phone: a sister automation app broadcasts a token-gated intent, the app exports
  itself in the background and replies with the written path and its real size. Progress comes
  back as real counts, never a percentage (`Events 1234/8942`). Off by default; the switch and its
  token live under Export / Import, and the token never travels inside a backup.

## 白い熊 予定表 1.10.3+48 — 2026-07-25
Built on Fossify Calendar 1.10.3. First fork release, so this entry lists the fork in full.

### Major features
- **Granular theming — the 白い熊 予定表 UI page.** One consolidated page controls every colour in
  the app: around 30 slots with a cascading foundation (background / primary / text), covering the
  search bar, top-bar chrome, menus, event text, day boxes, today and weekend styling, grid lines
  and dialogs.
- **Pimlical-style day-box weekly view.** A selectable weekly view built from day boxes:
  configurable headers (Japanese date format by default, Japanese era or any custom pattern),
  per-day-type colours and border thicknesses for today and weekends, and seven individually
  toggleable grid lines each with its own colour and thickness. Weekly views split into
  independent toggles; long-press empty space to add an event or task.
- **Category-based Export / Import.** Pick a persistent export directory (it shows the latest
  export at a glance), then export or import by category — all calendars (events and tasks, as
  standard ICS), general settings, UI and theme with imported fonts riding along, widgets, and
  calendar categories with their styling. Optional in-place app restart after an import.
- **Per-element fonts.** Any text element — events, day-box headers, menus, the view switcher —
  can take its own font family (import your own font files), weight and size, with a live sample.
- **Per-event timezones.** Events carry independent start and end timezones, annotated in the day
  view.
- **Rich calendar categories.** A category can carry its own font and background colour, applied
  throughout the views; Manage calendars shows both the foreground and background colour drops.

### UI & theming
- Pure yellow `#FFFF00` replaces material yellow `#FFEB3B` as the palette yellow, with a one-time
  migration of already-stored colours.
- Dialogs get a configurable accent border and boxed buttons, so they stand out against the black
  background.
- Colour pickers gain an alpha slider and recently-used colours.
- 日週月年 view-switcher buttons in the search bar; a 設定 two-glyph shortcut (設 opens the UI page,
  定 opens Settings); configurable top-bar icons, menu text and settings title/arrow; long-press
  the overflow button for the UI page.
- Swipe up in the left quarter to jump to today, in every view.
- A keyboard-entry HH:MM time picker instead of the clock face.
- Configurable event time format, with a Japanese clock/duration style as the default.
- Black/yellow thin-line launcher icon.
- The UI settings page is indented by hierarchy level, with kxkb-style headings and spacers.

### Fixes & behavior
- Day view: long-press empty space to add an event or task.
- Fixed the week-grid refresh on resume, and event/border overlap.

### Packaging
- Rebranded fork: app id `shiroikuma.yotehyo`, launcher name 白い熊 予定表, so it installs
  side-by-side with Fossify Calendar. The code namespace stays `org.fossify.calendar`.
- Builds against a [patched Fossify Commons](https://github.com/ShiroiKuma0/shiroikuma-commons)
  (6.1.6-sk2 and later) that removes the anti-tamper "fake version" checks a re-signed fork trips,
  and fixes the spots where Commons hard-codes `org.fossify.*` — including the private-contacts
  provider, which had hidden shared contacts' birthdays and anniversaries from this app. The
  in-app sideloading workaround is gone as a result.
- Fork versioning: upstream version plus a `+NNN` build counter.

---

# Changelog
All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [1.12.2] - 2026-11-06
### Changed
- Updated holiday data
- Updated translations

## [1.12.1] - 2026-10-22
### Changed
- Updated translations

## [1.12.0] - 2026-10-10
### Added
- Added holidays for more countries

### Changed
- Updated holiday data
- Updated translations

### Fixed
- Removed padding around monthly calendar widget ([#63])
- Fixed clipped text in the event-list widget ([#521])

## [1.11.0] - 2026-09-23
### Added
- Holidays for New Zealand ([#1157])

### Changed
- Updated holiday data
- Improved holiday management ([#462])
- Updated current time indicator in weekly view
- Monthly calendar widgets now respect grid preference ([#406])
- Updated translations

### Fixed
- Fixed CalDAV sync on Android 11+ ([#656])
- Fixed event text readability on colored backgrounds ([#1065])
- Fixed invisible current time indicator in weekly view ([#99])
- Fixed stuck zoom level in weekly view ([#621])
- Fixed multi-day widget event rendering in monthly widget ([#15])

## [1.10.3] - 2026-02-14
### Changed
- Updated translations

### Fixed
- Fixed crash when changing orientation ([#644])

## [1.10.2] - 2026-02-04
### Fixed
- Fixed crash in event editor when CalDAV sync is disabled ([#1024])

## [1.10.1] - 2026-02-03
### Changed
- Updated holiday data
- Updated translations

### Fixed
- Fixed last used default calendar preference for new events ([#1019])

## [1.10.0] - 2026-01-30
### Added
- Added support for custom fonts
- Location suggestions in event editor using recently used locations ([#393])

### Changed
- Unified the local and synchronized calendar pickers in event editor ([#629])
- Updated holiday data ([#1003])
- Updated translations

## [1.9.0] - 2025-12-16
### Changed
- Replaced "event types" concept with "calendars" ([#629])
- Renamed built-in "Regular event" calendar to "Local calendar"
- Weekday labels now use three-letter abbreviations instead of single letters ([#103])
- Converting all-day events to timed events now respects the default start time and duration ([#917])
- Updated translations

### Fixed
- Fixed crashes and freezing on some devices ([#889])

## [1.8.1] - 2025-11-09
### Changed
- Updated holiday data
- Updated translations

### Fixed
- Fixed startup crash in weekly view ([#550])
- Fixed incorrect weekly view start date in some cases ([#45])
- Fixed issue with Up/Arrow button closing the app ([#870])
- Fixed time drift when switching between views ([#590])

## [1.8.0] - 2025-10-29
### Changed
- Compatibility updates for Android 15 & 16
- Removed permission to access network state (it was added accidentally) ([#826])
- Updated holiday data
- Updated translations

## [1.7.0] - 2025-10-16
### Changed
- Events shown in adjacent months are no longer dimmed ([#808])
- Updated translations

### Fixed
- Fixed missing email notifications for attendees in some cases ([#135])
- Fixed missing attendees list when using some specific providers ([#818])

## [1.6.2] - 2025-10-09
### Changed
- Synchronized events with unspecified status are now treated as confirmed ([#761])
- Updated translations

### Fixed
- Fixed event duplication when editing instances of recurring events ([#138])
- Fixed old reminders not being removed when moving events ([#486])
- Fixed drag and drop copying events instead of moving them ([#706])
- Fixed crash when editing events with attendees ([#34])
- Fixed event edits being silently discarded on back press ([#49])
- Fixed synchronization issues when editing events in a recurring series ([#641])

## [1.6.1] - 2025-09-01
### Changed
- Declined events will no longer trigger notifications ([#732])
- Updated translations

### Fixed
- Fixed incorrect widget font size on foldable devices ([#337])
- Fixed missing or delayed reminders in some cases ([#217])

## [1.6.0] - 2025-08-21
### Added
- Holidays for Philippines ([#729])

### Changed
- Updated translations

## [1.5.0] - 2025-07-22
### Added
- Holidays for Guatemala ([#682])

### Changed
- Updated translations

### Fixed
- Audio stream preference now works correctly ([#394])
- Fixed "today" highlight alignment in month view ([#603])

## [1.4.0] - 2025-07-05
### Added
- Holidays for Vietnam ([#613])
- Holidays for Hong Kong ([#574])

### Changed
- Updated translations

## [1.3.0] - 2025-05-13
### Added
- Support for setting event visibility ([#148])
- Option to hide date header in event list widget ([#484])
- Holidays for Bangladesh

### Changed
- Updated some in-app icons for consistency ([#567])
- Updated translations
- Updated holiday data

### Fixed
- Addressed a glitch when long pressing in quick filter
- Fixed age calculation for birthdays from private contacts ([#196])
- Fixed incorrect time in some events imported via ICS files ([#262])
- Fixed "Go to today" button in weekly view ([#551])

## [1.2.0] - 2025-01-26
### Added
- Added ability to export event colors in ICS files (#188)
- Added ability to quickly filter calendars on long press (#309)
- Added state-specific and optional holidays (#379, #413)

### Changed
- Other minor bug fixes and improvements
- Added more translations

### Fixed
- Fixed issue with "Mark completed" notification button (#156)
- Fixed cut-off text in month view on some devices (#265)
- Fixed broken weekly repetition in some timezones (#408)
- Fixed "Mark completed" button color in black & white theme (#357)
- Fixed invisible attendee suggestions (#41)

## [1.1.0] - 2024-11-15
### Added
- Added support for event status

### Changed
- Replaced checkboxes with switches
- Other minor bug fixes and improvements
- Added more translations

### Removed
- Removed support for Android 7 and older versions

### Fixed
- Resolved issue with multi-day all-day events not displaying on the top bar
- Fixed task opening functionality from widgets
- Fixed resizing issue in date widget
- Fixed opacity for incomplete tasks in widgets
- Fixed spanish translation for saturday.

## [1.0.3] - 2024-03-12
### Changed
- Highlight weekends in print mode.
- Updated holidays for some countries.
- Added some translations.

### Fixed
- Fixed month view issue on Google Pixel 8 Pro.
- Fixed event color dots on monthly and daily view.
- Fixed incorrect timezone when import ICS files.

## [1.0.2] - 2024-01-02
### Fixed
- Fixed import compatibility with Simple Calendar.
- Fixed foss flavor configuration.

## [1.0.1] - 2024-01-02
### Fixed
- Fixed import compatibility with Simple Calendar.

## [1.0.0] - 2024-01-01
### Added
- Initial release

[#15]: https://github.com/FossifyOrg/Calendar/issues/15
[#34]: https://github.com/FossifyOrg/Calendar/issues/34
[#45]: https://github.com/FossifyOrg/Calendar/issues/45
[#49]: https://github.com/FossifyOrg/Calendar/issues/49
[#63]: https://github.com/FossifyOrg/Calendar/issues/63
[#99]: https://github.com/FossifyOrg/Calendar/issues/99
[#103]: https://github.com/FossifyOrg/Calendar/issues/103
[#135]: https://github.com/FossifyOrg/Calendar/issues/135
[#138]: https://github.com/FossifyOrg/Calendar/issues/138
[#148]: https://github.com/FossifyOrg/Calendar/issues/148
[#196]: https://github.com/FossifyOrg/Calendar/issues/196
[#217]: https://github.com/FossifyOrg/Calendar/issues/217
[#262]: https://github.com/FossifyOrg/Calendar/issues/262
[#337]: https://github.com/FossifyOrg/Calendar/issues/337
[#393]: https://github.com/FossifyOrg/Calendar/issues/393
[#394]: https://github.com/FossifyOrg/Calendar/issues/394
[#406]: https://github.com/FossifyOrg/Calendar/issues/406
[#462]: https://github.com/FossifyOrg/Calendar/issues/462
[#484]: https://github.com/FossifyOrg/Calendar/issues/484
[#486]: https://github.com/FossifyOrg/Calendar/issues/486
[#521]: https://github.com/FossifyOrg/Calendar/issues/521
[#550]: https://github.com/FossifyOrg/Calendar/issues/550
[#551]: https://github.com/FossifyOrg/Calendar/issues/551
[#567]: https://github.com/FossifyOrg/Calendar/issues/567
[#574]: https://github.com/FossifyOrg/Calendar/issues/574
[#590]: https://github.com/FossifyOrg/Calendar/issues/590
[#603]: https://github.com/FossifyOrg/Calendar/issues/603
[#613]: https://github.com/FossifyOrg/Calendar/issues/613
[#621]: https://github.com/FossifyOrg/Calendar/issues/621
[#629]: https://github.com/FossifyOrg/Calendar/issues/629
[#641]: https://github.com/FossifyOrg/Calendar/issues/641
[#644]: https://github.com/FossifyOrg/Calendar/issues/644
[#656]: https://github.com/FossifyOrg/Calendar/issues/656
[#682]: https://github.com/FossifyOrg/Calendar/issues/682
[#706]: https://github.com/FossifyOrg/Calendar/issues/706
[#729]: https://github.com/FossifyOrg/Calendar/issues/729
[#732]: https://github.com/FossifyOrg/Calendar/issues/732
[#761]: https://github.com/FossifyOrg/Calendar/issues/761
[#808]: https://github.com/FossifyOrg/Calendar/issues/808
[#818]: https://github.com/FossifyOrg/Calendar/issues/818
[#826]: https://github.com/FossifyOrg/Calendar/issues/826
[#870]: https://github.com/FossifyOrg/Calendar/issues/870
[#889]: https://github.com/FossifyOrg/Calendar/issues/889
[#917]: https://github.com/FossifyOrg/Calendar/issues/917
[#1003]: https://github.com/FossifyOrg/Calendar/issues/1003
[#1019]: https://github.com/FossifyOrg/Calendar/issues/1019
[#1024]: https://github.com/FossifyOrg/Calendar/issues/1024
[#1065]: https://github.com/FossifyOrg/Calendar/issues/1065
[#1157]: https://github.com/FossifyOrg/Calendar/issues/1157

[Unreleased]: https://github.com/FossifyOrg/Calendar/compare/1.12.2...HEAD
[1.12.2]: https://github.com/FossifyOrg/Calendar/compare/1.12.1...1.12.2
[1.12.1]: https://github.com/FossifyOrg/Calendar/compare/1.12.0...1.12.1
[1.12.0]: https://github.com/FossifyOrg/Calendar/compare/1.11.0...1.12.0
[1.11.0]: https://github.com/FossifyOrg/Calendar/compare/1.10.3...1.11.0
[1.10.3]: https://github.com/FossifyOrg/Calendar/compare/1.10.2...1.10.3
[1.10.2]: https://github.com/FossifyOrg/Calendar/compare/1.10.1...1.10.2
[1.10.1]: https://github.com/FossifyOrg/Calendar/compare/1.10.0...1.10.1
[1.10.0]: https://github.com/FossifyOrg/Calendar/compare/1.9.0...1.10.0
[1.9.0]: https://github.com/FossifyOrg/Calendar/compare/1.8.1...1.9.0
[1.8.1]: https://github.com/FossifyOrg/Calendar/compare/1.8.0...1.8.1
[1.8.0]: https://github.com/FossifyOrg/Calendar/compare/1.7.0...1.8.0
[1.7.0]: https://github.com/FossifyOrg/Calendar/compare/1.6.2...1.7.0
[1.6.2]: https://github.com/FossifyOrg/Calendar/compare/1.6.1...1.6.2
[1.6.1]: https://github.com/FossifyOrg/Calendar/compare/1.6.0...1.6.1
[1.6.0]: https://github.com/FossifyOrg/Calendar/compare/1.5.0...1.6.0
[1.5.0]: https://github.com/FossifyOrg/Calendar/compare/1.4.0...1.5.0
[1.4.0]: https://github.com/FossifyOrg/Calendar/compare/1.3.0...1.4.0
[1.3.0]: https://github.com/FossifyOrg/Calendar/compare/1.2.0...1.3.0
[1.2.0]: https://github.com/FossifyOrg/Calendar/compare/1.1.0...1.2.0
[1.1.0]: https://github.com/FossifyOrg/Calendar/compare/1.0.3...1.1.0
[1.0.3]: https://github.com/FossifyOrg/Calendar/compare/1.0.2...1.0.3
[1.0.2]: https://github.com/FossifyOrg/Calendar/compare/1.0.1...1.0.2
[1.0.1]: https://github.com/FossifyOrg/Calendar/compare/1.0.0...1.0.1
[1.0.0]: https://github.com/FossifyOrg/Calendar/releases/tag/1.0.0
