# TASK-165 NEA Draft — CircleShape Tests

> Student-reviewed draft. Edit to reflect the student's own account.

**Date:** 30 November 2026
**Tested:** `CircleShape` constructor and geometry methods.
**Purpose:** Check radius validation and the circle's `Shape` contract.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Radius `2.0` | Construction succeeds; area is `4π`; type is `CIRCLE`; both half-extents equal `2.0` | All expected values matched | Pass |
| Radius `0`, `-1`, `NaN`, positive infinity, or negative infinity | Construction is rejected | Each invalid radius threw `IllegalArgumentException` | Pass |

**Conclusion:** Both `CircleShapeTest` cases passed; the geometry and invalid-radius checks behaved as expected.