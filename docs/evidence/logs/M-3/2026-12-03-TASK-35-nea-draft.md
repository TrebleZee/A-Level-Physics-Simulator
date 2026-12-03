# TASK-35 NEA Draft — Drag Rule

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 3 December 2026  
**Development:** Implemented `DragRule.calculate(Body)` to return a force opposing a body's velocity.  
**Reasoning (student review):** [Confirm why this drag model and the selected shape drag coefficients are suitable for the simulator.]  
**Implementation:** The rule uses \(F_d = \frac{1}{2}\rho v^2 C_d A\), selecting a drag coefficient by shape and applying the resulting magnitude opposite the normalized velocity. A stationary body returns zero force.  
**Testing:** `.\mvnw.cmd '-Dtest=DragRuleTest,UniformGravityRuleTest,NewtonianGravityRuleTest' test` — the focused rule suite passed: 7 tests, 0 failures, errors, or skips. The first run exposed a missing one-half factor; the rule was corrected and the rerun passed.  
**Task tracking:** M-3 TASK-35 is listed in the project backlog; this draft does not update its Asana status.
