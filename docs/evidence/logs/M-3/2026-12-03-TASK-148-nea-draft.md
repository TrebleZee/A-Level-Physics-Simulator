# TASK-148 NEA Draft — Uniform Gravity Tests

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 3 December 2026  
**Tested:** `UniformGravityRule.calculate(Body)` and `UniformGravityRule.apply(SimulationState)`.  
**Purpose:** Check \(F=mg\) for an individual body and verify that the rule applies the field consistently to every body.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Mass 3, surface gravity 9.81. | Force is `(0, 29.43)`. | Both vector component assertions passed. | Pass |
| Bodies of masses 2 and 5 in one state; surface gravity 9.81. | Both bodies have y acceleration 9.81 after applying the rule. | Both acceleration assertions passed. | Pass |

**Conclusion:** The focused Maven run executed 2 tests with 0 failures, errors, or skips.
