# TASK-167 NEA Draft — SquareShape Tests

> Student-reviewed draft. Edit to reflect the student's own account.

**Date:** 30 November 2026
**Tested:** `SquareShape` constructor and geometry methods.
**Purpose:** Check side-length validation and the square's `Shape` contract.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Side length `4.0` | Construction succeeds; area is `16.0`; type is `SQUARE`; both half-extents equal `2.0` | All expected values matched | Pass |
| Side length `0`, `-1`, `NaN`, positive infinity, or negative infinity | Construction is rejected | Each invalid side length threw `IllegalArgumentException` | Pass |

**Conclusion:** Both `SquareShapeTest` cases passed; the geometry and invalid-side-length checks behaved as expected.