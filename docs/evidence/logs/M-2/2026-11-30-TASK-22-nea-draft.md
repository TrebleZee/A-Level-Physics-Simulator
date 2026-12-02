# TASK-22 NEA Draft — Body.update Accumulator Reset Test

> Student-reviewed draft. Edit to reflect the student's own account.

**Date:** 30 November 2026
**Tested:** `Body.update(double)` force-accumulator reset.
**Purpose:** Check that accumulated force affects one tick only and is cleared before the next update.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Mass `2`; apply force `(4, 0)`; update twice with `dt = 0.5`, applying no force before the second update | First tick gives acceleration `(2, 0)`, velocity `1`, and position `0`; second tick gives acceleration `(0, 0)`, keeps velocity `1`, and advances position to `0.5` | `BodyTest` observed first-tick acceleration `(2, 0)`, velocity `1`, and position `0`; after the second tick acceleration was `(0, 0)`, velocity remained `1`, and position was `0.5` | Pass |

**Conclusion:** The force was applied only during the first tick; the accumulator-reset scenario passed.