# Development Log: M-0 App Scaffolding

**Status:** DRAFT (7 open ROBERT markers)
**Branch:** m0/app-scaffolding   **PR:** https://github.com/TrebleZee/A-Level-Physics-Simulator/pull/8
**Dates:** 2026-11-25 to 2026-11-28
**Commits:** 9a4ecc4f..e33553a (13 commits)
**Linked to:** Analysis features F-?; sub-systems S-8/S-9 and app scaffolding; success criteria SC 0.1–0.7

## 1. Stage overview

M-0 added and verified the production-track JavaFX navigation scaffold, application preferences, settings UI, and JDK 25 build/coverage compatibility. The milestone changed 40 files across application, controller, FXML, stylesheets, tests, planning, and evidence.

{{ROBERT: In your own words, explain how M-0 relates to the breakdown in your Analysis/Design and why app navigation was required before later physics milestones.}}

## 2. Development narrative

### MainApp and SceneManager

- **Built:** MainApp launches the production view; SceneManager loads Start, Main Menu, Saved Scenarios, and Simulation views and applies the active theme.
- **Code:** `src/main/java/fyzzbox/physicsapp/app/MainApp.java@e33553a`, `src/main/java/fyzzbox/physicsapp/app/SceneManager.java@e33553a`
- **Validation implemented:** `SceneManager.showView` throws `IllegalStateException` when FXML cannot load; tests verify size, navigation, settings ownership and theme switching.
- **Coding techniques evidenced:** MVC separation, null guards, central scene orchestration, and private access with setters for controller wiring.
- {{ROBERT: Explain and justify the SceneManager ownership choice, including why it is suitable for centralising navigation and which alternative design you rejected.}}

### Start and menu controllers

- **Built:** Start routes to the Main Menu or exits; Menu routes to new simulation, saved scenarios, settings, or Start.
- **Code:** `src/main/java/fyzzbox/physicsapp/controller/StartController.java@e33553a`, `src/main/java/fyzzbox/physicsapp/controller/MenuController.java@e33553a`
- **Validation implemented:** Each action is guarded with a non-null `SceneManager`; navigation tests fire real JavaFX controls.
- **Coding techniques evidenced:** FXML event methods, controller delegation, and separation of routing from rendering.
- {{ROBERT: Explain why routing was placed in controllers rather than FXML or model code, and identify the OOP principle this supports.}}

### Simulation and settings controllers

- **Built:** SimulationController wires view actions and time scale; SettingsWindowController implements Apply, Save and Cancel behaviour.
- **Code:** `src/main/java/fyzzbox/physicsapp/controller/SimulationController.java@e33553a`, `src/main/java/fyzzbox/physicsapp/controller/SettingsWindowController.java@e33553a`
- **Validation implemented:** Finite time-scale values are accepted; invalid text is rejected and reset to the current slider value. Settings tests verify Apply, Save and Cancel.
- **Coding techniques evidenced:** Modal-window ownership, preview-versus-persisted preference state, null guards and observer/listener handling.
- {{ROBERT: Explain why settings use separate preview and saved states, and compare this choice with immediate persistence or a no-preview implementation.}}

### AppPreferences

- **Built:** AppPreferences provides Dark/Light theme and Show Tooltips defaults, validation and properties-file persistence.
- **Code:** `src/main/java/fyzzbox/physicsapp/app/AppPreferences.java@e33553a`
- **Validation implemented:** Unsupported theme names throw `IllegalArgumentException`; malformed tooltips values throw `IllegalStateException`; save/load I/O errors produce `IllegalStateException`.
- **Coding techniques evidenced:** Immutable `preferencesFile` field, encapsulation, constructors, constants and properties-file serialization.
- {{ROBERT: Justify the use of a dedicated preferences class and the choice of a properties file for persistent app-level settings.}}

### Build compatibility

- **Built:** Maven JaCoCo and Surefire versions were updated for JDK 25.
- **Code:** `pom.xml@e33553a`
- **Validation implemented:** `mvn test` passed after the JaCoCo upgrade.
- **Coding techniques evidenced:** Maven plugin configuration and toolchain compatibility versioning.
- {{ROBERT: Explain why build-environment compatibility belongs in M-0 and what development risk it reduced.}}

## 3. Testing to inform development

### 3.1 Test summary

| Test ID | Design 2.7 ID | What is tested | Input data | Data type | Expected | Actual | Result | Commit |
|---|---|---|---|---|---|---|---|---|
| APP-01 | unmapped | Missing preference file uses defaults | temporary missing file | `{{ROBERT: classify}}` | Dark theme and tooltips enabled | as expected | Pass | 1fa5b34 / 8675f79 |
| APP-02 | unmapped | Saved preferences reload | Light, false | `{{ROBERT: classify}}` | Light theme and tooltips disabled | as expected | Pass | 1fa5b34 / 8675f79 |
| APP-03 | unmapped | Unsupported theme rejected | Sepia | erroneous | IllegalArgumentException | as expected | Pass | 1fa5b34 |
| SM-01 | unmapped | Start screen loads at 1200x800 | Start view | `{{ROBERT: classify}}` | title, size and Start button | as expected | Pass | 5328be8 / 753ce42 |
| SM-02 | unmapped | Start-to-Simulation navigation | Start New action | `{{ROBERT: classify}}` | Simulation title | as expected | Pass | 5328be8 / 753ce42 |
| SM-03 | unmapped | Start/Main Menu forward and back | Start and Back actions | `{{ROBERT: classify}}` | Main Menu then Start | as expected | Pass | 753ce42 |
| SM-04 | unmapped | Main Menu routes to Saved Scenarios and Settings | Load Saved and Settings actions | `{{ROBERT: classify}}` | saved view and modal settings | as expected | Pass | 753ce42 |
| SM-05 | unmapped | Saved Scenarios back/select navigation | Back and Open actions | `{{ROBERT: classify}}` | Main Menu and Simulation | as expected | Pass | 753ce42 |
| SM-06 | unmapped | Simulation settings and Exit routes | Settings and File/Exit actions | `{{ROBERT: classify}}` | settings modal and Main Menu | as expected | Pass | 753ce42 |
| SM-07 | unmapped | Settings Apply and Cancel | Light; tooltips false; Apply; Cancel | `{{ROBERT: classify}}` | preview then restore | as expected | Pass | 366930b |
| SM-08 | unmapped | Settings Save persists and themes all views | Light; tooltips false; Save | `{{ROBERT: classify}}` | reload and light stylesheet | as expected | Pass | 366930b |
| SM-09 | unmapped | Simulation Exit | File/Exit action | `{{ROBERT: classify}}` | Main Menu | as expected | Pass | 753ce42 |
| SM-10 | unmapped | Ten repeated navigation cycles | 10 loops | boundary | Start title restored | as expected | Pass | 5328be8 / 753ce42 |
| SM-11 | unmapped | Invalid or accepted time scale | numeric and finite/non-finite values | `{{ROBERT: classify}}` | finite accepted; invalid reset | as expected | Pass | 753ce42 |

### 3.2 Failed tests and remedial action

No test failures occurred in this stage (verified from git history).

{{ROBERT: Comment on the test-first/test-after sequence and whether any changes were made before tests were written.}}

### 3.3 Coverage

| Class | Line % | Branch % |
|---|---:|---:|
| AppPreferences | 83.7% | 75.0% |
| SceneManager | 89.5% | 83.3% |
| SettingsWindowController | 94.3% | 75.0% |
| MenuController | 100.0% | 50.0% |
| ScenarioListController | 73.7% | 37.5% |
| SimulationController | 32.0% | 15.0% |

### 3.4 Visual evidence

[SCREENSHOT: M0-1 - Start screen in dark theme]
[SCREENSHOT: M0-2 - Main Menu in dark theme]
[SCREENSHOT: M0-3 - Simulation screen in dark theme]
[SCREENSHOT: M0-4 - Start/Main Menu/Saved Scenarios/Simulation in light theme]
[SCREENSHOT: M0-5 - Settings modal Apply/Save/Cancel state]
[SCREENSHOT: M0-6 - Object Inspector scroll area in dark and light themes]

## 4. Stakeholder feedback

{{ROBERT: Record feedback from Mr Zhong and/or student representatives on M-0, including date, who, what they said, and what changed. If none was sought, state why.}}

## 5. Changes to design or requirements

| Item | Where | Design state said | Code does |
|---|---|---|---|
| AppPreferences class | AppPreferences.java@e33553a | no app-preferences class listed | adds persistent theme and tooltip settings |
| SceneManager theme routing | SceneManager.java@e33553a | D12 defines modal settings and app preferences | SceneManager selects FXML/stylesheets and modal settings |
| Saved scenario loading | ScenarioListController.java@e33553a | D12 describes navigation return/open behaviour | M-0 routes without loading or persistence; M-8 owns storage |

{{ROBERT: Explain why these implementation differences were necessary and their impact on M-1 and later milestones.}}

## 6. Review and next steps

{{ROBERT: Review M-0 as an iterative development stage: what went well, what did not, what you will carry forward, and why M-1 is the next milestone.}}

---
## Self-audit (delete before pasting into the NEA)

- [ ] Each task in this milestone appears in section 2 with commit SHA
- [ ] Every test has an ID and maps to Design 2.7, or is listed as unmapped
- [ ] Failed tests include before/after code and re-run evidence
- [ ] Validation shown and shown to be tested
- [ ] Dates present for the stage
- [ ] Screenshots inserted for every visual test
- [ ] Stakeholder feedback recorded
- [ ] Review and justification markers all resolved
- [ ] Linked back to Analysis/Design breakdown

Open markers: 7
Unmapped tests: APP-01–APP-03, SM-01–SM-11
Gaps the agent could not fill: TASK-151/TASK-153/TASK-155 commit mapping, stakeholder feedback, Robert reasoning, screenshots
