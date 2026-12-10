# TASK-38 NEA Draft — Collision broadphase

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 4 December 2026  
**Development:** Added `CollisionDetector.broadPhase(List<Body>)` using sort-and-sweep over each body's axis-aligned bounding box (AABB).  
**Reasoning (student review):** [Confirm why rejecting bodies with separated AABBs before detailed collision checks is appropriate, and why sorting the input in place is acceptable. Java's stable adaptive list sort can run near-linearly when the list is already or nearly sorted; verify that this performance trade-off is appropriate for the simulator's body-list usage.]  
**Implementation:** The method sorts the supplied body list in place by minimum x-coordinate, removes active bodies whose maximum x-coordinate is left of the current body's minimum x-coordinate, then compares y intervals inclusively to emit candidate pairs. The in-place sort avoids allocating a second body list. This broadphase only identifies possible contacts; it does not perform narrowphase collision checks.  
**Testing:** `.\mvnw.cmd '-Dtest=CollisionDetectorTest' test` — 4 focused tests passed, with 0 failures, errors, or skips. Tests cover overlapping and separated AABBs, edge-touching intervals, in-place sorting, and candidate reduction with 20 bodies.  
**Next step:** Connect the candidate pairs to narrowphase collision detection and verify the full detection pipeline.
