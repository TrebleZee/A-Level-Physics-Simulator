# TASK-156 NEA Draft — Simulation Settings Navigation

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 26 November 2026
**Tested:** `SceneManagerTest.simulationSettingsAndExit_routesToSettingsAndMainMenu`
**Purpose:** Check that Settings can be opened from Simulation and that exiting the simulation returns to the Main Menu.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Open Simulation, select Settings, then use File → Exit | A Settings window is owned by the Simulation window; exit returns to Main Menu | Assertions passed in the 14-test `SceneManagerTest,AppPreferencesTest` run | Pass |

**Conclusion:** The tested route opens Settings from Simulation and returns to Main Menu on exit.
