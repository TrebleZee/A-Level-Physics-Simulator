# TASK-174 NEA Draft — SquareShape Average Cross-Sectional Area

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 3 December 2026  
**Problem:** `SquareShape.getArea()` is used by `DragRule` to determine drag magnitude for a cube. The existing shape test still expected the square's face area, although the cube's average projected cross-sectional area is required.
**Investigation:** The average projected area of a cube with side length \(s\) is its surface area divided by four: \(6s^2/4 = 1.5s^2\). The targeted `SquareShapeTest` run failed because it expected 16.0 for side length 4.0 while the method returned 24.0.
**Fix:** Kept `SquareShape.getArea()` at \(1.5s^2\), documented why the value represents the cube's mean projected area, and updated the geometry test to expect 24.0. Added a `DragRuleTest` regression check that verifies the square shape's area contributes to calculated drag.
**Reasoning (student review):** [Confirm why an average projected area is appropriate when applying drag to a cube represented by `SquareShape`.]
**Testing:** `.\mvnw.cmd -Dtest=SquareShapeTest,DragRuleTest test` — 3 tests passed. `.\mvnw.cmd test` — 57 tests passed with 0 failures, errors, or skips. JaCoCo reported a `PhysicsRule` execution-data/class mismatch, so coverage data is unreliable for this run.
**Task tracking:** Local retrospective TASK-174 in `docs/planning/backlog-v4.md`; not synced to Asana.
