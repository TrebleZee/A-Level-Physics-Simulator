# TASK-13 NEA Draft — Finite Vector2D Component Validation

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 30 November 2026
**Development:** Added finite-value validation to `Vector2D(double x, double y)` in `Vector2D`.
**Reasoning:** A vector should contain valid numerical components. Validation in the constructor prevents `NaN` or infinite values from entering the immutable vector state and may later be used by methods such as force, position and velocity calculations.

**Implementation:** The constructor checks both components with `Double.isNaN(...)` and `Double.isInfinite(...)`. Invalid components throw an `IllegalArgumentException` with a clear error message; valid components are assigned to the final `x` and `y` fields. The class remains immutable because these fields cannot be changed after construction.

**Testing:** `.\mvnw.cmd -q -DskipTests compile` — the project compiled successfully with the validation change. No dedicated `Vector2DTest` class currently exists, so constructor edge cases for `NaN`, positive infinity and negative infinity remain to be covered by JUnit tests.

**Review prompt:** State which design or testing considerations influenced the decision to validate both components in the constructor rather than at the point of use.

**Next step:** Implement and test the remaining `Vector2D` operations and add `TASK-16` JUnit coverage for valid and invalid component values.
