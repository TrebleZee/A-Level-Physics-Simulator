# TASK-18 NEA Draft — Body Force Accumulation

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 30 November 2026
**Development:** Implemented `Body.applyForce()` to accumulate applied `Vector2D` forces.
**Reasoning (student review):** [Explain why forces are accumulated before a simulation update and how immutable vectors influenced the implementation.]
**Implementation:** Each call replaces the accumulator with the new vector returned by `Vector2D.add()`, preserving earlier forces without mutating vectors.
**Testing:** `BodyTest.applyForce_accumulatesForcesAndUpdateIntegratesAcceleration` and `BodyTest.applyForce_allowsOpposingForcesToCancel` — expected component-wise addition and cancellation; actual acceleration matched both results; Pass. The full Maven suite passed (34 tests).
**Next step:** Review the integration and accumulator-reset test evidence for TASK-20, TASK-21, and TASK-22.