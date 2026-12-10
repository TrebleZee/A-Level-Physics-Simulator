# TASK-25 NEA Draft — Physics rule contract and templates

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 2 December 2026
**Tested:** `PhysicsRule.apply(SimulationState)`, `BasicRule.apply(SimulationState)`, and `PairwiseRule.apply(SimulationState)`.
**Purpose:** Check that custom state-level rules can apply without a template and that the optional templates filter bodies/pairs and dispatch calculated forces correctly.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| A custom `PhysicsRule` applies a force of `(6, 0)` to a body with mass `2`. | State-level application is permitted; acceleration is `(3, 0)`. | The assertion passed with acceleration `(3, 0)`. | Pass |
| A `BasicRule` detects one of two bodies and calculates force `(4, -2)` for it. | Only the detected body receives the force; accelerations are `(2, -1)` and `(0, 0)`. | All acceleration assertions passed. | Pass |
| A `PairwiseRule` applies the position-difference force across three bodies. | Each unordered pair is processed once; resulting x accelerations are `4`, `1`, and `-5`, with zero y acceleration. | All acceleration assertions passed. | Pass |
| A `PairwiseRule` rejects the first/third pair. | No calculation or force application occurs for that rejected pair; x accelerations are `1`, `1`, and `-2`. | All acceleration assertions passed. | Pass |

**Conclusion:** The focused Maven run executed 4 tests with 0 failures, errors, or skips. This verifies the interface's state-level contract and the templates' detection and force-dispatch behavior. It does not test concrete gravity calculations or `RuleConfig` enablement.
