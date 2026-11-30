# TASK-159 NEA Draft — Settings Apply, Save, and Cancel

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 26 November 2026
**Development:** Connected the Settings window to the Dark/Light theme and Show Tooltips preferences. Apply updates the running app without saving, Save persists and closes, and Cancel or closing restores the preferences from when the window opened. Theme changes are applied to open application views.
**Design note (review):** The controller coordinates preference edits while `AppPreferences` owns persistence. Add the student's own reasoning for this separation and the chosen Apply/Save/Cancel interaction.
**Testing:** Settings and preference regression tests — expected the selected theme and preference values to be applied or restored according to the action; 12 tests passed.
**Next step:** Verify these interactions and theme selection across all application views.
