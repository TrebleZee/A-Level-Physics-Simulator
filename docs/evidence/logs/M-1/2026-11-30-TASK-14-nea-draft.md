# TASK-14 NEA Draft — Vector Arithmetic Operations

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 30 November 2026
**Development:** Added `add(Vector2D)`, `subtract(Vector2D)` and `scale(double)` to `Vector2D`.
**Reasoning:** These operations allow the physics model to combine forces and velocities, calculate differences between positions and apply scalar changes such as time-step integration. Keeping each operation on the vector type reduces repeated component-wise calculations in later model classes.

**Implementation:** `add` adds the corresponding `x` and `y` components, `subtract` finds the component-wise difference, and `scale` multiplies both components by a scalar. Each method constructs and returns a new `Vector2D`, while `x` and `y` remain final fields. This preserves the immutable design of the class.

**Testing:** `.\mvnw.cmd -q -DskipTests compile` — the project compiled successfully with the vector arithmetic methods. A dedicated JUnit test class has not yet been created, so exact `add`, `subtract` and `scale` results should be recorded in `Vector2DTest` during TASK-16.

**Review prompt:** Explain why immutable vector arithmetic is useful in this physics model and whether it affects later force or position updates.

**Next step:** Complete magnitude, normalisation and dot-product testing under TASK-15 and TASK-16.
