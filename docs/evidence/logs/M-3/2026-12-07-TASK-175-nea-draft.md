# TASK-175 NEA Draft — Broadphase candidate completeness

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 7 December 2026  
**Tested:** `CollisionDetector.broadPhase()`.  
**Purpose:** Check that sort-and-sweep broadphase returns every body pair whose AABBs overlap or touch, without adding pairs whose AABBs are separated.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Five circles and squares with varied bounds, including AABBs touching at their x or y edges; compare every pair against an independent all-pairs AABB check. | All six overlapping-or-touching AABB pairs are returned exactly once; separated pairs are omitted. | Six candidates returned. Each of the six expected pairs was present, separated pairs were absent, and the candidate count showed no duplicates. | Pass |

**Conclusion:** The completeness check confirms inclusive AABB edge handling across mixed circle and square bounds. The existing 20-body candidate-count check also passed. `CollisionDetectorTest` passed all 10 cases; the full `mvnw.cmd test` run passed 78 tests with no failures, errors, or skips. JaCoCo reported an execution-data/class mismatch for `PhysicsRule`, so the coverage report is unreliable for this run.
