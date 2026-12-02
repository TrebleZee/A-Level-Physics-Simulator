# TASK-19 NEA Draft — Body.applyForce Tests

> Student-reviewed draft. Edit to reflect the student's own account.

**Date:** 30 November 2026
**Tested:** `Body.applyForce()`.
**Purpose:** Check that applied force vectors accumulate component-wise and that invalid input is rejected.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Apply `(6, -4)` and `(2, 8)` to a body of mass `2`, then update | Accumulated force is `(8, 4)` and acceleration is `(4, 2)` | `BodyTest` observed acceleration `(4, 2)` | Pass |
| Apply `(6, -4)` and `(-6, 4)` to a body of mass `2`, then update | Opposing forces cancel and acceleration is `(0, 0)` | `BodyTest` observed acceleration `(0, 0)` | Pass |
| Apply `null` | Reject the input with `IllegalArgumentException` | `BodyTest` observed `IllegalArgumentException` | Pass |

**Conclusion:** The force-accumulation cases passed, including component-wise addition, cancellation, and null rejection.