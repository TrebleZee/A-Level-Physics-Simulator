# FyzzBox – nea-planner Design State
Reconciled 23 Sep 2026; follow-up decisions recorded 19 Nov 2026; M-0 implementation drift recorded 28 Nov 2026; M-1 implementation drift recorded 30 Nov 2026; M-2 implementation status and drift recorded 1 Dec 2026; M-3 requirements and coverage reconciled 2 Dec 2026; M-3 rule implementation status updated 3 Dec 2026; M-3 readiness decisions and T-05 evidence updated 8 Dec 2026. Authority: docs/Final and current NEA docs/CompSci-NEA-RO-current.docx for requirements/design; Robert's recorded decisions for clarifications; Asana for live task status; code for implementation evidence.
Updated 9 Dec 2026: moved RuleConfig enablement and parameter work (TASK-26–29) from M-3 to M-8 alongside EnvSettings, per D19. Resolved M-3 ElectricFieldRule behavior, template calculate visibility, and circle/polygon shape coverage. D22 reconfirms that broadPhase sorts the supplied body list in place; the implementation and test reflect this decision.
Paste this into a new conversation to resume Phase 1 or move on to Phase 2.

```
=== DESIGN STATE ===

Decisions confirmed 23 Sep 2026:
  D1  PhysicsRule is an INTERFACE (not an abstract class); its current minimal contract is recorded in D16.
  D2  RewindBuffer is pushed every 5 ticks (Analysis F5, SC 5.10). MAXCAPACITY = 180 gives 30 s of rewind at 6 pushes/s.
  D3  Two gravity rules: UniformGravityRule uses EnvSettings.surfaceGravity (SC 4.2/4.3), and GravityRule is
      pairwise Newtonian gravity using BIG_G. ElectricFieldRule and DragRule are also rules; the "ThirdRule"
      question is closed (DragRule). These names and constants follow the official NEA.
  D4  The success criteria table ends at SC 10.7. There is no SC 11.x.
  D5  (earlier; numeric value confirmed 1 Dec 2026) dt is a fixed engine constant, World.DISCRETE_TIME_STEP = 1/60 s,
      decoupled from playback speed.
  D6  (earlier) World holds initState (the reset target and what gets serialised to JSON) and a live state.
  D7  (earlier) EnvSettings can only be edited while stopped, and only takes effect on Reset.
  D8  (earlier) Dragging a body while paused writes directly to initState.entities.
  D9  (earlier) Retire the PhysicsWorld/NewtonianWorld/CollisionWorld/PlanetaryWorld hierarchy and Scenario/SolarSystemScenario.
      Built-in and user scenarios are both SimulationState JSON.
  D10 (19 Nov) Retire the legacy Particle, RigidBody, and Force types. Body is the model entity and its
       force values use Vector2D, matching the current NEA class table.
  D11 (19 Nov) Defer adding ScenarioController until that feature is designed; keep the existing
       ScenarioListController in the controller package.
  D12 (26 Nov; rule-setting scope clarified 3 Dec) Resolve Q8: M-0 covers Start <-> Main Menu -> New Simulation / Saved Scenarios / Settings;
       Saved Scenarios returns to Main Menu or opens the simulation, and the simulation returns to Main Menu.
       Settings is available from the Main Menu and simulation and is a modal window owned by the invoking view.
       App-level Dark/Light theme and Show Tooltips preferences retain apply/save/cancel behaviour. Scenario rule
       settings are editable only in the Settings window opened by New Simulation; after creation, those rule
       settings are displayed as locked. Autosave, other environment settings, and simulation display toggles are
       out of scope.
  D13 (30 Nov; clarified 1 Dec 2026) M-2 integration calculates acceleration from force/mass, updates position by
       v*dt + 0.5*a*dt^2, then updates velocity by a*dt. This position-first formula is exact for constant
       acceleration over a tick and differs from the velocity-first legacy Particle integration order.
  D14 (2 Dec 2026; revised 4 Dec 2026) CollisionDetector broadphase sorts the supplied body list in place
       by minX, expires an active body only when maxX < the current body's minX, and emits candidates when y
       intervals overlap inclusively. Java's stable adaptive list sort is near-linear for already/nearly sorted
       input and O(n log n) in the general/worst case; active-list scanning can make the sweep O(n^2) worst case.
  D15 (2 Dec 2026; official NEA) Algorithm 4's discrete circle-pair test is distance <= sumRadii +
       CONTACT_EPSILON. Penetration is max(0, sumRadii - distance); exact touch therefore yields zero.
       For zero/near-zero centre separation, the fallback normal is (1, 0).
  D16 (2 Dec 2026) PhysicsRule is the general state-level contract: apply(SimulationState). Optional abstract
       template bases provide common single-body (BasicRule) and equal-and-opposite pairwise (PairwiseRule)
       traversal, detection, calculation, and force application. PairwiseRule is for interactions satisfying that
       symmetry, not every possible pairwise law. A rule with another application pattern may implement PhysicsRule
       directly; the universal interface must not impose body iteration or a pairwise algorithm.
  D17 (2 Dec 2026) PhysicsRule instances and their template bases do not own enabled/toggle state. RuleConfig
       records whether a configured rule is enabled; the rules execution owner runs only enabled configurations.
       Disabling a rule is selection/configuration behavior, not a rule-class responsibility.
  D18 (3 Dec 2026) RuleConfig identifies a supported rule type and its parameters. During scenario initialization,
       EnvironmentController creates instances for enabled configurations and installs them on World; scenario
       rule settings can only be edited while creating a new scenario.
  D19 (8 Dec 2026) Defer RuleConfig enablement and parameter work (TASK-26–29) from M-3 to M-8 so it is
       implemented alongside EnvSettings, which Robert plans to create there. This changes milestone ownership
       only; the RuleConfig and rule-execution design in D17/D18 remains unchanged.
  D20 (8 Dec 2026) ElectricFieldRule uses pairwise Coulomb forces between charged bodies. BasicRule.calculate()
        and PairwiseRule.calculate() remain public template extension hooks. Collision narrowphase supports
        circle/circle, circle/square, square/circle, and square/square contact pairs.
  D21 (8 Dec 2026) CollisionDetector and ContactData use the fixed 1/60-second engine timestep as the maximum
        time-of-impact. Its broadPhase private-copy behavior was superseded by D22.
  D22 (9 Dec 2026) Robert confirmed that broadPhase sorts the supplied body list in place by minX, consistent
        with D14. Preserving caller order and accepting unmodifiable input are not intended requirements.

Classes:
  Vector2D                                                    [S-1] [implemented M-1]
    Responsibility: Immutable 2D vector arithmetic.
    Fields:         x: double, y: double (finite, validated at construction)
    Methods:        Vector2D(x, y) · add(v) · subtract(v) · scale(s) · magnitude() · normalise() · dot(v)
    Depends on:     none

  Body                                                        [S-2] [implemented M-2]
    Responsibility: Holds one physical entity's state; integrates F=ma once per tick.
    Fields:         position, velocity, force (accumulator), acceleration*, mass (>0), shape: Shape
                    (* required by SC 7.5 and Asana TASK-112, but missing from the 2.5 Body table)
    Methods:        Body() [SC 3.4 validation] · applyForce(f) [SC 3.4] · update(dt) [SC 1.2, 3.3; D13]
                    · getPosition() · getShape() · getters/setters
    Depends on:     Vector2D, Shape

  Shape (interface)                                           [S-2] [implemented M-2]
    Responsibility: Geometry for broadphase bounds and narrowphase tests (CircleShape first).
    Fields/Methods: ShapeType · getShapeType() · getArea() · getHalfWidth() · getHalfHeight(); CircleShape(radius) [implemented M-2];
                    SquareShape(sideLength) [implemented M-2]
    Depends on:     none (Body owns world position)

  PhysicsRule (interface)                                     [S-3]
    Responsibility: General contract for applying a force law to a complete simulation state.
    Methods:        apply(state: SimulationState): void
    Depends on:     SimulationState
    Implementations:
      NewtonianGravityRule   – uses PairwiseRule; BIG_G = 6.67430E-11
      UniformGravityRule     – per-body F = m·g using surface gravity [SC 4.2, 4.3]
      ElectricFieldRule      – pairwise Coulomb interaction for charged bodies; see implementation/design drift below
      DragRule               – SHAPE_TO_CD: Map<Shape.ShapeType, double>; configured with RuleConfig.airDensity

  BasicRule (abstract template)                              [D16]
    Responsibility: Reusable single-body iteration, eligibility detection, calculation, and force application.
    Methods:        detect(body): boolean · calculate(body): Vector2D · apply(state): void
    Depends on:     PhysicsRule, SimulationState, Body, Vector2D

  PairwiseRule (abstract template)                           [D16]
    Responsibility: Reusable pair iteration, pair detection, force calculation, and equal-and-opposite application.
    Methods:        detect(a, b): boolean · calculate(a, b): Vector2D · apply(state): void
    Depends on:     PhysicsRule, SimulationState, Body, Vector2D

  CollisionDetector                                           [S-4]
    Responsibility: Three-phase detection (broadphase, narrowphase, CCD); stateless.
    Fields:         No instance fields. CONTACT_EPSILON = 1E-9 (> 0 and much smaller than the smallest
                    body radius); CCD_THRESHOLD = 1.0 (> 0).
    Methods:        broadphase(...) (Algorithm 3) · narrowphase(pairs, bodies, previousPositions, dt,
                    simWidth) / CCD method(s) (Algorithm 4); CCD triggers when displacement magnitude >
                    CCD_THRESHOLD * 2r.
    Depends on:     Body, Shape, ContactData

  ContactData                                                 [S-4/S-5]
    Responsibility: DTO carrying the contact normal and penetration depth from detector to resolver.
    Fields:         bodyA (required), bodyB (null only for wall contacts), unit normal (A-to-B; inward for
                    walls, magnitude 1 within CONTACT_EPSILON), penetration (>= 0), timeOfImpact (0 for
                    discrete contacts; in [0, dt] for CCD), as specified in the official NEA.
    Depends on:     Vector2D

  Collision algorithm details (official NEA; no additional geometry is inferred):
    Algorithm 3:   Sort the supplied list in place by minX; retain active bodies unless maxX < current minX;
                    compare y intervals inclusively and emit candidate pairs. Java's adaptive list sort is
                    near-linear on nearly sorted input and O(n log n) in the general/worst case; the sweep is
                    O(n^2) worst case.
    Algorithm 4:   Test discrete circle pairs using distance <= sumRadii + CONTACT_EPSILON; use (1, 0) for
                    zero/near-zero centre separation and max(0, sumRadii - distance) for penetration.
                    For CCD, use previous positions and both displacements to find the earliest swept-circle
                    root u in [0,1], report u*dt, do not duplicate a discrete contact, and check left/right
                    wall contacts using simWidth. Return contacts without mutating bodies.
    Known gap:     Algorithm 4 specifies circle-pair narrowphase, while SC 3.4 requires a circle/polygon
                    contact normal within 0.01 rad. The NEA does not specify the different-shape calculation.

  CollisionResolver                                           [S-5]
    Responsibility: Impulse-based velocity correction.
    Methods:        resolve(a, b, c: ContactData) [SC 2.1, 2.4]
    Depends on:     Body, ContactData

  SimulationState                                             [S-6/S-7]
    Responsibility: Data container for one moment of the simulation.
    Fields:         entities: List<Body>, settings: EnvSettings, ruleConfigs: List<RuleConfig>,
                    timeElapsed: double (>= 0, a multiple of DISCRETE_TIME_STEP)
    Methods:        toJSON() · fromJSON(json) · getEntities()   [SC 9.8]
    Depends on:     Body, EnvSettings, RuleConfig

  EnvSettings                                                 [S-6]
    Responsibility: Environment constants for a scenario.
    Fields:         surfaceGravity, rho (>= 0), simWidth (> 0)
    Depends on:     none

  RuleConfig                                                  [S-6/S-7]
    Responsibility: Scenario rule selection, enabled state, and rule-specific parameters.
    Fields:         type (UNIFORM_GRAVITY, NEWTONIAN_GRAVITY, DRAG), enabled, parameters
    Methods:        createRule() · get/setParameter(name, value) · setEnabled(value)
    Depends on:     PhysicsRule implementations

  World                                                       [S-6]
    Responsibility: Orchestrates one tick: rules -> integrate -> detect -> resolve -> buffer push (every 5th tick).
    Fields:         state (live), initState, buffer: RewindBuffer, rules: List<PhysicsRule>, detector, resolver,
                    DISCRETE_TIME_STEP (> 0)
    Methods:        step() · start() · pause() · setTimeScale(s) · restore(s)† · stepBack()† · state enum†
                    († M-6 additions, not yet on the UML: Asana task due 24 Sep)
    Depends on:     SimulationState, RewindBuffer, PhysicsRule, CollisionDetector, CollisionResolver
                    (5 dependencies, above the >3 pushback threshold; acceptable for an orchestrator, but justify it in the write-up)

  RewindBuffer                                                [S-7]
    Responsibility: Fixed-capacity deque of past states.
    Fields:         buffer: Deque<SimulationState>, MAXCAPACITY = 180
    Methods:        push(s) · pop() · isFull() · isEmpty() (isEmpty is in Asana TASK-48 but not on the UML)
    Depends on:     SimulationState

  Environment                                                 [S-7]
    Responsibility: Loads and saves scenario JSON; bridges controllers to World.
    Fields:         world: World, state: SimulationState
    Methods:        load(path) · save(path) · getState() · setInitialState() (Asana TASK-87)
    Depends on:     World, SimulationState

  RenderSnapshot / BodyRenderData                             [S-8]
    Responsibility: Immutable DTO built from SimulationState, holding only what is needed to render.
    Fields:         bodies: List<BodyRenderData>; BodyRenderData gains velocity/acceleration (TASK-114)
    Methods:        build(s: SimulationState) [SC 1.3]
    Depends on:     SimulationState

  EntityRenderer                                              [S-8]
    Responsibility: Draws shapes, vector overlays and trails onto a Canvas.
    Fields:         canvas: Canvas, per-body trail history (Feature 8)
    Methods:        render(snap) · drawShape(d) · drawVectorOverlay(d) [SC 7.x] · drawTrails(d) [SC 8.x]
    Depends on:     RenderSnapshot, BodyRenderData

  SimulationController / InfoPanelController            [S-8]
    Methods:        initialise() · onModelUpdate(snap) / update(snap) · onBodySelected(b) [SC 1.4]
    Depends on:     EntityRenderer, RenderSnapshot

  TimeController                                              [S-9]
    Responsibility: Pause, resume, scale, step and rewind; owns the AnimationTimer (per CLAUDE.md).
    Fields:         world, buffer, restartPoint†
    Methods:        pause() · step()/stepForward() [SC 5.8] · stepBackward() [SC 5.9] · setScale(s) · rewind() [SC 5.5–5.7]
    Depends on:     World, RewindBuffer

  EntityController                                            [S-9]
    Methods:        addBody(b) [SC 3.1] · removeBody(id) [SC 3.2] · updateBodyProperties(id, props) [SC 6.1, 6.5]
    Depends on:     Environment

  EnvironmentController                                       [S-9]
    Methods:        initializeSimulationState(state) · updateForce(key, val) [SC 6.3, 6.6] · updateSettings(key, val) [SC 6.4]
    Depends on:     Environment

  SettingsWindowController                                    [S-9]
    Methods:        update() · onSettingChanged(key, val)
    Depends on:     Environment (UML) / EnvironmentController

  ScenarioController / ScenarioListController                 [not in UML, 2.5 or S-table]
    Methods:        scanScenarios() · uploadScenario() · refresh()   (Asana TASK-137–146)
    Depends on:     Environment

Open questions (not decided; flagged for Robert):
  Q1  M-6 TASK-59 "World.start() with AnimationTimer" puts a JavaFX type into the model, which breaks MVC and
      contradicts CLAUDE.md (TimeController owns the timer). World.start/pause/setTimeScale also duplicate
      TimeController.pause/setScale. Which class owns each responsibility?
  Q2  With dt fixed (D5), what does setTimeScale change: the number of step() calls per frame, or the timer
      interval? Analysis F5 still says the multiplier "affects dt".
  Q3  RESOLVED by D17 (2 Dec 2026): RuleConfig owns enabled state; the rules execution owner skips disabled
      configurations. PhysicsRule and its optional template bases have no toggle state.
  Q4  initState is on World (2.5), but Environment also has state and setInitialState(). Where does the
      single source of the reset target live?
  Q5  Can the uniform and Newtonian gravity rules both be active at once?
  Q7  Feature 10 (tiered interface, SC 10.1–10.7): no class owns the mode state, and there are no backlog tasks.
  Q11 pom/module-info still pull in FXGL, ControlsFX and Ikonli, and the module is named com.rober.physicssim.
      Keep them or drop them? (Needs your say-so under CLAUDE.md.)
  Q12 SimulationState.fromJSON(json): void as an instance method, or a static factory returning a new state?
  Q13 Wall elasticity (Feature 6): a boundary property or a CollisionResolver parameter? (Open in M-8.)
  Q14 RESOLVED by D20 (8 Dec 2026): BasicRule.calculate() and PairwiseRule.calculate() are public template extension hooks.
  Q15 RESOLVED by D20 (8 Dec 2026): M-3 narrowphase supports all four circle/square shape-pair combinations.

=== END DESIGN STATE ===
```

Implementation drift after M-0:
- AppPreferences | src/main/java/fyzzbox/physicsapp/app/AppPreferences.java@e33553a | the design state does not list an app-preferences class | persistent Dark/Light theme and Show Tooltips values are implemented as a separate app package class.
- SceneManager theme routing | src/main/java/fyzzbox/physicsapp/app/SceneManager.java@e33553a | D12 specifies persistent app preferences and modal Settings | SceneManager now selects dark/light FXML and stylesheets and owns modal settings-window opening.
- SimulationController rename | src/main/java/fyzzbox/physicsapp/controller/SimulationController.java@e33553a | design state names SimulationController / InfoPanelController [S-8] | M-0 implemented the existing scaffold under SimulationController and left physics actions placeholder-only.
- Scenario loading remains deferred | src/main/java/fyzzbox/physicsapp/controller/ScenarioListController.java@e33553a | D12 says Saved Scenarios returns to Main Menu or opens the simulation | M-0 provides navigation and selection routing only; JSON loading/storage remains M-8 scope.

Implementation drift after M-1:
- normalise spelling | src/main/java/fyzzbox/physicsapp/model/core/Vector2D.java@ee00d67 | design state lists normalise() | code method is normalize()
- Extra vector ops | src/main/java/fyzzbox/physicsapp/model/core/Vector2D.java@ee00d67 | methods list ends at dot(v) | code also has negate(), cross(), and static zero()
- Proposed class-entry edit (needs Robert decision before applying): add zero()/negate()/cross() and/or rename normalise→normalize in the Vector2D Methods line.

Implementation/design shift after M-1:
- Position-first integration | src/main/java/fyzzbox/physicsapp/model/core/rigidbodies/Body.java | the legacy Particle prototype and initial D13 wording used explicit Euler | clarified 1 Dec 2026: position uses v*dt + 0.5*a*dt^2 before velocity is updated, making the tick exact for constant acceleration.

Implementation/design drift after M-2:
- Body shape setter | `Body.setShape()` / Asana TASK-23 | TASK-23 originally listed `setRadius`; the implemented API stores a `Shape` reference and exposes `setShape()` | `CircleShape` and `SquareShape` are immutable, so changing dimensions means replacing the shape object rather than mutating its radius. This is an intentional API/design drift, not a missing `setRadius()` method.

PhysicsRule design follow-up (2 Dec 2026):
- D16 replaces the old assumption that the interface owns detect, calculate, and a default per-body apply loop. The interface now owns only state-level application; BasicRule and PairwiseRule are reusable implementation templates, not requirements for every rule.
- The current worktree names the pairwise implementation NewtonianGravityRule (the earlier design and NEA task call it GravityRule); it uses PairwiseRule. UniformGravityRule uses BasicRule. BasicRule.calculate() and PairwiseRule.calculate() are public extension hooks and throw UnsupportedOperationException by default so subclasses cannot silently return null.
- Focused template tests cover the interface's custom state-level apply contract (`PhysicsRuleTest`), single-body detection and force dispatch (`BasicRuleTest`), and unordered pair traversal, detection, and equal-and-opposite force dispatch (`PairwiseRuleTest`). These template tests do not cover concrete rule calculations or RuleConfig enablement; concrete-rule coverage is recorded below.
- By D17, TASK-26/27 concern RuleConfig/execution-owner selection only: enabled configurations run, disabled configurations are skipped. Do not add toggle state to PhysicsRule or BasicRule/PairwiseRule.
- The test results cited above are limited to the M-3 template tests; see the dated implementation-status note below for the later full-suite result. Maven has reported a JaCoCo execution-data/class mismatch warning, so the coverage report is not reliable for affected runs.
- ElectricFieldRule (3/8 Dec 2026): confirmed by Robert as a pairwise Coulomb interaction between charged bodies. The class extends PairwiseRule and calculates force from charges and separation. Its four tests cover charged-pair detection, like-charge repulsion, unlike-charge attraction, and equal-and-opposite application.

M-3 implementation status (updated 9 Dec 2026):
- `PhysicsRule.apply(SimulationState)`, the `BasicRule` and `PairwiseRule` templates, and their focused contract/template tests are implemented. Newtonian gravity, uniform gravity, drag, and electric pairwise rules and their tests are committed (TASK-30/31/35/36/147/148 in commit d08c21c; TASK-32/33/34 in commit 472f9a1). `RulesIntegrationTest` applies uniform gravity, electric force, and drag to the same state and verifies their combined accelerations (TASK-37), without combining uniform and Newtonian gravity. M-3 readiness fixes are backed by a focused 21-test run and a full 86-test run on 8 Dec 2026. RuleConfig enablement/parameter tasks remain open under M-8.
- Fresh readiness closure on 8 Dec 2026: broadPhase was changed to preserve caller order and accept unmodifiable lists; ContactData and generated contacts use a maximum time of impact of 1/60 s; the missing square/circle normal test covers the SC 3.4 0.01-radian requirement. The focused readiness command passed 36 tests and the full Maven suite passed 88 tests at that time.
- Student-directed follow-up on 9 Dec 2026 (D22): broadPhase now sorts the supplied mutable body list in place, superseding the caller-preservation behavior. `CollisionDetectorTest.broadPhase_sortsCallerListInPlace` failed against the previous copy-sorting code and passed after the change. In the isolated M-3 checkout at `fd2172f` with current source/test changes, `package` and `test` each passed 80 tests; the focused M-3 command passed 36 tests, all with 0 failures, errors, or skips.
- M-3 covers SC 2.2, SC 3.4, and rule behavior in SC 4.1–4.4/4.6. SC 4.5's no-World-change extensibility proof remains TASK-76 in M-6; SC 2.3 CCD remains M-5. The official NEA T-05 test for SC 2.2 uses 20 dispersed bodies, logs broadphase candidates and narrowphase calls, and requires fewer than 190 narrowphase calls; SC 3.4 requires a circle/polygon contact normal within 0.01 rad.
- The NEA's discrete contact condition includes exact touching (`distance <= sumRadii + CONTACT_EPSILON`), producing zero penetration. Its M-3 broadphase is the chosen sort-and-sweep AABB algorithm. The detailed narrowphase pseudocode is circle-based even though SC 3.4 requires different-shape normals; TASK-43 records that coverage.
