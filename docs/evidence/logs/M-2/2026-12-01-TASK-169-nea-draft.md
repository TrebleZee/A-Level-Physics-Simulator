# TASK-169 NEA Draft — One-Second F=ma Test

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 1 December 2026
**Tested:** `Body.update(double)` under repeated constant force.
**Purpose:** Check the one-second position against `s = 0.5at^2` at the fixed `1/60 s` base timestep, with relative error no greater than 1%.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| A `1 kg` body starts at rest; apply `(9.81, 0) N` and update for 60 ticks at `dt = 1/60 s`, reapplying force each tick | After `1 s`, `x = 4.905 m`, within 1% of `s = 0.5 × 9.81 × 1^2` | `BodyTest.update_matchesConstantAccelerationAfterOneSecondAtBaseTimeStep` passes; position is `4.9050000000000011 m` (relative error about `1.81e-14%`), within the test's `1e-10 m` tolerance | Pass |

**Conclusion:** The quantitative test confirms the constant-acceleration integration result at the chosen base timestep and verifies the 1% criterion.
