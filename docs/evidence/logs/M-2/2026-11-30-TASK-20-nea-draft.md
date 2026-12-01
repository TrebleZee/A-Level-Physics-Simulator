# TASK-20 NEA Draft — Body Update Integration

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** Updated 1 December 2026
**Development:** Clarified D13 and the `Body.update()` evidence for position-first constant-acceleration integration at the fixed `1/60 s` base timestep.
**Reasoning (student review):** [Explain in your own words why the position-first constant-acceleration formula is used, how it differs from explicit Euler and the legacy velocity-first order, and how the one-second test supports the choice.]
**Implementation:** The method calculates acceleration as force divided by mass, advances position by `velocity * dt + 0.5 * acceleration * dt * dt`, then updates velocity and clears the force accumulator. This position update is exact for constant acceleration over a tick.
**Testing:** `BodyTest.applyForce_accumulatesForcesAndUpdateIntegratesAcceleration`, `BodyTest.update_usesConstantAccelerationForPositionBeforeUpdatingVelocity`, `BodyTest.update_matchesConstantAccelerationAfterOneSecondAtBaseTimeStep`, and `BodyTest.update_clearsAccumulatedForceAfterTheTick` cover force accumulation, position/velocity integration, the 60-tick one-second check, and accumulator reset. `BodyTest` passes 13 tests; the clean Maven suite passes 44 tests.
**Next step:** Review and replace the reasoning prompt with your own account before treating this draft as a final NEA log.