# TASK-21 NEA Draft — Body.update Integration Tests

> Student-reviewed draft. Edit to reflect the student's own account.

**Date:** Updated 1 December 2026
**Tested:** `Body.update(double)` force-to-motion integration.
**Purpose:** Check `F = ma`, position-first constant-acceleration integration (D13), and the one-second accuracy criterion at the fixed `1/60 s` base timestep.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Mass `2`; apply `(6, -4)` and `(2, 8)`; update with `dt = 0.5` from rest | Acceleration `(4, 2)`, velocity `(2, 1)`, position `(0.5, 0.25)` | `BodyTest` observed acceleration `(4, 2)`, velocity `(2, 1)`, and position `(0.5, 0.25)` | Pass |
| Position `(1, 2)`, velocity `(3, -4)`, mass `2`, force `(4, 2)`; update with `dt = 0.5` | Acceleration `(2, 1)`, position `(2.75, 0.125)` using `v*dt + 0.5*a*dt^2`, then velocity `(4, -3.5)` | `BodyTest` observed acceleration `(2, 1)`, position `(2.75, 0.125)`, and velocity `(4, -3.5)` | Pass |
| Mass `1`; apply `(9.81, 0)` and update for 60 ticks at `dt = 1/60 s`, reapplying the force each tick | After exactly 1 s, position `x = 4.905 m` (`0.5*9.81*1^2`), with relative error ≤ 1% | `BodyTest.update_matchesConstantAccelerationAfterOneSecondAtBaseTimeStep` passed; the double-precision recurrence gives `4.9050000000000011 m` (about `1.81e-14%` error), and the test asserts position within `1e-10 m` plus relative error ≤ 1% | Pass |

**Conclusion:** The integration checks passed. D13 uses position-first constant-acceleration integration, which accounts for acceleration during each tick and matches the 1-second analytic position within the required 1% at the `1/60 s` base timestep.