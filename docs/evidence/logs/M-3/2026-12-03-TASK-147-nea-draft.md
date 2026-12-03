# TASK-147 NEA Draft — Uniform Gravity Rule

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 3 December 2026  
**Development:** Implemented `UniformGravityRule` as a single-body rule that calculates the gravitational force from mass and configured surface gravity.  
**Reasoning (student review):** [Confirm why a uniform field is appropriate for the simulator's near-surface gravity model.]  
**Implementation:** For each detected body, the rule calculates the downward force vector `(0, mass * surfaceGravity)`. Applying it to multiple bodies yields the same gravitational acceleration independent of their masses.  
**Testing:** `.\mvnw.cmd '-Dtest=DragRuleTest,UniformGravityRuleTest,NewtonianGravityRuleTest' test` — the focused rule suite passed: 7 tests, 0 failures, errors, or skips.  
**Task tracking:** M-3 TASK-147 is listed in the project backlog; this draft does not update its Asana status.
