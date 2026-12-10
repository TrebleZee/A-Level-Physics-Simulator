# TASK-39 NEA Draft — Broadphase candidate-count test

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 4 December 2026  
**Tested:** `CollisionDetectorTest.broadPhase_reducesCandidatesBelowAllPairsForTwentyBodies`.  
**Purpose:** Check that the sort-and-sweep broadphase reduces candidate pairs below the 190 pairs in an all-pairs check for 20 bodies.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| 20 circles of radius 0.5 placed at x coordinates 0 to 19 on the same y coordinate. Adjacent AABBs touch, so they remain candidate pairs. | Fewer than 190 candidate pairs are returned. | 19 candidate pairs returned; the test passed. | Pass |

**Conclusion:** This scenario confirms that the broadphase produces fewer than 190 candidates for this 20-body arrangement. There is no narrowphase implementation or call counter in `CollisionDetector` yet, so the test measures candidate pairs that would be sent to narrowphase, not observed narrowphase invocations. Confirm the direct narrowphase-call threshold after integration. Student reasoning for selecting this arrangement: **[review and add personal reasoning]**.
