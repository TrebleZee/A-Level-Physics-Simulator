# TASK-21 NEA Draft — Body.update Integration Tests

> Student-reviewed draft. Edit to reflect the student's own account.

**Date:** 30 November 2026
**Tested:** `Body.update(double)` force-to-motion integration.
**Purpose:** Check `F = ma`, velocity and position updates, and D13's position-first explicit Euler order.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Mass `2`; apply `(6, -4)` and `(2, 8)`; update with `dt = 0.5` from rest | Acceleration `(4, 2)`, velocity `(2, 1)`, position `(0, 0)` | `BodyTest` observed acceleration `(4, 2)`, velocity `(2, 1)`, and position `(0, 0)` | Pass |
| Position `(1, 2)`, velocity `(3, -4)`, mass `2`, force `(4, 2)`; update with `dt = 0.5` | Acceleration `(2, 1)`, position `(2.5, 0)` from the starting velocity, then velocity `(4, -3.5)` | `BodyTest` observed acceleration `(2, 1)`, position `(2.5, 0)`, and velocity `(4, -3.5)` | Pass |

**Conclusion:** The integration checks passed. The nonzero starting velocity case confirms position is updated from the velocity at the start of the tick, as specified by D13.