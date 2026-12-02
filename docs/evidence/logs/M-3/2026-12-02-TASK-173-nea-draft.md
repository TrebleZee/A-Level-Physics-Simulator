# TASK-173 NEA Draft — PhysicsRule application templates

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 2 December 2026
**Problem:** The earlier `PhysicsRule` contract included a per-body application pattern, which did not naturally represent pairwise force laws such as Newtonian gravity.
**Investigation:** Reviewing the rule contract and gravity implementations showed that state-level custom rules, single-body rules, and equal-and-opposite pairwise rules need different application patterns. This was a design limitation; no pre-existing failing test is claimed.
**Fix:** Kept `PhysicsRule` as a state-level `apply(SimulationState)` interface and added optional abstract `BasicRule` and `PairwiseRule` templates for single-body and equal-and-opposite pairwise iteration. Uniform gravity uses the single-body template, Newtonian gravity uses the pairwise template, and custom state-level rules can implement the interface directly.
**Reasoning (student review):** [Confirm why the general interface and the two optional application templates are appropriate for the simulator.]
**Testing:** `mvnw.cmd test` — expected the current regression and physics-rule tests to pass; actual result was 48 tests passed, with 0 failures, errors, or skips. Maven emitted a JaCoCo execution-data/class mismatch warning, so the coverage report is not reliable for this run.
**Next step:** Keep the local TASK-173 status separate from Asana until the task is added and reconciled there.
