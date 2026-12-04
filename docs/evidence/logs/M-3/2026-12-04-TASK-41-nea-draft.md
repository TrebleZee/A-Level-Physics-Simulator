# TASK-41 NEA Draft — ContactData value object

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 4 December 2026
**Development:** Added `ContactData` as an immutable Java record carrying the two bodies in a collision, the collision normal, penetration depth, and time of impact.
**Reasoning (student review):** [Confirm why an immutable record is suitable for transferring collision results between the collision detector and resolver without allowing the contact details to change.]
**Implementation:** `ContactData` validates that both bodies and the normal are present, that the normal has unit magnitude, that penetration is not negative, and that time of impact is within the 1/30-second simulation time step. The validation uses `IllegalArgumentException` for invalid constructor arguments, and the values remain accessible through record accessor methods.
**Testing:** `.\mvnw.cmd test` — the full Maven test suite passed: 68 tests, 0 failures, 0 errors, and 0 skips. Maven reported that the JaCoCo execution data does not match all compiled classes, so the coverage report is not reliable for this run.
**Next step:** Add focused `ContactData` construction and validation tests, then implement TASK-42's discrete circle contact calculation and expected contact values.
