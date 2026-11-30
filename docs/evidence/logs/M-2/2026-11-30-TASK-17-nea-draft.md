# TASK-17 NEA Draft — Body Mass Validation

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 30 November 2026
**Development:** Added `Body` construction and `setMass()` validation requiring a finite, positive mass.
**Reasoning (student review):** [Explain why a body must have positive mass and whether rejecting non-finite values was an intentional extension.]
**Implementation:** The constructor and mass setter throw `IllegalArgumentException` for zero, negative, `NaN`, or infinite values.
**Testing:** `BodyTest.constructor_acceptsPositiveMass` and `BodyTest.constructor_rejectsNonPositiveOrNonFiniteMass` — expected positive finite mass to be accepted and invalid mass values to be rejected; actual results matched; Pass. The full Maven suite passed (34 tests).
**Next step:** Review the force accumulation feature and its test evidence (TASK-18 and TASK-19).