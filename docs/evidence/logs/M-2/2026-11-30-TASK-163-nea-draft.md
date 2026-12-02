# TASK-163 NEA Draft — Shape Geometry Contract

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 30 November 2026
**Development:** Added the `Shape` interface as a shared geometry contract for body shapes.
**Reasoning (student review):** [Explain why world position belongs to `Body` while intrinsic dimensions and geometry belong to each shape.]
**Implementation:** The interface defines `ShapeType`, `getShapeType()`, `getArea()`, `getHalfWidth()`, and `getHalfHeight()`. The type enum provides shape identifiers; circles and squares are the concrete implementations in this milestone.
**Testing:** `CircleShapeTest` and `SquareShapeTest` — both implementations expose the shared type, area, and half-extents contract; all 4 shape tests passed.
**Next step:** Use shape half-extents with body positions in collision detection.