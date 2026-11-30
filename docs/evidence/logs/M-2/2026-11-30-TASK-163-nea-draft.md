# TASK-163 NEA Draft — Shape Geometry Contract

> Student-reviewed planned-task draft. Complete the evidence after the backlog task is implemented and tested.

**Date:** 30 November 2026
**Planned development:** Define the shared `Shape` contract for shape type, area, and half-width/half-height geometry used by bodies.
**Reasoning (student review):** [Explain why body position belongs to `Body` while intrinsic dimensions and geometry belong to a shape implementation.]
**Current status:** A `Shape` interface with these geometry methods is present in the working tree; review and verify it against the planned circle and square implementations before marking TASK-163 complete.
**Testing:** No separate test result yet; the concrete shape tests in TASK-165 and TASK-167 should verify the contract through both implementations.
**Next step:** Finalise the shared interface and confirm its contract with the concrete shape tasks.