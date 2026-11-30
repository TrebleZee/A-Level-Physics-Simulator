# TASK-20 NEA Draft — Body Update Integration

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 30 November 2026
**Development:** Updated `Body.update()` to integrate accumulated force with an explicit position-first order (design shift D13).
**Reasoning (student review):** [Explain why position-first integration is preferred for this simulation and why it intentionally differs from the legacy velocity-first order.]
**Implementation:** The method calculates acceleration as force divided by mass, updates position using the velocity at the start of the tick, then updates velocity and clears the force accumulator.
**Testing:** `BodyTest.applyForce_accumulatesForcesAndUpdateIntegratesAcceleration` and `BodyTest.update_clearsAccumulatedForceAfterTheTick` — expected position to use pre-update velocity and force not to carry over; the revised expectations failed before the order change and all 7 `BodyTest` tests passed afterward. The full Maven suite also passed (34 tests) after the change.
**Next step:** Review whether this explicit Euler order matches the intended simulation behavior and keep the acceptance criteria aligned (TASK-21 and TASK-22).