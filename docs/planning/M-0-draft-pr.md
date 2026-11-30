## Summary

M-0 establishes the production JavaFX application scaffold: Start, Main Menu, Saved Scenarios navigation, Simulation view, modal Settings and persistent app preferences. It also restores the M-0 build check under JDK 25 by updating JaCoCo and Surefire compatibility.

## Classes completed

- SceneManager: centralises FXML loading, window sizing, controller wiring and theme application.
- StartController/MenuController/SimulationController/ScenarioListController/SettingsWindowController: route navigation and settings interactions.
- AppPreferences: stores and validates Dark/Light theme and Show Tooltips preferences.

## Tasks included

- TASK-149 - 2033b20
- TASK-150 - 27a09fa
- TASK-152 - 5328be8 / 753ce42
- TASK-154 - 753ce42
- TASK-156 - 753ce42 / 45c9b73
- TASK-157 - 1fa5b34
- TASK-158 - 8d2441a
- TASK-159 - 2b9e8f2
- TASK-160 - 366930b
- TASK-161 - 04589a8
- TASK-162 - e33553a

## Test evidence

`.\mvnw.cmd test` passed with 14 tests, 0 failures and 0 errors. SceneManagerTest passed 11 tests; AppPreferencesTest passed 3 tests.

## Failed tests and fixes

No test failures occurred in the M-0 commit range.

## Design drift

- AppPreferences is a new app-level class not listed in the original design state.
- SceneManager now owns theme routing and modal settings-window creation.
- Saved-scenario loading/storage remains deferred to M-8.

## Design decisions

{{ROBERT: Add the design justifications from your NEA write-up for this milestone.}}

## Checklist for Robert before this leaves draft

- [ ] All `{{ROBERT}}` markers in the milestone dev-log draft are resolved
- [ ] Screenshots inserted
- [ ] Drift items reviewed and decisions recorded
- [ ] Self-audit section deleted

## Next milestone

M-1: Vector2D - depends on this PR merging
