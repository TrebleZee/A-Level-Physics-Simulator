# TASK-31 NEA Draft — Newtonian Gravity Tests

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 3 December 2026  
**Tested:** `NewtonianGravityRule.calculate(Body, Body)` and pairwise application.  
**Purpose:** Check the inverse-square force calculation, attraction, equal-and-opposite pair forces, and the coincident-position guard.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Masses 2 and 3 at x positions 0 and 4. | Force on the first body points in +x with magnitude \(G(2)(3)/16\); y component is zero. | Both component assertions passed. | Pass |
| Apply the rule to the same two bodies and update them. | Accelerations are \(3G/16\) and \(-2G/16\) on x, respectively. | Both acceleration assertions passed. | Pass |
| Two bodies share the same position. | Calculated force is zero. | Both force components were zero. | Pass |

**Conclusion:** The focused Maven run executed 3 tests with 0 failures, errors, or skips.
