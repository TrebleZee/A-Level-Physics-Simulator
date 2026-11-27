# M-0 App Scaffolding Log

This log records the app scaffolding present before the navigation tests were added in this session. It is based on the repository code, README, and planning backlog; it does not claim that every backlog item has been formally signed off.

## Scaffolding in place

- The production-track application has a JavaFX entry point at `fyzzbox.physicsapp.app.MainApp`. Its `start(Stage)` creates a `SceneManager` and opens the Start screen.
- The Maven JavaFX launcher is configured to run `fyzzbox.physicsapp.app.MainApp`.
- `SceneManager` loads the Start, Main Menu, Saved Scenarios, and Simulation FXML views, sets screen titles, creates a 1200 × 800 scene, and wires applicable controllers to itself.
- `SceneManager` also opens Settings in a separate window and provides an application-exit method.
- `StartController` routes Start to the Main Menu and Exit to application close behaviour.
- `MenuController` routes to Start New (Simulation), Saved Scenarios, Settings, or back to Start.
- `ScenarioListController` provides placeholder scenario-list behaviour and routes a selected scenario to Simulation.
- `SimulationController` is connected to the Simulation FXML view. Its Exit action returns to the Main Menu; it also contains placeholder actions for simulation controls not yet implemented.
- FXML layouts and theme stylesheets exist for the app screens. A legacy `treble.demo.physicssim` prototype remains alongside the production-track package.

## M-0 scope and status

The backlog lists Start and Simulation scene loading, Start controller/view, a simulation return action, ten-cycle navigation stress coverage, 1200 × 800 sizing, and visual FXML checks. The initial code supplied much of the navigation scaffold, but the backlog marks its tasks incomplete pending verification. This session added automated navigation tests; it did not perform a visual acceptance review.

The current navigation path is Start → Main Menu → Simulation. Simulation Exit returns to Main Menu. This is broader than the backlog's stated Start ↔ Simulation path, so the navigation contract should be reconciled when M-0 is signed off.

## Evidence added in the test session

`SceneManagerTest` covers Start view loading and size, Simulation view loading, Start New navigation, Simulation Exit navigation, and ten repeated navigation cycles. `FxTestSupport` runs JavaFX assertions on the JavaFX application thread.

Command used to run the tests with JDK 25:

```powershell
.\mvnw.cmd '-Djacoco.skip=true' '-Dtest=SceneManagerTest' test
```

Result: 5 tests passed, 0 failures, 0 errors. JaCoCo 0.8.11 does not support the installed JDK 25 class-file version, so coverage instrumentation was skipped for this run. JavaFX also emitted warnings because some FXML files declare API version 26 while the runtime dependency is JavaFX 21.0.6.

## Follow-up

- Reconcile the backlog's Start ↔ Simulation requirement with the implemented Main Menu path.
- Review remaining M-0 housekeeping and mark tasks complete only after their acceptance checks pass.

## 2026-11-27 readiness verification

- Added explicit dark and light `ScrollPane`/viewport background selectors for the Object Inspector.
- `mvn clean compile` equivalent run with JDK 25: passed using `.\mvnw.cmd clean compile`.
- Targeted navigation tests: 11 passed, 0 failures, 0 errors with `SceneManagerTest`.
- Full test suite with JaCoCo skipped: 14 passed, 0 failures, 0 errors using `.\mvnw.cmd '-Djacoco.skip=true' test`.
- The default full test run executes all tests successfully but the JaCoCo 0.8.11 report phase fails because JDK 25 produces class file major version 69.
- JavaFX application launch completed startup and remained running until stopped for smoke verification.
- Manual visual recheck completed after the styling fix; the user confirmed the Object Inspector backing issue is fixed. The visual blocker is resolved.
