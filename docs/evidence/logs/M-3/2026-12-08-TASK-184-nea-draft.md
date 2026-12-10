# TASK-184 NEA Draft — Broadphase caller-input preservation

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 8 December 2026
**Problem:** `CollisionDetector.broadPhase()` sorted the caller's body list in place, which changed simulation-owned input order and could fail when the caller supplied an unmodifiable list.

**Investigation:** The previous implementation called `bodies.sort(...)` directly. Its test expected the supplied list to become sorted, so caller-mutation and contract mismatch were recorded as accepted behaviour.

**Change on 8 December (superseded 9 December):** Changed `broadPhase()` to copy the supplied list into a private `sweepBodies` list, sort only that copy, and run the sort-and-sweep candidate generation over the copy. At that point, the caller's list was unchanged and unmodifiable lists were accepted.

**Testing on 8 December:** `CollisionDetectorTest.broadPhase_preservesCallerOrderAndAcceptsUnmodifiableInput` supplied a two-body `Collections.unmodifiableList`; the expected result was unchanged `[right, left]` order after broadphase. The test passed. The full collision test class passed 12 tests, the focused M-3 command passed 36 tests, and the full Maven suite passed 88 tests.

**Student-directed design update:** Robert confirmed that `broadPhase()` should sort the supplied body list in place by `minX`, consistent with D14. Preserving caller order and accepting unmodifiable lists are not the intended contract; the 8 December copy-sorting change is superseded.

**Updated test and verification:** `CollisionDetectorTest.broadPhase_sortsCallerListInPlace` starts with `[right, left]` and expects `[left, right]`. It failed against the copy-sorting implementation and passed after `broadPhase()` was changed to sort the supplied list. In the isolated M-3 checkout at `fd2172f` with the current source/test changes, `package` passed 80 tests, the focused M-3 command passed 36 tests, and `test` passed 80 tests; all had 0 failures, errors, or skips.
