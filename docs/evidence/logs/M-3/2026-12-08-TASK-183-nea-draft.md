# TASK-183 NEA Draft — Square/circle narrowphase normal coverage

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 8 December 2026
**Tested:** `CollisionDetector.narrowPhase()` for an overlapping square/circle pair.
**Purpose:** Check that the reverse shape-pair dispatch produces a valid unit contact normal within the SC 3.4 tolerance of 0.01 radians.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Square centre (0, 0), side 1; circle centre (0.9, 0.9), radius 0.8. | One contact; normal points consistently between the bodies and differs from the expected (0.707, 0.707) direction by less than 0.01 radians. | One contact was returned. The normal passed the square/circle direction checks and angular tolerance. | Pass |

**Conclusion:** The square/circle ordered dispatch is now covered explicitly, complementing the existing circle/square, circle/circle, and square/square tests. The focused M-3 readiness run passed 36 tests and the full Maven suite passed 88 tests.

**Student review:** Confirm how this shape-pair test meets the student's interpretation of SC 3.4 and why 0.01 radians is an appropriate accuracy check.
