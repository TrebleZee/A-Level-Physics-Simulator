# TASK-112 NEA Draft — Body Acceleration State

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 30 November 2026
**Development:** Added acceleration state to `Body` for the current simulation tick.
**Reasoning (student review):** [Explain how retaining acceleration supports the model or the acceleration readout required by SC 7.5.]
**Implementation:** Acceleration starts at zero, is recalculated from accumulated force and mass during `update()`, and is exposed by `getAcceleration()`.
**Testing:** `BodyTest.constructor_acceptsPositiveMass` and `BodyTest.applyForce_accumulatesForcesAndUpdateIntegratesAcceleration` — expected initial zero acceleration and the calculated F/m value after updating; actual results matched; Pass. The full Maven suite passed (34 tests).
**Next step:** Confirm that this test evidence satisfies the planned acceleration test task (TASK-113).