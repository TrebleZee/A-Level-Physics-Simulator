# TASK-16 NEA Draft — Vector2D Unit Tests

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 30 November 2026
**Tested:** `Vector2DTest` — constructor validation, arithmetic, measurement, normalisation, dot/cross products, negate and zero
**Purpose:** Verify all `Vector2D` methods from M-1 (TASK-13–15), including finite-component validation and operation edge cases.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| `new Vector2D(3.0, -4.0)` | Components stored as 3.0 and -4.0 | `x() == 3.0`, `y() == -4.0` | Pass |
| Constructor with `NaN` or ±infinity in either component | `IllegalArgumentException` | Exception thrown for each invalid case | Pass |
| `(1, 2).add((3, -4))` | New vector `(4, -2)`; operand unchanged | Result `(4, -2)`; original still `(1, 2)` | Pass |
| `(5, 2).subtract((3, -1))` | `(2, 3)` | `(2, 3)` | Pass |
| `(2, -3).scale(4.0)` | `(8, -12)`; operand unchanged | Result `(8, -12)`; original still `(2, -3)` | Pass |
| `(3, 4).magnitude()` | `5.0` | `5.0` | Pass |
| `(3, 4).normalize()` | Unit vector `(0.6, 0.8)` | `(0.6, 0.8)` within `1e-10` | Pass |
| `Vector2D.zero().normalize()` | Zero vector `(0, 0)` | `(0, 0)` | Pass |
| `(2, 3).dot((4, -1))` | `5.0` | `5.0` | Pass |
| `(2, -3).negate()` | `(-2, 3)` | `(-2, 3)` | Pass |
| `(2, 3).cross((4, -1))` | `-14.0` | `-14.0` | Pass |
| `Vector2D.zero()` | `(0, 0)` | `(0, 0)` | Pass |

**Conclusion:** `.\mvnw.cmd "-Dtest=Vector2DTest" test` passed: 13 tests, 0 failures, 0 errors. M-1 `Vector2D` behaviour is covered by dedicated JUnit evidence.

**Review prompt:** Note which cases map to any personal test-plan IDs (for example D-01..D-04) if those labels are used in the NEA write-up.

**Next step:** Begin M-2 `Body` construction and mass validation (TASK-17).
