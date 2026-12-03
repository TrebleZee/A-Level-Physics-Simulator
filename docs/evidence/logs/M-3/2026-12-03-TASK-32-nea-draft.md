# TASK-32 NEA Draft — Electric Field Rule

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 3 December 2026  
**Development:** Implemented `ElectricFieldRule` as a pairwise `PhysicsRule` for charged bodies.  
**Reasoning (student review):** [Confirm why modelling electric interactions as a pairwise rule is appropriate for this simulation.]  
**Implementation:** `detect(Body, Body)` accepts only pairs with non-zero charge. `calculate(Body, Body)` uses Coulomb's law, \(F = kq_1q_2/r^2\), directs like charges apart and unlike charges together, and uses the sum of the bodies' half-widths as a minimum separation. Coincident positions return zero. `PairwiseRule` applies equal-and-opposite forces to each accepted pair.  
**Testing:** `.\mvnw.cmd '-Dtest=ElectricFieldRuleTest' test` — 4 focused tests passed with 0 failures, errors, or skips.  
**Next step:** Keep the implementation and test task statuses aligned with the project task tracker.
