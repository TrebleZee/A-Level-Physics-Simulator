# TASK-158 NEA Draft — Preference Defaults and Persistence Tests

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 26 November 2026
**Tested:** `AppPreferencesTest`
**Purpose:** Check preference defaults, persistence, and theme validation.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Load preferences from a missing file | Dark theme and Show Tooltips enabled | Defaults returned | Pass |
| Save Light theme and disabled tooltips, then load a new instance | Saved values are restored | Both values restored | Pass |
| Set theme to `Sepia` | Unsupported theme is rejected | `IllegalArgumentException` thrown | Pass |

**Conclusion:** All 3 preference tests passed.
