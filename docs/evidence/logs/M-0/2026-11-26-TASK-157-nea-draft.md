# TASK-157 NEA Draft — Persistent App Preferences

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 26 November 2026
**Development:** Added `AppPreferences` to hold and persist the Dark/Light theme and Show Tooltips preference. It supplies defaults, validates loaded and assigned values, and reads/writes a properties file.
**Design note (review):** The preferences are encapsulated separately from the view/controller code and accept a file path for isolated testing. Add the student's own reasoning for this design choice.
**Testing:** Compilation succeeded during implementation. Subsequent `AppPreferencesTest` coverage verifies defaults, saving/reloading values, and rejection of an unsupported theme (3 tests passed).
**Next step:** Continue with settings controls that apply, save, and cancel these preferences.
