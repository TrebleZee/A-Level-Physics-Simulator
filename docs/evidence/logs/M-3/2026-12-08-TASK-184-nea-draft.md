# TASK-184 NEA Draft — Broadphase caller-input preservation

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 8 December 2026
**Problem:** `CollisionDetector.broadPhase()` sorted the caller's body list in place, which changed simulation-owned input order and could fail when the caller supplied an unmodifiable list.

**Investigation:** The previous implementation called `bodies.sort(...)` directly. Its test expected the supplied list to become sorted, so caller-mutation and contract mismatch were recorded as accepted behaviour.

**Fix:** Changed `broadPhase()` to copy the supplied list into a private `sweepBodies` list, sort only that copy, and run the sort-and-sweep candidate generation over the copy. The caller's list is therefore unchanged and unmodifiable lists are accepted.

**Testing:** `CollisionDetectorTest.broadPhase_preservesCallerOrderAndAcceptsUnmodifiableInput` supplied a two-body `Collections.unmodifiableList`; the expected result was unchanged `[right, left]` order after broadphase. The test passed. The full collision test class passed 12 tests, the focused M-3 command passed 36 tests, and the full Maven suite passed 88 tests.

**Next step:** Student review should confirm that broadphase input preservation is important for stable body ordering elsewhere in the simulation.
