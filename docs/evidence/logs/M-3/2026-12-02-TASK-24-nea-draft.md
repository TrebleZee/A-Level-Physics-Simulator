# TASK-24 NEA Draft — PhysicsRule application contract

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 2 December 2026
**Development:** The follow-up design keeps `PhysicsRule.apply(SimulationState)` as the minimal state-level contract and moves common application patterns into optional `BasicRule` (single body) and `PairwiseRule` (equal-and-opposite body pairs) abstract templates. Rules with other application patterns can implement the interface directly.
**Reasoning (student review):** [Confirm the rationale for separating the general state-level contract from optional single-body and pairwise templates. Resolve design-state Q14 for calculate() visibility on the template bases.]
**Implementation:** The current worktree has `NewtonianGravityRule` using `PairwiseRule`; `UniformGravityRule` still implements `PhysicsRule` directly rather than reusing `BasicRule`. Both template bases currently have null-returning `calculate` defaults, so concrete calculations should be made mandatory before treating them as safe extension points.
**Testing:** `mvnw.cmd test` against the current hierarchy — 48 tests passed, 0 failures, errors, or skips. `PhysicsRuleTest` covers both gravity rules and a custom state-level rule. Maven emitted a JaCoCo execution-data/class mismatch warning, so the coverage report is not reliable for this run.
**Next step:** Make template calculations mandatory and align uniform gravity with the single-body template if D16 remains the intended design. Asana task statuses remain unchanged until their criteria are separately verified.