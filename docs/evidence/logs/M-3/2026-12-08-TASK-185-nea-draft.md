# TASK-185 NEA Draft — Fixed-timestep ContactData bounds

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 8 December 2026
**Problem:** `ContactData` allowed time of impact up to `1/30 s`, while the M-3 design state records the fixed engine timestep as `1/60 s`.

**Investigation:** The constructor comparison used `1 / 30.0`, and generated swept contacts also clamped to that larger bound. This could accept a time-of-impact value longer than one documented engine tick.

**Fix:** Added `ContactData.MAX_TIME_OF_IMPACT = 1.0 / 60.0`. Constructor validation now rejects values outside `[0, 1/60 s]`, and swept circle/square, square/square, and wall contact paths clamp generated time-of-impact values to the fixed-step bound.

**Testing:** `ContactDataTest.constructsWithFiniteValidValues` accepts the exact `1/60 s` maximum. `ContactDataTest.rejectsTimeOfImpactAboveFixedTimestep` rejects `MAX_TIME_OF_IMPACT + 1e-6`. The ContactData test class passed 6 tests, the focused M-3 command passed 36 tests, and the full Maven suite passed 88 tests.

**Next step:** Student review should explain why CCD time of impact must be bounded by one engine tick and how the 1/60-second timestep supports this design.
