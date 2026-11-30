# TASK-23 NEA Draft — Body Getters and Setters

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 30 November 2026
**Development:** Implemented accessors and mutators for the `Body` position, velocity, mass, and shape properties.
**Reasoning (student review):** [Explain how these methods support access to body state while keeping state changes within the model API.]
**Implementation:** Getters expose the current property values; setters update them, reject null vector/shape values, and retain positive finite mass validation.
**Testing:** `BodyTest.gettersAndSetters_exposeBodyState` and `BodyTest.setMass_rejectsNonPositiveOrNonFiniteMass` — expected assigned values to be returned and invalid masses to be rejected; actual results matched; Pass. The full Maven suite passed (34 tests).
**Next step:** Review the acceleration state and getter evidence for TASK-112 and TASK-113.