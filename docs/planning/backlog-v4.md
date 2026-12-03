# FyzzBox – Project Backlog

```
=== PROJECT BACKLOG (v4) ===
Generated:  2026-12-01
Reconciled: 2026-12-02 against the official NEA and live Asana M-3 tasks.
Supersedes: backlog-v3.md
Changes in v4:
- Prepared the M-2 milestone handoff with the M-2 development-log draft and current implementation evidence.
- Preserved M-2 task statuses and Asana GIDs from v3; Robert confirmed all M-2 Asana tasks are complete on 1 Dec 2026. A separate live Asana task read was unavailable during this handoff.
- Recorded the M-2 integration and immutable-shape design drift in the design state; marked M-2 model/shape classes implemented.
- Added retrospective local TASK-173 for the PhysicsRule contract/template split; it is not synced to Asana.
- Added local retrospective TASK-174 for the SquareShape average cross-sectional-area fix; it is not synced to Asana.
- Reconciled M-3 scope, success-criteria mapping, decisions, open design gates, and live Asana notes against the official NEA on 2 Dec 2026.
- Recorded the PhysicsRule interface/template tests and clarified that RuleConfig, not PhysicsRule instances, controls whether configured rules run.
Source:     Requirements and design: docs/Final and current NEA docs/CompSci-NEA-RO-current.docx.
            Task IDs and live completion state: Asana. Robert's recorded decisions clarify design points
            that the NEA does not settle.
Status:     Previous M-0/M-1/M-2 evidence is retained from v3/v4. The M-3 parent and linked Asana tasks
            remain incomplete. The worktree contains partial rule implementations and tests, including
            local retrospective TASK-173; this does not change Asana task status. CollisionDetector
            remains a false/null stub and ContactData is empty.
asana_gid:  One gid per synced task; TASK-151–160 were added to Asana on 26 Nov 2026. Asana holds a duplicate of
            every M-0 to M-3 subtask; see "Asana cleanup" below.
            M-2 TASK-163–172 are synced as subtasks of the reopened M-2 milestone in Asana.
Key:        ~~struck~~ = superseded; (NEW) = added in v1 from a 23 Sep decision; (CHANGED) = renamed or re-scoped.

M-0: App Scaffolding                      due 30 Sep · branch m0/app-scaffolding
  TASK-01  [x]  feat  SceneManager.showStartView() [SC 0.1]           asana_gid: 1216804297102016
  TASK-02  [x]  test  SceneManager.showStartView() [SC 0.1]           asana_gid: 1216804411683830
  TASK-03  [x]  feat  StartController + start_view.fxml [SC 0.2]      asana_gid: 1216804454680964
  TASK-04  [x]  test  StartController [SC 0.2]                        asana_gid: 1216804297258815
  TASK-05  [x]  feat  SceneManager.showSimulationView() [SC 0.3]      asana_gid: 1216804454490203
  TASK-06  [x]  test  SceneManager.showSimulationView() [SC 0.3]      asana_gid: 1216804395037131
  TASK-07  [x]  feat  SimulationController.onBackClicked() [SC 0.4]   asana_gid: 1216804454842557
  TASK-08  [x]  test  SimulationController.onBackClicked() [SC 0.4]   asana_gid: 1216804411825919
  TASK-09  [x]  test  SceneManager (stress, 10x nav) [SC 0.5]         asana_gid: 1216804297592428
  TASK-10  [x]  feat  SceneManager (window sizing 1200x800) [SC 0.6]  asana_gid: 1216804395211399
  TASK-11  [x]  test  SceneManager (window sizing) [SC 0.6]           asana_gid: 1216804454774637
  TASK-12  [x]  test  sim_view + start_view FXML (visual) [SC 0.7]    asana_gid: 1216804297258852
  TASK-149 [x]  refactor  Retire PhysicsWorld + Scenario + SolarSystemScenario (NEW – decision D9;
                          the other three World subclasses are already deleted, uncommitted)   asana_gid: 1218803816438304
  TASK-150 [x]  chore  javafx-maven-plugin mainClass -> fyzzbox MainApp (NEW – SC 0.1 needs the
                          fyzzbox app to be the one that launches)                              asana_gid: 1218803804481832
  TASK-151 [x]  feat  Main Menu view/controller routes: Start, new simulation, saved scenarios, settings (Q8)  asana_gid: 1220929847235620
  TASK-152 [x]  test  Start/Main Menu forward and back navigation (Q8)                              asana_gid: 1220929847082876
  TASK-153 [x]  feat  Saved Scenarios view/controller: return to menu and open simulation (Q8)     asana_gid: 1220929687667533
  TASK-154 [x]  test  Saved Scenarios back/select navigation (Q8)                                  asana_gid: 1220929733538423
  TASK-155 [x]  feat  Simulation navigation: open Settings and return to Main Menu (Q8)             asana_gid: 1220929687819362
  TASK-156 [x]  test  Simulation settings access and return-to-menu navigation (Q8)                  asana_gid: 1220929900527272
  TASK-157 [x]  feat  App preferences: persistent Dark/Light theme and Show Tooltips values (Q8)     asana_gid: 1220929687696856
  TASK-158 [x]  test  App preference defaults and persistence (Q8)                                  asana_gid: 1220929687819458
  TASK-159 [x]  feat  Settings UI: apply/save/cancel app preferences (theme and tooltips only) (Q8) asana_gid: 1220929543821112
  TASK-160 [x]  test  Settings apply/save/cancel and theme across app views (Q8)                     asana_gid: 1220929900656581
  TASK-161 [x]  fix   Object Inspector dark/light scroll background (M-0 follow-up)
  TASK-162 [x]  fix   JaCoCo and Surefire compatibility with JDK 25 (M-0 infrastructure)
  Scope: navigation wiring only; saved-scenario loading/storage is not added here. Settings exclude autosave,
         simulation/environment values, and overlay/trail controls. See design-state D12.

M-1: Vector2D                             due 3 Oct · branch m1/vector2d
  TASK-13  [x]  feat  Vector2D() – finite-value validation (2.5)      asana_gid: 1216804297057308
  TASK-14  [x]  feat  Vector2D.add() / subtract() / scale()           asana_gid: 1216804297076899
  TASK-15  [x]  feat  Vector2D.magnitude() / normalise() / dot()      asana_gid: 1216804411585637
  TASK-16  [x]  test  Vector2D (all methods; D-01..D-04)              asana_gid: 1216804395037023

M-2: Body                                 due 4 Oct · branch m2/body
  TASK-17  [x]  feat  Body() – mass > 0 validation                    asana_gid: 1216804394850959
  TASK-18  [x]  feat  Body.applyForce() [SC 3.4]                      asana_gid: 1216804297262643
  TASK-19  [x]  test  Body.applyForce() [SC 3.4]                      asana_gid: 1216804394758950
  TASK-20  [x]  feat  Body.update() [SC 1.2, 3.3] (D13 – position-first constant-acceleration integration)  asana_gid: 1216804297527982
  TASK-21  [x]  test  Body.update() – F=ma integration [SC 1.2, 3.3]  asana_gid: 1216804239942413
  TASK-22  [x]  test  Body.update() – accumulator reset [SC 3.4]      asana_gid: 1216804508026837
  TASK-23  [x]  feat  Body getters + setters                          asana_gid: 1216804297260290
  TASK-112 [x]  feat  Body.acceleration field [SC 7.5]                asana_gid: 1216833478723465
  TASK-113 [x]  test  Body.acceleration field [SC 7.5]                asana_gid: 1216833478957344
  TASK-163 [x]  feat  Shape geometry contract (shape type, area, half-extents)  asana_gid: 1221064232427724
  TASK-164 [x]  feat  CircleShape – positive finite radius and geometry        asana_gid: 1221047679306204
  TASK-165 [x]  test  CircleShape – validation, area, type, and half-extents   asana_gid: 1221047789716164
  TASK-166 [x]  feat  SquareShape – positive finite side length and geometry   asana_gid: 1221047715142142
  TASK-167 [x]  test  SquareShape – validation, area, type, and half-extents   asana_gid: 1221047568977695
  TASK-168 [x]  chore Agree and record M-2 fixed timestep for TASK-21             asana_gid: 1221048068796167
  TASK-169 [x]  test  One-second F=ma integration within 1% [SC 1.2, 3.3]        asana_gid: 1221048069202485
  TASK-170 [x]  docs  Update TASK-21 NEA evidence with quantitative result        asana_gid: 1221048162201979
  TASK-171 [x]  chore Record TASK-23 setRadius/setShape design drift              asana_gid: 1221048162598836
  TASK-172 [x]  chore Finalize M-2 PR scope and validation                        asana_gid: 1221048162598673

M-3: PhysicsRule + CollisionDetector      due 6 Oct · branch m3/rules-and-detection
  TASK-24  [x]  feat  PhysicsRule.apply(SimulationState); optional BasicRule/PairwiseRule templates (D1, D16)   asana_gid: 1216804297367528
  TASK-25  [x]  test  PhysicsRule interface + BasicRule/PairwiseRule template application and detection (PhysicsRuleTest, BasicRuleTest, PairwiseRuleTest) [SC 4.3]  asana_gid: 1216804411783087
  TASK-26  [ ]  feat  RuleConfig enabled flag controls whether a configured PhysicsRule runs [SC 4.1]  asana_gid: 1216804508027377
  TASK-27  [ ]  test  RuleConfig: enabled rules run; disabled rules do not [SC 4.1]  asana_gid: 1216804297705488
  TASK-28  [ ]  feat  Concrete rule parameter setters [SC 4.2]        asana_gid: 1216804411568679
  TASK-29  [ ]  test  PhysicsRule parameter change [SC 4.2]           asana_gid: 1216804394741993
  TASK-30  [ ]  feat  NewtonianGravityRule uses PairwiseRule (BIG_G)  asana_gid: 1216804395219844
  TASK-31  [ ]  test  GravityRule [SC 4.6]                            asana_gid: 1216804297128898
  TASK-147 [ ]  feat  UniformGravityRule uses BasicRule; applies EnvSettings.surfaceGravity [SC 4.2, 4.3]  asana_gid: 1218803690950180
  TASK-148 [ ]  test  UniformGravityRule – F = m*g on every body [SC 4.3]                            asana_gid: 1218803816437245
  TASK-32  [ ]  feat  ElectricFieldRule implements PhysicsRule [SC 4.4]    asana_gid: 1216804297469697
  TASK-33  [ ]  test  ElectricFieldRule detect() override [SC 4.4]    asana_gid: 1216804297677995
  TASK-34  [ ]  test  ElectricFieldRule calculate() [SC 4.6]          asana_gid: 1216804395240949
  TASK-35  [ ]  feat  DragRule implements PhysicsRule (CHANGED – was "ThirdRule"; closed by 2.5)  asana_gid: 1216804395319798
  TASK-36  [ ]  test  DragRule [SC 4.6]                               asana_gid: 1216804411784176
  TASK-37  [ ]  test  Rules integration (>= 3 rules) [SC 4.6]         asana_gid: 1216804454842343
  TASK-38 [ ]  feat  CollisionDetector.detect() broadphase – sort-and-sweep AABB [SC 2.2]             asana_gid: 1216804297258805
  TASK-39 [ ]  test  CollisionDetector broadphase [SC 2.2]           asana_gid: 1216804297129408
  TASK-40 [ ]  feat  CollisionDetector.detect() narrowphase          asana_gid: 1216804297124553
  TASK-41 [ ]  feat  CollisionDetector.getContactData() [SC 3.4]     asana_gid: 1216804297271435
  TASK-42 [ ]  test  Narrowphase + getContactData(); exact touch has zero penetration [SC 3.4]  asana_gid: 1216804395037121
  TASK-43 [ ]  test  Different-shape contact normal [SC 3.4]         asana_gid: 1216804394662835
  TASK-173 [x]  fix   PhysicsRule contract: separate interface from BasicRule and PairwiseRule templates (retrospective local record; not synced to Asana)
  TASK-174 [x]  fix   SquareShape.getArea(): use cube average cross-sectional area; fixes failing TASK-167 (local retrospective record; not synced to Asana)
  M-3 coverage reconciled to the NEA:
    SC 2.2 / T-05: with 20 dispersed bodies, log broadphase candidates and narrowphase calls; calls < 190.
    SC 3.4: circle/polygon (different-shape) contact normal within 0.01 rad.
    TASK-25's completed local interface/template suite verifies state-level application, body/pair detection,
    and force dispatch. RuleConfig enablement and concrete-rule tests remain tracked by TASK-27, TASK-29,
    TASK-31, TASK-33/34, TASK-36/37, and TASK-148.
    SC 4.5's World.step extensibility proof remains TASK-76 in M-6, when World exists; M-3 provides
    the PhysicsRule contract but does not close that criterion by itself. SC 2.3 / CCD remains M-5
    (TASK-54/55), not part of this milestone.
  NEA decisions: broadphase is sort-and-sweep; discrete contacts satisfy distance <= sumRadii +
    CONTACT_EPSILON, so exact touching produces ContactData with penetration 0. The M-3 NEA algorithm
    is described for circles, while SC 3.4 requires different-shape normals; TASK-43 covers that gap.
  Rule design update (2 Dec 2026): PhysicsRule is a state-level apply(SimulationState) contract.
    BasicRule and PairwiseRule are optional abstract templates for single-body and equal-and-opposite pairwise rules;
    custom patterns implement PhysicsRule directly. The interface and templates have focused tests in
    PhysicsRuleTest, BasicRuleTest, and PairwiseRuleTest: custom state-level application; single-body
    detection and force dispatch; unordered pair traversal, detection, and equal-and-opposite force dispatch.
    These tests pass locally; TASK-24 and TASK-25 are marked complete in Asana and this backlog. Keep other TASK
    statuses unchanged until their implementation and tests are verified. The current worktree has null-returning calculate() defaults in both templates;
    make concrete calculations mandatory before relying on them. UniformGravityRule and NewtonianGravityRule
    currently extend BasicRule and PairwiseRule respectively (local retrospective TASK-173).
  Enablement decision: a PhysicsRule has no enabled flag or toggle behavior of its own. RuleConfig holds
    whether a configured rule is enabled; the rules execution owner applies only enabled configurations.
    TASK-26/27 cover implementing and testing this selection. The RuleConfig design still needs its fields
    formalized under TASK-44/45; do not add enablement to PhysicsRule or its template bases.
  Remaining design gates: confirm calculate() visibility on the optional template bases and decide whether
    both gravity rules may be active.

M-4: SimulationState + RewindBuffer       due 7 Oct · branch m4/state-and-buffer
  TASK-44 [ ]  feat  SimulationState()                               asana_gid: 1216804412375261
  TASK-45 [ ]  feat  SimulationState.toJSON() / fromJSON() [SC 9.8]  – see design Q12   asana_gid: 1216804395592139
  TASK-46 [ ]  test  SimulationState serialisation [SC 9.8]          asana_gid: 1216804411654220
  TASK-47 [ ]  feat  RewindBuffer() – MAXCAPACITY 180                asana_gid: 1216804395547409
  TASK-48 [ ]  feat  RewindBuffer.push()/pop()/isFull()/isEmpty() [SC 5.6]   asana_gid: 1216804395591967
  TASK-49 [ ]  test  RewindBuffer (eviction, LIFO pop) [SC 5.6]      asana_gid: 1216804455393226
  TASK-50 [ ]  test  RewindBuffer push every 5 ticks [SC 5.10] (confirmed D2)   asana_gid: 1216804412348148

M-5: CollisionResolver                    due 9 Oct · branch m5/collision-resolver
  TASK-51 [ ]  feat  CollisionResolver.resolve() [SC 2.1, 2.4]       asana_gid: 1216804508424155
  TASK-52 [ ]  test  CollisionResolver (no tunnelling) [SC 2.1]      asana_gid: 1216804412422846
  TASK-53 [ ]  test  CollisionResolver (momentum) [SC 2.4, 3.6]      asana_gid: 1216804412322686
  TASK-54 [ ]  feat  CollisionDetector CCD path [SC 2.3]             asana_gid: 1216804395319808
  TASK-55 [ ]  test  CollisionDetector CCD [SC 2.3]                  asana_gid: 1216804455318824

M-6: World (simulation loop)              due 17 Oct · branch m6/world
  TASK-56 [ ]  feat  World() – initState + state + DISCRETE_TIME_STEP   asana_gid: 1216804395219912
  TASK-57 [ ]  feat  World state enum (RUNNING/PAUSED/STOPPED)       asana_gid: 1216804455240663
  TASK-58 [ ]  feat  World.step() – rules→integrate→detect→resolve→push every 5th tick   asana_gid: 1216804395103344
  TASK-59 [ ]  feat  World.start() with AnimationTimer  ⚠ MVC conflict – see design Q1   asana_gid: 1216804395201753
  TASK-60 [ ]  test  Frame rate >= 30 fps [SC 1.1]                   asana_gid: 1216804412297002
  TASK-61 [ ]  feat  World.pause() [SC 5.1]                          asana_gid: 1216804395048104
  TASK-62 [ ]  test  World.pause() [SC 5.1]                          asana_gid: 1216804297726024
  TASK-63 [ ]  test  World.pause() – resume integrity [SC 5.2]       asana_gid: 1216804454764854
  TASK-64 [ ]  feat  World.setTimeScale() [SC 5.3, 5.4] – see design Q2   asana_gid: 1216804508733205
  TASK-65 [ ]  test  setTimeScale – speed up [SC 5.3]                asana_gid: 1216804412146417
  TASK-66 [ ]  test  setTimeScale – slow down [SC 5.4]               asana_gid: 1216804297367544
  TASK-67 [ ]  feat  World.restore() [SC 5.7]                        asana_gid: 1216804412331295
  TASK-68 [ ]  test  World.restore() [SC 5.7]                       asana_gid: 1216804508619653
  TASK-69 [ ]  feat  World.stepBack() [SC 5.5]                       asana_gid: 1216804297747180
  TASK-70 [ ]  test  stepBack – visual rewind [SC 5.5]               asana_gid: 1216804395353796
  TASK-71 [ ]  test  stepBack – buffer exhaustion [SC 5.6]           asana_gid: 1216804455242260
  TASK-72 [ ]  feat  TimeController.stepForward() [SC 5.8]            asana_gid: 1216804395592235
  TASK-73 [ ]  test  TimeController.stepForward() [SC 5.8]             asana_gid: 1216804508439866
  TASK-74 [ ]  feat  TimeController.stepBackward() [SC 5.9]            asana_gid: 1216804411962532
  TASK-75 [ ]  test  TimeController.stepBackward() [SC 5.9]             asana_gid: 1216804395140517
  TASK-76 [ ]  test  PhysicsRule extensibility (stub rule, World untouched) [SC 4.5]   asana_gid: 1216804508536396
  TASK-77 [ ]  test  World / SimulationCanvasController separation [SC 1.3]   asana_gid: 1216804412197957

M-7: Render Pipeline                      due 20 Oct · branch m7/render-pipeline
  TASK-78 [ ]  feat  RenderSnapshot.build() [SC 1.3]                  asana_gid: 1216804454842588
  TASK-79 [ ]  feat  EntityRenderer.render()                         asana_gid: 1216804508536406
  TASK-80 [ ]  feat  EntityRenderer.drawShape()                      asana_gid: 1216804508921736
  ~~TASK-81  feat  drawVectorOverlay() placeholder – superseded by TASK-115~~   asana_gid: 1216804455506231
  ~~TASK-82  feat  drawTrails() placeholder – superseded by TASK-123~~          asana_gid: 1216804395607985
  TASK-83 [ ]  feat  SimulationCanvasController.initialise()         asana_gid: 1216804297793148
  TASK-84 [ ]  feat  SimulationCanvasController.onModelUpdate()      asana_gid: 1216804395126020
  TASK-85 [ ]  test  Render pipeline end-to-end [SC 1.3]             asana_gid: 1216804297483878
  TASK-114 [ ] feat  BodyRenderData velocity/acceleration fields [SC 7.2, 7.3] asana_gid: 1216833885969685
  TASK-115 [ ] feat  EntityRenderer.drawVectorOverlay() [SC 7.2–7.4] asana_gid: 1216833478957152
  TASK-116 [ ] test  drawVectorOverlay – velocity direction [SC 7.2] asana_gid: 1216833673749195
  TASK-117 [ ] test  drawVectorOverlay – accel direction [SC 7.3] asana_gid: 1216833557849282
  TASK-118 [ ] test  drawVectorOverlay – scaling [SC 7.4] asana_gid: 1216833673649417
  TASK-119 [ ] feat  Vector overlay toggle [SC 7.1] asana_gid: 1216833361903505
  TASK-120 [ ] test  Vector overlay toggle (visual) [SC 7.1] asana_gid: 1216833558699466
  TASK-121 [ ] test  Vector overlay toggle (physics isolation) [SC 7.6] asana_gid: 1216833704272410
  TASK-122 [ ] feat  Trail history per body [SC 8.2] asana_gid: 1216833704328690
  TASK-123 [ ] feat  EntityRenderer.drawTrails() [SC 8.2] asana_gid: 1216833557754762
  TASK-124 [ ] test  Trail history – ordering [SC 8.2] asana_gid: 1216833583904292
  TASK-125 [ ] test  Trail history – max size [SC 8.3] asana_gid: 1216833361929915
  TASK-126 [ ] test  Trail history – eviction [SC 8.4] asana_gid: 1216833674103924
  TASK-127 [ ] feat  Trail toggle [SC 8.1] asana_gid: 1216846887376055
  TASK-128 [ ] test  Trail toggle (visual) [SC 8.1] asana_gid: 1216833704150343
  TASK-129 [ ] test  Trail toggle (physics isolation) [SC 8.5] asana_gid: 1216833362040061

M-8: Environment + Persistence            due 22 Oct · branch m8/environment
  TASK-86 [ ] feat  Environment()                                   asana_gid: 1216804395791355
  TASK-87 [ ] feat  Environment.setInitialState() [SC 6.2] – see design Q4   asana_gid: 1216804412621802
  TASK-88 [ ] test  Environment.setInitialState() [SC 6.2]          asana_gid: 1216804412322549
  TASK-89 [ ] feat  Environment.load() / save() [SC 9.8]             asana_gid: 1216804455579044
  TASK-90 [ ] test  Environment load/save roundtrip [SC 9.8] (overlaps TASK-136, so merge?)   asana_gid: 1216804508227749
  TASK-91 [ ] test  Environment settings change gate [SC 6.4]        asana_gid: 1216804455598262
  TASK-131 [ ] feat  Scenario subfolder structure (pre-built/custom) [SC 9.2, 9.6] asana_gid: 1216839534047845
  TASK-132 [ ] feat  Environment.load() validation + rejection [SC 9.4] asana_gid: 1216839534211637
  TASK-133 [ ] test  Environment.load() validation [SC 9.4]           asana_gid: 1216839156050848
  TASK-134 [ ] feat  Environment.save() to custom subfolder [SC 9.7] asana_gid: 1216839195979713
  TASK-135 [ ] test  Environment.save() no overwrite [SC 9.7]         asana_gid: 1216839534572463
  TASK-136 [ ] test  Scenario save/load roundtrip [SC 9.8]             asana_gid: 1216839196204806

M-9: Controllers + Info Panel             due 30 Oct · branch m9/controllers
  TASK-92 [ ] feat  TimeController.pause() / setScale() [SC 5.1, 5.3, 5.4] asana_gid: 1216804454661277
  TASK-93 [ ] feat  TimeController.rewind() [SC 5.5–5.7]             asana_gid: 1216804455598526
  TASK-94 [ ] test  TimeController.rewind() end-to-end [SC 5.5]      asana_gid: 1216804454917261
  TASK-95 [ ] feat  EntityController.addBody() [SC 3.1]              asana_gid: 1216804508611132
  TASK-96 [ ] test  EntityController.addBody() [SC 3.1]              asana_gid: 1216804508592752
  TASK-97 [ ] feat  EntityController.removeBody() [SC 3.2]           asana_gid: 1216804395211416
  TASK-98 [ ] test  EntityController.removeBody() [SC 3.2]            asana_gid: 1216804508210680
  TASK-99 [ ] feat  EntityController.updateBodyProperties() [SC 6.1] asana_gid: 1216804412171228
  TASK-100 [ ] test  EntityController.updateBodyProperties() [SC 6.1] asana_gid: 1216804455432276
  TASK-101 [ ] test  EntityController – stopped-state edits [SC 6.2] asana_gid: 1216804455576954
  TASK-102 [ ] feat  EntityController input validation [SC 6.5]      asana_gid: 1216804412497554
  TASK-103 [ ] test  EntityController input validation [SC 6.5]       asana_gid: 1216804508733218
  TASK-104 [ ] feat  EnvironmentController.updateForce() [SC 6.3]     asana_gid: 1216804455598462
  TASK-105 [ ] test  EnvironmentController.updateForce() [SC 6.3]     asana_gid: 1216804412331240
  TASK-106 [ ] test  EnvironmentController input validation [SC 6.6]  asana_gid: 1216804395854611
  TASK-107 [ ] test  Valid changes take effect next step [SC 6.7]     asana_gid: 1216804412545646
  TASK-108 [ ] test  MVC input separation – model inspection [SC 6.8] asana_gid: 1216804455598362
  TASK-109 [ ] feat  EnvironmentController.updateSettings() [SC 6.4] – wall elasticity: design Q13   asana_gid: 1216804508896362
  TASK-110 [ ] feat  InfoPanelController.update() / onBodySelected() [SC 1.4] asana_gid: 1216804508556095
  TASK-111 [ ] feat  SettingsWindowController.update() / onSettingChanged() asana_gid: 1216804395567945
  TASK-130 [ ] feat  SettingsWindowController overlay/trail toggles [SC 7.1, 8.1] asana_gid: 1216833556909899
  TASK-137 [ ] feat  ScenarioController.scanScenarios() [SC 9.2]      asana_gid: 1216839281610995
  TASK-138 [ ] test  ScenarioController.scanScenarios() [SC 9.2]      asana_gid: 1216839156046139
  TASK-139 [ ] feat  ScenarioController.uploadScenario() [SC 9.3]    asana_gid: 1216839156050712
  TASK-140 [ ] test  ScenarioController.uploadScenario() [SC 9.3]    asana_gid: 1216839281450082
  TASK-141 [ ] feat  ScenarioController.refresh() [SC 9.5]            asana_gid: 1216839373987216
  TASK-142 [ ] test  ScenarioController.refresh() [SC 9.5]             asana_gid: 1216839374626103
  TASK-143 [ ] feat  ScenarioListController (FXML) [SC 9.6]           asana_gid: 1216839534430226
  TASK-144 [ ] test  ScenarioListController (visual separation) [SC 9.6] asana_gid: 1216839534487971
  TASK-145 [ ] feat  StartController start-new-scenario flow [SC 9.1] asana_gid: 1216839281143462
  TASK-146 [ ] test  StartController start-new-scenario flow [SC 9.1] asana_gid: 1216839434077533

Fix placeholders: add reactively when a test task fails (nea-planner rule), e.g.
  TASK-nn  [ ]  fix  Class.method() – fix for failing TASK-mm
TASK-173 is a user-requested retrospective record of an implemented design fix; no prior failing test is claimed.
TASK-174 records the SquareShape area regression exposed by TASK-167's stale expected value.

Unplanned success criteria (see design Q7):
  SC 10.1–10.7  Tiered interface (guided/advanced mode): no owning class, no tasks.
  SC 0.x        Main Menu, Saved Scenarios and Settings are not separately mapped to criteria; navigation tasks
                TASK-151–160 are planned under M-0 (design D12).

Untagged tasks (no SC applies; foundation/infrastructure):
  TASK-13–17, 23, 24, 30, 35, 40, 44, 47, 56–59, 79, 80, 83, 84, 86, 111, 149, 150, 168, 170–172

Asana cleanup (not yet actioned, needs your OK: deleting is permanent):
  43 duplicate subtasks under M-0 (12), M-1 (4), M-2 (7) and M-3 (20). Keep the gid listed above and delete the twin:
  M-0: 1216804411654202 1216804454877115 1216804455022381 1216804508493755 1216804455191572 1216804411962521
       1216804508345238 1216804454842461 1216804411492793 1216804411731226 1216804507917058 1216804395037185
  M-1: 1216804454878372 1216804395353785 1216804454680926 1216804508439856
  M-2: 1216804508210659 1216804508107062 1216804508288320 1216804395035919 1216804411466492 1216804508211634
       1216804411616113
  M-3: 1216804411739754 1216804455157185 1216804508491604 1216804411758878 1216804455201445 1216804508411538
       1216804508085923 1216804508491507 1216804395035857 1216804508085933 1216804411751825 1216804508086314
       1216804507989742 1216804508222831 1216804454896178 1216804454893636 1216804508491443 1216804508458115
       1216804395115951 1216804395201743
  Done 23 Sep: renamed TASK-24/30/32/35/36, marked TASK-81/82 as superseded, created TASK-147–150,
  and corrected the SC 11.x note on 2.8 and the ThirdRule note on M-3.

=== END BACKLOG ===
```
