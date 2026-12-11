# Recall Notes (Revara)

A study app: put notes into units, and Recall Notes turns them into flashcards and quizzes, schedules reviews,
and lets you search your notes. It works offline. An AI service for written answers is optional and off by default.

Version 2.3.0. Android 7.0 and later.

## Getting the best out of it

1. **One unit per topic.** "Cell division", not "Biology". Small units make better quizzes.
2. **Write notes as `Term: meaning`**, one per line. Each line becomes a flashcard. You can also import text files and PDFs.
3. **Open Today every day and tap Start review.** Cards you find hard come back sooner. Grade honestly: Again, Hard, Good or Easy.
4. **Turn on the daily reminder** (Settings → Reminders) and set an exam date so Today counts down to it.
5. **Use Ask to search your notes.** It runs on the phone. For written answers, add your own AI service and key in
   Settings → Ask your notes. Answers are labelled as AI-generated and shown with the passages they came from, so check them.
6. **Back up before changing phones** (Settings → Data → Back up now). Backups are the only copy outside the phone.
7. Use the Focus timer on the Cards tab for timed study blocks.
8. **Practise tricky cards** (Cards tab, or a unit's page) to drill only the cards you have got wrong. Each Good or Easy takes one miss off.
9. Tapped the wrong grade? **Undo last grade** puts the card back.

## What changed in 2.3.0

| Area | Change |
| --- | --- |
| Build | Android Gradle Plugin 9.4.1 with its built-in Kotlin (2.2.10); the separate Kotlin Android plugin is removed. Gradle 9.9.4 and refreshed wrapper scripts. |
| Platform | Compiles against Android 17 (API 37). Still targets Android 16 (API 36), so no Android 17 behaviour changes apply yet. |
| Libraries | AndroidX core 1.19.1, appcompat 1.8.0, webkit 1.18.0. |
| Stability | If Android stops the WebView's renderer (for example when memory is low), the app reloads the page instead of crashing. Notes are kept. |
| Cleanup | Removed the deprecated WebSQL setting, which the app never used. |

## What changed in 2.2.0

| Area | Change |
| --- | --- |
| Platform | Targets Android 16 (API 36), up from 14. Android Gradle Plugin 8.13.2, Gradle 8.14.9, Kotlin 2.2.10, AndroidX core 1.17, appcompat 1.7.1, webkit 1.14. |
| Edge to edge | Android 15+ draws apps under the status and navigation bars and ignores `adjustResize`. The page now keeps clear of the bars, the camera cutout and the keyboard, and the bars take the theme's colour (dark in dark mode). |
| Back | Uses the predictive-back API (`onBackPressed` is no longer called on Android 16). Back closes an open sheet first, then goes back a page, then leaves the app. |
| Bug | Long note or unit names made the page wider than the phone and cut off buttons on the right. |
| Bug | Ask: highlighting matched terms could break the passage's HTML when a search word was "mark", "amp" or "quot". |
| Bug | The quiz said "New best" when a score only tied the old best. |
| Contrast | Dark mode: grade buttons had white text on pastel colours (under 2:1); the text is now dark. The index card's ruled lines are lighter. |
| Accessibility | Settings fields had internal names such as "dailyGoal" as their screen-reader labels; they now use the visible wording. |
| Look | Cards and rows lift off the paper with a soft shadow (a hairline edge in dark mode), each unit's tab fills with mint as cards are mastered, headings get a highlighter stroke, today is outlined in the heatmap, and tablets get two columns. |
| New | Edit a note (Read → Edit). Lines you leave unchanged keep their review progress. |
| New | Practise tricky cards, built from the missed-answer counts the app already kept. |
| New | Undo last grade during a review. |

## What changed in 2.1.0

| Area | Change |
| --- | --- |
| Bug | The tab row is now hidden on Settings (it was meant to be; a style rule overrode it). |
| Touch | Every tab, chip and small button is at least 44px tall. An automated check found 62 undersized controls across 8 screens before and 3 after (all hidden file inputs). |
| Contrast | "Delete", "Erase" and "×" text went from about 3.9:1 to above 4.5:1. |
| Motion | Press feedback on buttons, list rows arrive in sequence, the toast and sheets animate in and out, a right quiz answer pulses. All of it switches off with the phone's reduced-motion setting. |
| Numbers | Counts and timers use fixed-width digits so they do not jiggle. |
| Background | A light paper grain instead of a flat fill. |
| AI | A loading state while the AI writes, and every AI answer (including saved ones) is labelled. |
| Privacy | A Privacy page in Settings → Data. "Erase everything" now also removes the AI key. Android cloud backup of app data is off, so "everything stays on this phone" is true. |

### Checked and left as it was

- User text is escaped everywhere it is shown, and the page has a strict Content-Security-Policy.
- The AI key is entered by you, stays on the phone, is only sent to the https endpoint you set, and is left out of backups.
- No account, analytics, ads, subscriptions, reviews or uploads, so those checklist items do not apply.

## How it is built

- `app/src/main/assets/www/` — the app itself: `index.html`, `app.css`, `app.js`, fonts and pdf.js. No framework.
- `MainActivity.kt` — WebView host and the `RecallNative` bridge (`postJson`, `saveFile`, `setReminder`, `requestNotifications`, `setBars`).
- `Reminders.kt` — the daily reminder (AlarmManager and a notification), restored after a restart.

## Build

Push to GitHub: the **Build APK** workflow builds a debug APK and publishes it under Releases as `RecallNotes.apk`.
Locally, with JDK 17 or later: `./gradlew assembleDebug`.

## Installing and signing

- Builds are signed with `app/debug.keystore` from this repo, so each build installs over the previous one.
- That is not the key the original 2.0.4 APK was signed with. To move from the original, **save a backup in the old
  app first**, uninstall it, install this one, then restore the backup. Uninstalling deletes the notes.
- This repo is public, so the debug key is public too. For a Play Store release, sign with a private release key.

## Known limits

- With Android backup off, notes do not move to a new phone by themselves. Use Back up now and Restore.
- Reminders use an inexact daily alarm, so they can arrive some minutes late.
- 2.2.0 was tested in a desktop browser at phone and tablet size, and the APK builds locally. It has not been run on a phone or emulator, so check edge-to-edge spacing, the bar colours and Back on a real Android 15/16 device.
