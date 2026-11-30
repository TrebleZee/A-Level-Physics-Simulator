# Development Log: M-1 Vector2D

**Status:** DRAFT (6 open ROBERT markers)
**Branch:** m1/vector2d   **PR:** https://github.com/TrebleZee/A-Level-Physics-Simulator/pull/9
**Dates:** 2026-11-30 to 2026-11-30
**Commits:** ef96e43..ee00d67 (4 commits)
**Linked to:** Analysis Feature F? (vector foundation); sub-system S-1; success criteria none tagged on TASK-13–16 (untagged foundation tasks)

## 1. Stage overview

M-1 completed immutable `Vector2D` for the physics model: finite-component construction, arithmetic (`add` / `subtract` / `scale`), measurement (`magnitude` / `normalize` / `dot`), plus unit tests. The milestone changed 7 files across model, test, planning and evidence. Tasks: 3 feat, 1 test. Date range: 2026-11-30.

{{ROBERT: In your own words, how does this stage relate to the breakdown you made in Analysis/Design, and why was Vector2D built at this point in the order?}}

## 2. Development narrative

### Vector2D

- **Built:**
  - Finite validation in `Vector2D(double, double)` — TASK-13 — `3f80885`
  - `add` / `subtract` / `scale` (and `magnitude` restored in the same commit range) — TASK-14 — `08a9360`
  - `normalize` / `dot` (also `negate` / `cross` in code) — TASK-15 — `d6f9590`
  - `Vector2DTest` covering all public methods — TASK-16 — `ee00d67`
- **Code:** `src/main/java/fyzzbox/physicsapp/model/core/Vector2D.java@ee00d67`

```java
public Vector2D(double x, double y) {
    if (Double.isNaN(x) || Double.isNaN(y)) {
        throw new IllegalArgumentException("Vector components cannot be NaN.");
    } else if (Double.isInfinite(x) || Double.isInfinite(y)) {
        throw new IllegalArgumentException("Vector components cannot be infinite.");
    } else {
        this.x = x;
        this.y = y;
    }
}

public Vector2D add(Vector2D other) {
    return new Vector2D(x + other.x, y + other.y);
}

public Vector2D normalize() {
    double mag = magnitude();
    if (mag == 0.0) {
        return zero();
    }
    return scale(1.0 / mag);
}

public double dot(Vector2D other) {
    return x * other.x + y * other.y;
}
```

- **Validation implemented:**
  - Rejects `NaN` components — exercised by `constructor_rejectsNaNComponents`
  - Rejects ±infinity components — exercised by `constructor_rejectsInfiniteComponents`
  - Zero-magnitude normalisation returns `zero()` — exercised by `normalize_returnsZeroVectorForZeroInput`
- **Coding techniques evidenced:** immutable class (`final` fields, no setters) at `Vector2D.java@ee00d67`; guard clauses in the constructor; derived values returned as new instances from arithmetic methods.
- {{ROBERT: Explain and justify why this approach was taken here. Name the principle (abstraction, decomposition, single responsibility...) and say what alternative you rejected.}}

## 3. Testing to inform development

### 3.1 Test summary

| Test ID | Design 2.7 ID | What is tested | Input data | Data type | Expected | Actual | Result | Commit |
|---|---|---|---|---|---|---|---|---|
| V2D-01 | unmapped | Constructor accepts finite components | (3.0, -4.0) | `{{ROBERT: classify}}` | x=3.0, y=-4.0 | as expected | Pass | ee00d67 |
| V2D-02 | unmapped | Constructor rejects NaN | NaN in x or y | erroneous | IllegalArgumentException | as expected | Pass | ee00d67 |
| V2D-03 | unmapped | Constructor rejects infinity | ±∞ in a component | erroneous | IllegalArgumentException | as expected | Pass | ee00d67 |
| V2D-04 | unmapped | add returns sum; operand unchanged | (1,2)+(3,-4) | `{{ROBERT: classify}}` | (4,-2); original (1,2) | as expected | Pass | ee00d67 |
| V2D-05 | unmapped | subtract returns difference | (5,2)-(3,-1) | `{{ROBERT: classify}}` | (2,3) | as expected | Pass | ee00d67 |
| V2D-06 | unmapped | scale returns scaled vector; operand unchanged | (2,-3)×4 | `{{ROBERT: classify}}` | (8,-12); original (2,-3) | as expected | Pass | ee00d67 |
| V2D-07 | unmapped | magnitude returns length | (3,4) | `{{ROBERT: classify}}` | 5.0 | as expected | Pass | ee00d67 |
| V2D-08 | unmapped | normalize returns unit vector | (3,4) | `{{ROBERT: classify}}` | (0.6, 0.8) | as expected | Pass | ee00d67 |
| V2D-09 | unmapped | normalize of zero returns zero | zero vector | boundary | (0,0) | as expected | Pass | ee00d67 |
| V2D-10 | unmapped | dot returns scalar product | (2,3)·(4,-1) | `{{ROBERT: classify}}` | 5.0 | as expected | Pass | ee00d67 |
| V2D-11 | unmapped | negate flips both components | (2,-3) | `{{ROBERT: classify}}` | (-2,3) | as expected | Pass | ee00d67 |
| V2D-12 | unmapped | cross returns 2D scalar cross product | (2,3)×(4,-1) | `{{ROBERT: classify}}` | -14.0 | as expected | Pass | ee00d67 |
| V2D-13 | unmapped | zero factory | none | `{{ROBERT: classify}}` | (0,0) | as expected | Pass | ee00d67 |

Unmapped Design 2.7 IDs: all V2D-01–13 (no `@DisplayName("D-nn:…")`; D-01..D-04 not defined in repo planning docs).

### 3.2 Failed tests and remedial action

No test failures occurred in this stage (verified from git history).

{{ROBERT: Comment on why, e.g. whether tests were run before code was complete.}}

### 3.3 Coverage

| Class | Line % | Branch % |
|---|---:|---:|
| Vector2D | 100.0% | 100.0% |

Source: `target/site/jacoco/jacoco.csv` after `.\mvnw.cmd test` on 2026-11-30 (0 missed / 22 lines; 0 missed / 10 branches).

### 3.4 Visual evidence

None required for M-1 (no FXML/UI tasks).

## 4. Stakeholder feedback

{{ROBERT: Record feedback from Mr Zhong and/or the student representatives on this stage (date, who, what they said, what changed as a result), or state that none was sought and why.}}

## 5. Changes to design or requirements

| Item | Where | Design state said | Code does |
|---|---|---|---|
| Method spelling | Vector2D.java@ee00d67 | `normalise()` | `normalize()` |
| Extra methods | Vector2D.java@ee00d67 | methods: ctor · add · subtract · scale · magnitude · normalise · dot | also `negate()`, `cross()`, and static `zero()` |
| Scaffold rebuild order | commits `3f80885`→`08a9360`→`d6f9590` | Vector2D methods listed as a single class surface | Existing scaffold methods were temporarily removed then re-added across TASK-13–15 |

{{ROBERT: For each change, explain why it was necessary and what impact it has on later stages.}}

## 6. Review and next steps

{{ROBERT: Review this stage: what went well, what did not, what you will carry forward. State the decision for the next milestone M-2 Body.}}

---
## Self-audit (delete before pasting into the NEA)
Criteria checklist with agent-verifiable items ticked and the rest left to Robert:
- [x] Each task in this milestone appears in section 2 with commit SHA
- [ ] Every test has an ID and maps to Design 2.7, or is listed as unmapped
- [x] Failed tests include before/after code and re-run evidence (N/A — none in history)
- [x] Validation shown and shown to be tested
- [x] Dates present for the stage
- [x] Screenshots inserted for every visual test (N/A — none)
- [ ] Stakeholder feedback recorded
- [ ] Review and justification markers all resolved
- [ ] Linked back to Analysis/Design breakdown
Open markers: 6   Unmapped tests: V2D-01..V2D-13   Gaps the agent could not fill: Asana completion status; Design 2.7 D-01..D-04 definitions; PR URL until draft created
