# TASK-113 NEA Draft — Body Acceleration Tests

> Student-reviewed draft. Edit to reflect the student's own account.

**Date:** 30 November 2026
**Tested:** `Body` acceleration state [SC 7.5].
**Purpose:** Check that acceleration starts at zero, reflects force divided by mass after an update, and is retained as readable body state.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Construct a body with mass `2` and no applied force | Initial acceleration is `(0, 0)` | `BodyTest` observed initial acceleration `(0, 0)` | Pass |
| Apply forces `(6, -4)` and `(2, 8)` to a body of mass `2`; update | Acceleration is `(4, 2)` and remains available through `getAcceleration()` | `BodyTest` observed acceleration `(4, 2)` after the update | Pass |
| Update again without applying force | Acceleration is recalculated as `(0, 0)` for the new tick | `BodyTest` asserted both acceleration components were `0` | Pass |

**Conclusion:** The acceleration-state checks passed for initialization, calculation, readout, and the subsequent force-free tick.