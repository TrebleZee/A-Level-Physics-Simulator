# TASK-15 NEA Draft — Vector Measurement and Normalisation

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 30 November 2026
**Development:** Added magnitude, normalisation and dot-product operations to `Vector2D`.
**Reasoning:** Magnitude provides vector length, normalisation converts a vector to unit length and the dot product measures directional agreement. These operations will support later physics calculations, including direction, speed and interactions between forces or positions.

**Implementation:** `magnitude()` uses `Math.hypot(x, y)` for the vector length. `normalize()` calls `magnitude()` and returns `zero()` when the magnitude is zero, otherwise it scales the vector by `1 / magnitude`. `dot(Vector2D)` multiplies corresponding components and sums the products. Both normalisation and dot calculations return derived values without changing the original vector.

**Testing:** `.\mvnw.cmd -q -DskipTests compile` — the project compiled successfully with the measurement and normalisation methods. The implementation still requires dedicated JUnit evidence for magnitude, normalising a zero vector and calculating dot products.

**Review prompt:** State how normalising vectors will help when the simulator needs a direction without changing its magnitude or how the dot product will be interpreted in later calculations.

**Next step:** Add `Vector2DTest` under TASK-16 to verify all M-1 methods, including constructor validation and operation edge cases.
