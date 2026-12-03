# TASK-36 NEA Draft — Drag Rule Tests

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 3 December 2026  
**Tested:** `DragRule.calculate(Body)`.  
**Purpose:** Check that drag follows the dynamic-pressure model, opposes motion, and is zero for a stationary body.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Unit-density air, unit-radius circle, velocity `(2, 0)`. | x force is \(-\frac{1}{2}(1)(2^2)(0.47)\pi\); y force is zero. | The initial test found twice the expected x magnitude; after adding the missing one-half factor, both component assertions passed. | Pass after fix |
| Same body at rest. | Both drag-force components are zero. | Both components were zero. | Pass |

**Conclusion:** The focused Maven run executed 2 tests with 0 failures, errors, or skips after the formula correction.
