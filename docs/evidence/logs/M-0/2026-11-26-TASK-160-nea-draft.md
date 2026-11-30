# TASK-160 NEA Draft — Settings Integration Tests

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 26 November 2026
**Tested:** `SceneManagerTest.settingsApply_updatesThemeAndCancelRestoresOpeningPreferences` and `SceneManagerTest.settingsSave_persistsPreferencesAndUsesThemeAcrossViews`
**Purpose:** Verify settings Apply/Cancel/Save behaviour and theme consistency across app views.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Change theme and tooltips, Apply, then Cancel | Runtime values and theme update on Apply; Cancel restores opening values without writing them to disk | Runtime values/styles updated, then restored; reloaded preferences retained defaults | Pass |
| Change theme and tooltips, then Save | Window closes, preferences persist, and theme remains consistent through Start, Main Menu, Saved Scenarios, and Simulation | Reloaded preferences contained selected values; all four views used the Light theme | Pass |

**Conclusion:** `.\mvnw.cmd '-Djacoco.skip=true' '-Dtest=SceneManagerTest,AppPreferencesTest' test` passed: 14 tests, 0 failures, 0 errors.
