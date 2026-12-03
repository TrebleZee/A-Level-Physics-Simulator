# TASK-30 NEA Draft — Newtonian Gravity Rule

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 3 December 2026  
**Development:** Implemented `NewtonianGravityRule.calculate(Body, Body)` using Newton's law of universal gravitation and the pairwise rule template.  
**Reasoning (student review):** [Confirm why the pairwise template and a minimum separation are appropriate for this simulation.]  
**Implementation:** The rule uses \(F = Gm_1m_2/r^2\), points the force along the displacement between bodies, uses the sum of their half-widths as a minimum distance for overlapping bodies, and returns zero for coincident positions. `PairwiseRule` applies equal-and-opposite forces to each unordered pair.  
**Testing:** `.\mvnw.cmd '-Dtest=DragRuleTest,UniformGravityRuleTest,NewtonianGravityRuleTest' test` — the focused rule suite passed: 7 tests, 0 failures, errors, or skips.  
**Task tracking:** M-3 TASK-30 is listed in the project backlog; this draft does not update its Asana status.
