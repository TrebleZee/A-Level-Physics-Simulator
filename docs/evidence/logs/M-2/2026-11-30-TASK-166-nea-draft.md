# TASK-166 NEA Draft — SquareShape

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 30 November 2026
**Development:** Added `SquareShape` to represent axis-aligned square geometry through the shared `Shape` contract.
**Reasoning (student review):** [Explain why the square is initially axis-aligned and how its intrinsic side length determines its area and half-extents.]
**Implementation:** The class stores a finite positive side length, reports area as `sideLength²`, identifies itself as `SQUARE`, and reports half the side length for both half-extents.
**Testing:** `SquareShapeTest` — side length `4.0` produced area `16.0`, type `SQUARE`, and half-extents of `2.0`; zero, negative, `NaN`, and infinite side lengths were rejected. Both tests passed.
**Next step:** Use the square's geometry in collision detection.