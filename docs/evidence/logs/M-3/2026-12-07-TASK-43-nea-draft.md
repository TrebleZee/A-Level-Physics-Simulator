# TASK-43 NEA Draft — Circle/polygon contact normal accuracy

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 7 December 2026  
**Tested:** `CollisionDetector.narrowPhase()` for a circle and a square polygon.  
**Purpose:** Check that a circle/polygon contact normal follows the direction from the circle to the polygon's closest point, within 0.01 radians.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Circle radius 0.8 at (0, 0); square of side 1 at (0.9, 0.9). The closest square point is (0.4, 0.4), giving a diagonal contact normal. | One contact whose normal is within 0.01 radians of the correctly oriented normalized closest-point direction. | One contact; the normal's angular difference from the expected direction was below 0.01 radians. | Pass |

**Conclusion:** The corner-contact case passes the specified angular tolerance for the current `SquareShape` polygon representation. The `CollisionDetectorTest` class passed all 10 cases, and the full `mvnw.cmd test` run passed 78 tests with no failures, errors, or skips. JaCoCo reported an execution-data/class mismatch for `PhysicsRule`, so the coverage report is unreliable for this run.
