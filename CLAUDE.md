# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What this repo is

This is **shiroikuma-yotehyo** — a personal fork of [Fossify Calendar](https://github.com/FossifyOrg/Calendar)
(`https://github.com/ShiroiKuma0/shiroikuma-yotehyo`). Upstream is an open-source, privacy-focused
Android calendar/agenda app written in Kotlin (API 26–36), built on `org.fossify:commons`.

We rebrand it and develop our own changes on top of upstream.

## Branches

- **`main`** — tracks upstream Fossify Calendar verbatim (kept in sync via the fork). Do not develop here.
- **`custom`** — our development branch. All rebranding and feature work lives here.

`origin` is the personal fork (`git@github.com:ShiroiKuma0/shiroikuma-yotehyo`). Upstream
(`FossifyOrg/Calendar`) is the source we rebase onto.

## Fork identity (vs. upstream)

| Thing                | Upstream                | This fork                                            |
|----------------------|-------------------------|------------------------------------------------------|
| Application ID       | `org.fossify.calendar`  | `shiroikuma.yotehyo`                                 |
| App label (launcher) | `Calendar`              | `白い熊 予定表`                                       |
| Code namespace       | `org.fossify.calendar`  | `org.fossify.calendar` (**unchanged** — see below)   |

**Why the namespace stays `org.fossify.calendar`:** ~50 source files import `org.fossify.calendar.R`,
`org.fossify.calendar.BuildConfig`, and `org.fossify.calendar.databinding.*`. Those classes are generated
under the Gradle `namespace`, not the `applicationId`. AGP decouples the two, so we change only the
**installed application id** (`APP_ID`) and keep the **namespace** (`APP_NAMESPACE`) at the upstream value.
Changing the namespace would break every one of those imports.

These are wired through `gradle.properties` and `app/build.gradle.kts`:
- `gradle.properties`: `APP_ID=shiroikuma.yotehyo`, `APP_NAMESPACE=org.fossify.calendar`
- `app/build.gradle.kts`: `applicationId = APP_ID`, `namespace = APP_NAMESPACE`
- App label: `app/src/main/res/values/strings.xml` → `app_launcher_name`

## Sync, commit, release

Sync, commit and release are the global skills **“up”**, **“c”** and **“p”**, with this repository's
sheet `~/.claude/skills/up/repos/shiroikuma-yotehyo.md` (facts: remotes, build command, what must
survive a sync, conflict patterns) and the rules `~/.claude/skills/up/RULES.md`. There are no local
skills. Our changelog is `CHANGELOG-shiroikuma.md`; `CHANGELOG.md` is upstream's and is not touched.

## Versioning

**Upstream tracking: `git`** — `custom` is rebased onto the tip of upstream's `main`. The values live in
`gradle.properties`, and `app/build.gradle.kts` puts the version together:

- **versionName** = `<VERSION_NAME>+<pin>+<NNN>`, e.g. `1.12.2+2026-11-07.16-03.g0a936ec8+013`. The pin is
  the upstream commit the fork sits on (merge base with `main`, UTC); `NNN` is `BUILD_NUMBER`, three
  digits in the name, a plain integer on disk, `+000` again on every new upstream base.
- **versionCode** = `FORK_VERSION_CODE`, a plain number, one higher with every build, never reset.
- `VERSION_NAME` and `VERSION_CODE` are upstream's own keys; the rebase brings them.
- `BUILD_NUMBER` and `FORK_VERSION_CODE` hold the **next** build's numbers; `buildFoss` raises both.
- The APK is `shiroikuma-yotehyo_<versionName>.apk`, one universal APK. Builds up to `1.12.2+012` are
  named `…_arm64-v8a.apk`, and `+1` … `+52` are unpadded; nothing already built is renamed.

## Building

Toolchain: **JDK 21** (the default `java` on PATH is too old for AGP 9.x), Android SDK at
`/home/shiroikuma/android-sdk` (configured in the gitignored `local.properties`), Gradle via the wrapper.

```bash
JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64 ./gradlew buildFoss < /dev/null
```

`buildFoss` (defined in `app/build.gradle.kts`):
1. runs `assembleFossRelease`,
2. copies the signed APK to `~/tmp/shiroikuma-yotehyo_<versionName>.apk` and refuses to overwrite one,
3. raises `BUILD_NUMBER` and `FORK_VERSION_CODE` in `gradle.properties`.

Other useful Gradle tasks: `assembleFossRelease`, `assembleFossDebug`, `detekt`, `lintFossDebug`.

**Product flavors:** `foss` (fully open — all features unlocked, donate link),
`gplay` (Google Play). **We build `foss`.** Debug builds get a `.debug` app ID suffix.

### Signing
Release signing is non-interactive via `keystore.properties` (gitignored). This fork **reuses the
`shiroikuma-denwa` keystore**: `/home/shiroikuma/.android-keystores/shiroikuma-denwa.jks`, alias `denwa`.
Without `keystore.properties` (or `SIGNING_*` env vars) the build is unsigned and will not install.

## Delivering to the phone — always, never installing

**Every signed build is delivered to the phone automatically — no asking** (白い熊, 2026-11-22; this
replaces the older "ask before every push" rule). After `buildFoss` succeeds, run the global
**/after-build** flow: `/adb-check` (unsandboxed), then `adb push` the APK to `/sdcard/tmp/`, or `/scp`
to `skhw:~/tmp/` when adb does not reach the phone — one path only — and disconnect wireless adb at the
end of the batch.

- **Never install the APK** (`adb install`). It is only pushed; 白い熊 installs it from `/sdcard/tmp/`.
- **Only the signed release APK is delivered.** An unsigned or debug build stays in `~/tmp`.
- Say plainly which file landed and where.

## Notes from the last rebase

**What upstream 1.12.2 changed under the fork** (rebased 2026-11-22, from 1.10.3):
- The week view's "now" marker is upstream's drawn `views/CurrentTimeIndicatorView` (the `weekly_now`
  9-patch is gone). The fork adds `setColor()` to it, and `WeekFragment` passes the "today" role.
- The monthly widget's own "Show a grid" switch and `Config.widgetShowGrid` are gone; the widget follows
  the app's grid setting.
- "Add holidays" became **"Manage holidays"** (`R.id.manage_holidays`, `dialogs/ManageHolidaysDialog`),
  and the import moved from `MainActivity` into `helpers/HolidayHelper`, which takes the fork's
  `DEFAULT_HOLIDAYS_COLOR` constant. The dialog is a pure choice list of selection marks; the fork adds
  the `LIST_DIVIDER` line between the chosen countries and the rest.
- Upstream itself builds against Commons 7.1.3 now, so the patched Commons needed no re-cut.

## Architecture (upstream Fossify Calendar)

- **Entry/UI:** `MainActivity` hosts month/week/day/year/event-list views (fragments under
  `fragments/`); event/task editing in `activities/` (e.g. `EventActivity`, `TaskActivity`).
- **Persistence:** Room database (`libs.bundles.room`, KSP-generated; schemas under `app/schemas`).
  Models in `models/`, DAOs/helpers under `helpers/`.
- **Config:** `Config` (SharedPreferences wrapper) accessed via a `context.config` extension.
- **Widgets:** monthly / event-list / today's-date app widgets (declared in `AndroidManifest.xml`).
- **Fossify Commons:** heavy reliance on `org.fossify:commons` for base activities, theming, dialogs,
  and shared utilities (e.g. `ensureBackgroundThread`). Check commons source when base behavior is unclear.

## Key configuration files

- `gradle.properties` — fork identity + versioning (`APP_ID`, `APP_NAMESPACE`, `VERSION_NAME`, `VERSION_CODE`, `BUILD_NUMBER`).
- `app/build.gradle.kts` — Android config, flavors, signing, the fork version computation, and the `buildFoss` task.
- `gradle/libs.versions.toml` — single source of truth for dependency / SDK / Java versions.
- `keystore.properties`, `local.properties` — machine-local, **gitignored** (signing creds + SDK path).

## Patched Fossify Commons (anti-tamper removed + fork-package fixes)

This fork builds against **our patched Fossify Commons**, not the upstream binary. Upstream Commons
6.1.x and later shows a "You are using a fake version of the app…" dialog whenever the installed app id is not
`org.fossify.*` — always the case for us (`shiroikuma.*`). (Its "Customize colors" screen is gone from
the fork as of `-sk18`; this app has no such Settings row and no `CustomizationActivity` entry.)

- **Source:** the `shiroikuma-commons` fork (`~/git/shiroikuma-commons`, branch `custom`), which strips
  Commons' anti-tamper "fake version" / sideloading checks out entirely **and** carries fork-package
  fixes for spots where Commons hard-codes `org.fossify.*` (documented in that repo's CLAUDE.md).
- **Delivery:** published to the local Maven repo, consumed as `commons = "7.1.3-sk13"` in
  `gradle/libs.versions.toml` (`mavenLocal()` is already a repository in `settings.gradle.kts`).
- **Commons 7 (+090, 2026-11-22):** `7.1.3-sk1` is every patch of `6.1.6-sk1`–`sk19` replayed onto
  upstream Commons 7.1.3, so the `-skN` labels below name the 6.1.6-line revision that introduced each
  patch; all of them are in `7.1.3-sk1`. The move changed only the flavour bool: `hide_google_relations`
  became `is_google_play_build` (inverted; false for foss, true for gplay) in the flavours' `bools.xml`
  and in `MainActivity`'s two checks. Later Commons changes are published as `7.1.3-sk2`, ….
- **`7.1.3-sk2` (+010, 2026-11-23):** the 16 strings Commons lacked in Japanese; a pin bump only.
- **`7.1.3-sk10` (+014, 2027-01-01):** the family's file dialog and share dialog. **Nothing in this app opens
  Android's picker or share sheet itself:** use the contracts `SaveFile`, `OpenFile`, `OpenFiles`,
  `ChooseDirectory` with a kind from `helpers/FileKinds.kt`, launched through `launchPicker`; from inside a
  dialog `chooseDirectoryPath` (`extensions/Activity.kt`). The answer may be a `file:` address, so write with
  `SkFiles.write`, create with `SkFiles.createIn` (never `createFile`, which doubles the ending), and take a
  directory with `SkFiles.document`. `FilesAccess.askAtStart` in `MainActivity` takes an intent without an
  action for a start by hand, so an intent that opens `MainActivity` on something carries an action
  (`SplashActivity`).
- **`7.1.3-sk11` (+015, 2027-01-01):** no way back to Android's picker or share sheet: without the access to
  all files the file dialog asks for it each time, and "Not now" chooses nothing. A pin bump here.
- **`7.1.3-sk12` (+016, 2027-01-01):** `AppLanguage.tag`, set once in `App.onCreate`, gives every screen of the
  Commons the app's own language. `SkFiles.createIn` numbers a taken name, so show `file.name`.
- **`7.1.3-sk13` (+017, 2027-01-01):** the "During the day at hh:mm" reminder opens `FamilyTimePicker`, not
  Android's clock. A pin bump here.
- Because Commons itself no longer nags, this app carries **no** in-app workaround — no `getPackageName`
  spoof, no `SIDELOADING_FALSE`, no `res/raw/keep.xml`.

**Fork-package fix relevant here:** `MyContactsContentProvider` used to return an empty list for
non-`org.fossify.*` consumers, hiding the Contacts app's shared private/local contacts (and their
birthdays/anniversaries) from this app. Fixed in the commons fork as of `-sk2` — nothing to change in
this repo beyond the pin.

**Private contacts from our Contacts fork (`-sk10`):** stock `getMyContactsCursor()` asked only
`org.fossify.commons.contactsprovider`, which nothing on 白い熊's phone serves, so this app never saw
shiroikuma-renrakusaki's private ("Phone storage (not visible by other apps)") contacts or their
birthdays/anniversaries. `-sk10` asks `shiroikuma.renrakusaki[.debug].contactsprovider` first, and the
library manifest adds the `<queries>` packages that make renrakusaki visible to this app.
**Access is renrakusaki's decision, by package name:** since renrakusaki 1.6.0+091 its provider admits
the callers on its own list (renrakusaki → UI settings → Private contacts → "Apps allowed to read
them"). `shiroikuma.yotehyo` is on that list by default, and a `.debug` build is let in when its release
id is. The `uses-permission` entries for renrakusaki's `READ_PRIVATE_DATA` that sk10's manifest also
merges in are not what grants access — neither is the shared `shiroikuma-denwa.jks` key. renrakusaki
answers only while its "Show private contacts…" setting is on. Nothing to change in this repo beyond
the pin.

**Dialog frame and buttons (`-sk3`, `-sk12`, `-sk18`):** `setupDialogStuff` draws a frame round every
dialog — so a dialog is visible against the black app background — and its buttons as outlined pills.
The frame's colour is the commons role `UiRole.DIALOG_FRAME`, which follows the accent until it is set
on the UI page; it is not seeded. This app seeds only the width (2 dp) and the boxed-button switch
(`seedDialogStyleIfNeeded`) and turns the pill buttons on (`seedPillDialogButtonsIfNeeded`); all of it
is under "Dialogs" in 白い熊 予定表 UI (`ThemeActivity`).

**Black/yellow CAB + popup menus (`-sk4`/`-sk5`, `-sk8`):** the contextual action bar is colored in
code (`MyRecyclerViewAdapter`, and `MyRecyclerViewListAdapter` as of `-sk8`) — black bar with
accent-colored title, icons, back arrow and overflow — and the dark / You popup-menu backgrounds get a
pure-black fill with a 2 dp accent border. Nothing to do in this repo beyond the pin.

**Theme-styled toasts (`-sk6`, `-sk9`):** every toast raised through Commons' `Context.toast()` /
`showErrorToast()` — which is *all* of them, this app never builds a `Toast` itself — is drawn with a
custom view instead of the system's white bubble: `getProperBackgroundColor()` fill,
`getProperPrimaryColor()` text, a 2 dp primary-color stroke and an 8 dp corner radius, i.e. black with
yellow text and a rounded yellow border on our palette. A non-activity context (receiver, service,
worker) borrows the resumed activity via `helpers/ForegroundActivity` when the app is on screen
(`-sk9`); with nothing on screen it falls back to the plain system toast, because API 30+ silently
drops custom toast views from a backgrounded app. So the "Saving…" flash on saving an event is themed.

**UI default palette:** black `#000000` + **pure yellow `#FFFF00`** (`PALETTE_BLACK` /
`PALETTE_YELLOW` in `helpers/Constants.kt`, written there once). Never material yellow `#FFEB3B`.

### Colours are roles — nothing in XML (`-sk18`/`-sk19`, +086 to +089)

- **The role tables.** The commons' is `helpers/UiRoles.kt` (`UiRole`; `uiColor` / `setUiColor` /
  `resetUiColor`, stored under `ui_role_<key>`). This app's own is `ThemeSlot` in
  `extensions/ThemeColors.kt` (95 roles). A slot with `role = UiRole.X` IS that commons role under the
  app's label; `migrateSlotsToRoles()` moves older overrides at every start and after an import.
  Defaults live in `themeDefault()` and name only the `PALETTE_*` constants or another role.
- **No colour in XML.** No layout, style or in-app drawable carries a colour, and
  `res/values/colors.xml` is gone. Shapes are built in code: `extensions/Shapes.kt` (event block, list
  colour bar, time-entry digit box, shortcut icon, the week view's hairlines) and the commons helpers
  (`pillDrawable`, `rowSelectorDrawable`, `circleDrawable`, `sectionFrameDrawable`). **A new widget
  gets a new role in the same change**, shown on the UI page in the section of its item. Left in XML
  on purpose: the launcher icon grounds, the home-screen widgets' shapes and grid lines (the launcher
  draws them), and the white placeholder fill of vector icons.
- **The search filters** (+018): `views/FilterHead.kt` (the look, order and pins; a port of 書類管理's
  `SkFilterHead.kt`), `helpers/SearchFilters.kt` (calendar and kind; kept only while the search is open) and
  `MainActivity` (`setupSearchFilters`, `updateSearchFilters`). Their keys start with `theme_filter_head.`; the
  screen, group and chip ids in them are stored, so never rename one. The heights are the commons' `UiSize`,
  shared with the file dialog. App strings are `filter_head_…`: a string named like one of the commons'
  (`sk_filter_…`) would replace it in the file dialog.
- **The UI page** (`activities/ThemeActivity.kt`) is a folding accordion with a draggable chip index
  (`UiSection`, `addSectionIndex`, `addSection`). Section order and fold state are
  `Config.uiSectionOrder` / `uiSectionsOpen`, stored under `theme_ui_…` so they travel in the UI
  export. **Section keys are stored — never rename one.** Every row has an icon (`RowIcon`); "Reset
  section order" and "Reset all colours" are in Maintenance.
- **The Settings screen's** icons and pills are applied in `SettingsActivity.styleRows()`; a new
  Settings row is added there too.
- **Date pickers** are the commons `FamilyDatePicker` through `dialogs/DatePickDialog.kt`
  (`familyDatePicker`; `showDays` / `showMonth` for the month and year "go to" dialogs), never the
  platform `DatePickerDialog`.
- The full rules are the global **black-yellow-theme** skill.

**On a fresh machine, or after an upstream bump changes the Commons version — republish before building:**

```bash
cd ~/git/shiroikuma-commons
git checkout <new-commons-tag>     # then re-apply all patches (anti-tamper strip + fork-package fixes)
JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64 ./gradlew :commons:publishToMavenLocal -PVERSION=<ver>-skN
```

Then set this app's `commons` pin to the same `<ver>-skN` (currently `7.1.3-sk13`; `-skN` is our patch
revision — see the commons fork's CLAUDE.md). The patched AAR lives only in `~/.m2`, not in the repo.

## Commit convention — no Claude attribution

Do **not** add any `Co-Authored-By: Claude …` trailer — nor a "🤖 Generated with Claude Code" / Anthropic-attribution line — to commit messages or PR bodies in this repo. 白い熊 does not want Claude attribution in the history; this **overrides** the harness's default to append such a trailer. End commit messages at the last line of the body. (The existing history was scrubbed of these trailers on 2026-06-08; the global rule lives in `~/.claude/CLAUDE.md`.)
