# TASK-24 NEA Draft — PhysicsRule application contract

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 2 December 2026
**Development:** Changed `PhysicsRule.apply` from a per-body `apply(Body)` method to a default `apply(SimulationState)` method that checks each entity and applies the calculated force when `detect` returns true.
**Reasoning (student review):** [Confirm why the shared application loop belongs in the `PhysicsRule` interface, and resolve the intended visibility of `calculate()` (design-state Q14).]
**Implementation:** The default method iterates over `SimulationState.getEntities()`, calls `detect` for each body, then calls `calculate` and `Body.applyForce` for eligible bodies.
**Testing:** `mvnw.cmd test` — expected the project to compile and the existing regression suite to pass; actual result was 44 tests passed with 0 failures, errors, or skips. Pass for compilation/regression only; no `PhysicsRule`-specific test ran, and end-to-end application remains unverified because `SimulationState.getEntities()` currently returns `null`.
**Next step:** Resolve design-state Q14 and implement/test the `SimulationState` entity access before relying on `apply` at runtime.