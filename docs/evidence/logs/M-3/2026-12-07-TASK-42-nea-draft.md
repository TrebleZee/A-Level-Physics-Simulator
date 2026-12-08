# TASK-42 NEA Draft — Discrete circle contacts and ContactData values

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 7 December 2026  
**Tested:** `CollisionDetector.narrowPhase()` and the resulting `ContactData` values.  
**Purpose:** Check circle overlap, exact touching, separation, normal direction, penetration, and discrete time of impact.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Two circles of radius 0.5 with centres 0.75 units apart. | One contact; penetration 0.25, a unit normal directed from `bodyA` to `bodyB`, and time of impact 0. | One contact with the expected penetration, normal direction, and time of impact. | Pass |
| Two circles of radius 1 with centres at (0, 0) and (1.2, 1.6), exactly 2 units apart. | One contact at exact touch; zero penetration, normal direction along (0.6, 0.8), and time of impact 0. | Contact returned with zero penetration, the expected unit normal, and time of impact 0. | Pass |
| Two circles of radius 0.5 with centres 2 units apart. | No contact. | No contact returned. | Pass |

**Conclusion:** `CollisionDetectorTest` passed all 10 cases, including exact-touch contact and the circle-pair value checks. The full `mvnw.cmd test` run passed 78 tests with no failures, errors, or skips. JaCoCo reported an execution-data/class mismatch for `PhysicsRule`, so the coverage report is unreliable for this run.
