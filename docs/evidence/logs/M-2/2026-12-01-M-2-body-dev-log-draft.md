# Development Log: M-2 Body

**Status:** DRAFT (23 open ROBERT markers)
**Branch:** M-2-Body   **PR:** pending draft creation
**Dates:** 2026-11-30 to 2026-12-01
**Commits:** 80fb468..269f30d (5 commits)
**Linked to:** Analysis Feature 3 (Bodies); sub-system S-2; success criteria SC 1.2, 3.3, 3.4, 7.5

## 1. Stage overview

M-2 added the `Body` state/integration model and a `Shape` contract with concrete `CircleShape` and `SquareShape` implementations. The milestone contains 19 tasks: 8 feat, 7 test, 3 chore, and 1 docs; the dates span 30 November to 1 December 2026. The current backlog marks M-2 tasks complete; Robert confirmed that all corresponding Asana tasks are complete, but task/subtask records could not be independently retrieved in this session.

{{ROBERT: Explain how M-2 relates to the Analysis/Design breakdown, why Body and shape geometry were developed at this point, and how the task sequence supported later physics and collision work.}}

## 2. Development narrative

### Body

- **Built:** Constructor validation and body state/accessors — TASK-17, TASK-23, TASK-112 — `8819403`.
- **Built:** Force accumulation — TASK-18 — `8819403`; tests for force accumulation, F=ma integration, and accumulator clearing — TASK-19, TASK-21, TASK-22, TASK-113 — `df1bfa0`.
- **Built:** Position-first integration — TASK-20 — `8819403`; exact constant-acceleration position term and one-second fixed-timestep test — TASK-168, TASK-169 — `ecb8043`.
- **Built:** TASK-170 quantitative evidence update — `ecb8043`; TASK-171 `setRadius`/`setShape` drift record is in `design-state.md` in `ecb8043` (that commit's footer closes TASK-168, TASK-169, and TASK-170, not TASK-171); TASK-172 PR scope/validation record — `269f30d`.
- **Code:** `src/main/java/fyzzbox/physicsapp/model/core/rigidbodies/Body.java@ecb8043`

```java
public Body(int id, Shape shape, Vector2D startPos, Vector2D startVel, double mass, double charge) {
    if (shape == null || startPos == null || startVel == null || !Double.isFinite(mass) || mass <= 0 || id <= 0) {
        throw new IllegalArgumentException("Invalid input parameters");
    }
    this.ID = id;
    this.shape = shape;
    this.position = startPos;
    this.velocity = startVel;
    this.mass = mass;
    this.charge = charge;
    this.force = new Vector2D(0,0);
    this.acceleration = new Vector2D(0,0);
}

public void applyForce(Vector2D f) {
    if (f == null) {
        throw new IllegalArgumentException("Invalid input parameters");
    }
    force = force.add(f);
}

public void update(double dt) {
    acceleration = force.scale(1.0 / mass);
    position = position.add(velocity.scale(dt).add(acceleration.scale(0.5 * dt * dt)));
    velocity = velocity.add(acceleration.scale(dt));
    force = Vector2D.zero();
}
```

- **Validation implemented:** finite positive mass in construction (`Body.java:17`) and `setMass` (`Body.java:76–80`), tested by `constructor_rejectsNonPositiveOrNonFiniteMass` and `setMass_rejectsNonPositiveOrNonFiniteMass`; positive ID and non-null constructor state (`Body.java:17`), tested by `constructor_rejectsInvalidIdOrNullState`; null force rejection (`Body.java:31–33`), tested by `applyForce_rejectsNull`; reset after integration (`Body.java:37–42`), tested by `update_clearsAccumulatedForceAfterTheTick`; non-null state setters (`Body.java:83–115`), tested by `setters_rejectNullState`.
- **Coding techniques evidenced:** guard clauses and `IllegalArgumentException` validation; `Vector2D.add` returns a new accumulated vector; the update sequence is decomposed into acceleration, position, velocity, and accumulator reset operations.
- {{ROBERT: Explain and justify the Body responsibilities and integration approach. Name the design principle used, identify an alternative integration order considered, and explain the consequences for the later world-step sequence.}}

### Shape

- **Built:** `Shape` interface and shape-type/area/half-extent contract — TASK-163 — `7ff8ccf`.
- **Code:** `src/main/java/fyzzbox/physicsapp/model/core/rigidbodies/Shape.java@7ff8ccf`

```java
public interface Shape {
    enum ShapeType {
        CIRCLE,
        SQUARE,
        RECTANGLE
    }

    ShapeType getShapeType();
    double getArea();
    double getHalfHeight();
    double getHalfWidth();
}
```

- **Validation implemented:** the interface declares the shared geometry API; concrete dimension validation is exercised in the two implementation test classes below.
- **Coding techniques evidenced:** interface contract and enum-backed shape type.
- {{ROBERT: Explain and justify using a shared shape contract; name the principle and an alternative considered for supporting circle and square geometry.}}

### CircleShape

- **Built:** immutable circle radius and geometry — TASK-164 — `7ff8ccf`; constructor, area, type, and half-extent tests — TASK-165 — `7ff8ccf`.
- **Code:** `src/main/java/fyzzbox/physicsapp/model/core/rigidbodies/CircleShape.java@7ff8ccf`

```java
public CircleShape(double radius) {
    if (!Double.isFinite(radius) || radius <= 0) {
        throw new IllegalArgumentException("Radius must be a positive finite number");
    }
    this.radius = radius;
}

@Override
public double getArea() {
    return Math.PI * radius * radius;
}
```

- **Validation implemented:** rejects non-positive and non-finite radius (`CircleShape.java:6–9`), tested by `constructor_rejectsNonPositiveOrNonFiniteRadius`.
- **Coding techniques evidenced:** `final` class and dimension field; constructor guard clause; geometry derived from the stored radius.
- {{ROBERT: Explain and justify storing circle geometry in an immutable shape object rather than keeping radius directly on Body; name an alternative considered.}}

### SquareShape

- **Built:** immutable square side length and geometry — TASK-166 — `7ff8ccf`; constructor, area, type, and half-extent tests — TASK-167 — `7ff8ccf`.
- **Code:** `src/main/java/fyzzbox/physicsapp/model/core/rigidbodies/SquareShape.java@7ff8ccf`

```java
public SquareShape(double sideLength) {
    if (sideLength <= 0 || !Double.isFinite(sideLength)) {
        throw new IllegalArgumentException("Side length must be positive and finite");
    }
    this.sideLength = sideLength;
}

@Override
public double getArea() {
    return sideLength * sideLength;
}
```

- **Validation implemented:** rejects non-positive and non-finite side length (`SquareShape.java:6–9`), tested by `constructor_rejectsNonPositiveOrNonFiniteSideLength`.
- **Coding techniques evidenced:** `final` class and dimension field; constructor guard clause; geometry derived from stored side length.
- {{ROBERT: Explain and justify the SquareShape representation and its relationship to the common Shape contract; identify an alternative you considered.}}

## 3. Testing to inform development

### 3.1 Test summary

| Test ID | Design 2.7 ID | What is tested | Input data | Data type | Expected | Actual | Result | Commit |
|---|---|---|---|---|---|---|---|---|
| B-01 | unmapped | Constructor accepts positive mass and initializes state | mass `2.0`; zero position/velocity; test shape | {{ROBERT: classify this test as normal, boundary, or erroneous using the Design 2.7 scheme}} | Stored mass `2.0`; zero acceleration; supplied shape/state retained | as expected | Pass | 8819403 |
| B-02 | unmapped | Constructor rejects invalid mass | `0`, `-1`, `NaN`, `+Infinity`, `-Infinity` | erroneous | `IllegalArgumentException` | as expected | Pass | 8819403 |
| B-03 | unmapped | Constructor rejects invalid ID or null shape/position/velocity | ID `0`/`-1`; each constructor state reference null in turn | erroneous | `IllegalArgumentException` | as expected | Pass | 8819403 |
| B-04 | unmapped | `setMass` rejects invalid mass | `0`, `-1`, `NaN`, `+Infinity`, `-Infinity` | erroneous | `IllegalArgumentException`; existing mass remains `2.0` | as expected | Pass | 8819403 |
| B-05 | unmapped | Two applied forces accumulate and integrate | mass `2`; forces `(6,-4)` and `(2,8)`; `dt=0.5` | {{ROBERT: classify this test as normal, boundary, or erroneous using the Design 2.7 scheme}} | acceleration `(4,2)`, position `(0.5,0.25)`, velocity `(2,1)` | as expected | Pass | ecb8043 |
| B-06 | unmapped | Opposing forces cancel | mass `2`; forces `(6,-4)` and `(-6,4)`; `dt=1` | {{ROBERT: classify this test as normal, boundary, or erroneous using the Design 2.7 scheme}} | zero acceleration | as expected | Pass | df1bfa0 |
| B-07 | unmapped | `applyForce` rejects null | null force | erroneous | `IllegalArgumentException` | as expected | Pass | df1bfa0 |
| B-08 | unmapped | `setForce` replaces the accumulator | set `(100,100)`, replace with `(4,-2)`; mass `2`; `dt=0` | {{ROBERT: classify this test as normal, boundary, or erroneous using the Design 2.7 scheme}} | acceleration `(2,-1)` | as expected | Pass | df1bfa0 |
| B-09 | unmapped | Position uses constant-acceleration formula before velocity update | position `(1,2)`, velocity `(3,-4)`, mass `2`, force `(4,2)`, `dt=0.5` | {{ROBERT: classify this test as normal, boundary, or erroneous using the Design 2.7 scheme}} | acceleration `(2,1)`, position `(2.75,0.125)`, velocity `(4,-3.5)` | as expected | Pass | ecb8043 |
| B-10 | unmapped | One-second integration at the base timestep | mass `1`; force `(9.81,0)` reapplied for 60 ticks; `dt=1/60 s` | {{ROBERT: classify this test as normal, boundary, or erroneous using the Design 2.7 scheme}} | `x=4.905 m`, error ≤1%; velocity and acceleration `9.81` | as expected (`4.9050000000000011 m`; test tolerance `1e-10 m`) | Pass | ecb8043 |
| B-11 | unmapped | Force accumulator clears after each tick | mass `2`; force `(4,0)` once; two updates with `dt=0.5` | {{ROBERT: classify this test as normal, boundary, or erroneous using the Design 2.7 scheme}} | first acceleration `2`, then `0`; velocity stays `1`; position advances to `0.75` | as expected | Pass | ecb8043 |
| B-12 | unmapped | Getters/setters expose body state | position `(3,4)`, velocity `(5,6)`, mass `3`, charge `-2`, acceleration `(9,10)`, replacement shape | {{ROBERT: classify this test as normal, boundary, or erroneous using the Design 2.7 scheme}} | Getters return the assigned values/references | as expected | Pass | df1bfa0 |
| B-13 | unmapped | State setters reject null | null position, velocity, shape, force, acceleration | erroneous | `IllegalArgumentException` | as expected | Pass | df1bfa0 |
| C-01 | unmapped | Circle accepts positive finite radius and reports geometry | radius `2` | {{ROBERT: classify this test as normal, boundary, or erroneous using the Design 2.7 scheme}} | area `4π`; type `CIRCLE`; half-width/height `2` | as expected | Pass | 7ff8ccf |
| C-02 | unmapped | Circle rejects invalid radius | `0`, `-1`, `NaN`, `+Infinity`, `-Infinity` | erroneous | `IllegalArgumentException` | as expected | Pass | 7ff8ccf |
| S-01 | unmapped | Square accepts positive finite side length and reports geometry | side length `4` | {{ROBERT: classify this test as normal, boundary, or erroneous using the Design 2.7 scheme}} | area `16`; type `SQUARE`; half-width/height `2` | as expected | Pass | 7ff8ccf |
| S-02 | unmapped | Square rejects invalid side length | `0`, `-1`, `NaN`, `+Infinity`, `-Infinity` | erroneous | `IllegalArgumentException` | as expected | Pass | 7ff8ccf |

Unmapped Design 2.7 IDs: B-01–B-13, C-01–C-02, and S-01–S-02. None of the M-2 tests has an `@DisplayName` containing a `D-nn:` identifier.

### 3.2 Failed tests and remedial action

- **Test:** Initial `BodyTest` development run (four failures; individual test names were not retained)   **Failed at:** pre-`8819403` working tree   **Fixed at:** `8819403`
- **Original failing output:** {{ROBERT: Paste the original four-failure test output if you retained it; it is not present in the committed Surefire reports or Git history.}}
- **Code before:** {{ROBERT: Provide the pre-implementation Body/test snapshot if you want exact before-code evidence; that working-tree version is not in the candidate commit range.}}
- **Code after:** `Body.java@8819403` contains the constructor validation, force accumulation, and per-tick state update shown in section 2.
- **Re-run result:** The current clean Maven run passed all 44 tests, including all 13 `BodyTest` cases.
- {{ROBERT: Explain what the four initial failures showed, why the implementation addressed their causes, and what else you considered.}}

- **Test:** `update_usesConstantAccelerationForPositionBeforeUpdatingVelocity` and the position assertions in `applyForce_accumulatesForcesAndUpdateIntegratesAcceleration`   **Failed at:** local development after the D13 formula changed and before the matching expectations were updated   **Fixed at:** `ecb8043`
- **Original failing output:** {{ROBERT: Paste the original assertion failures if available; the failed-run output was not retained.}}
- **Code before:** `position = position.add(velocity.scale(dt));` (`Body.java@8819403`); test expectations included position `(0,0)` from rest and `(2.5,0)` for the nonzero starting state.
- **Code after:** `position = position.add(velocity.scale(dt).add(acceleration.scale(0.5 * dt * dt)));` (`Body.java@ecb8043`); the updated expected positions are `(0.5,0.25)` and `(2.75,0.125)`.
- **Re-run result:** `BodyTest` passed all 13 cases and the clean full suite passed 44 tests.
- {{ROBERT: Explain why the prior assertions no longer matched the selected constant-acceleration formula, why the updated formula/expectations address the mismatch, and what alternative you considered.}}

No `fix(...)` commit appears in the five-commit range; no separate fix task has been inferred from these development-time test runs.

### 3.3 Coverage

| Class | Line % | Branch % |
|---|---:|---:|
| `Body` | 100.0% | 100.0% |
| `CircleShape` | 100.0% | 100.0% |
| `SquareShape` | 100.0% | 100.0% |
| `Shape.ShapeType` | 100.0% | N/A (no branches) |
| `Shape` | N/A (interface; no executable lines) | N/A |

Source: JaCoCo `target/site/jacoco/jacoco.csv` after `.\mvnw.cmd clean test` on 2026-12-01. The full suite passed 44 tests across six test classes; M-2 contributed 17 tests: 13 Body, 2 CircleShape, and 2 SquareShape.

### 3.4 Visual evidence

None required for M-2; the milestone contains no UI/FXML tasks.

## 4. Stakeholder feedback

{{ROBERT: Record feedback from Mr Zhong and/or student representatives on M-2 (date, who, what they said, and what changed), or state that no feedback was sought and why.}}

## 5. Changes to design or requirements

| Item | Where | Design state / NEA says | Code does |
|---|---|---|---|
| D13 integration refinement | `Body.java@ecb8043` | The earlier M-2 D13 wording/implementation used position-first explicit Euler; the current design state and NEA Algorithm 1 specify `v*dt + 0.5*a*dt^2` before velocity update | Adds the constant-acceleration term to position before updating velocity; this is exact for constant acceleration over a tick |
| Body radius API / immutable shape | `Body.setShape()` / TASK-23; `design-state.md@ecb8043` | TASK-23 originally named `setRadius`; the NEA Body table includes radius and a Shape reference | Body holds a `Shape` reference and exposes `setShape()`; CircleShape/SquareShape dimensions are immutable |

{{ROBERT: For each listed change, explain why it was necessary and what impact it has on later milestones.}}

## 6. Review and next steps

{{ROBERT: Review M-2: state what went well, what did not, what you will carry forward, and your decision for M-3 PhysicsRule + CollisionDetector.}}

---
## Self-audit (delete before pasting into the NEA)

- [x] Each M-2 task appears in section 2 with a commit SHA; TASK-171 is linked to the design-state change in `ecb8043` but that commit has no TASK-171 closing trailer.
- [x] Every test has an ID and is listed as unmapped to Design 2.7.
- [ ] Failed tests include original output and exact before/after evidence; original output and the initial pre-implementation snapshot remain open prompts.
- [x] Validation is shown and linked to tests.
- [x] Dates and commit range are present.
- [x] Screenshots are not applicable (no UI task).
- [ ] Stakeholder feedback recorded.
- [ ] Review and justification markers resolved.
- [x] Linked to Analysis Feature 3, S-2, and tagged success criteria.

Open markers: 23   Unmapped tests: B-01–B-13, C-01–C-02, S-01–S-02   Gaps: independent live Asana task lookup unavailable; initial failure output not retained; Robert reasoning/feedback/classification prompts remain.
