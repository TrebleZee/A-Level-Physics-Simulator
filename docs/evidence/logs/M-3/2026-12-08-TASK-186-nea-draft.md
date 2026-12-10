# TASK-186 NEA Draft — M-3 planning and task reconciliation

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 8 December 2026
**Development:** Reconciled the fresh M-3 readiness plan with implementation evidence, backlog v6, design-state decisions, and the M-3 branch history.

**Implementation evidence on 8 December:** Added D21 for fixed-timestep and broadphase-copy semantics; retained D20 for pairwise Coulomb ElectricFieldRule behaviour and public calculate hooks; resolved Q14/Q15 in the design state; and marked TASK-183–186 complete in backlog v6. The broadphase-copy part of D21 was superseded by Robert's later design decision recorded below.

**Reconciliation:** The M-3 implementation branch is `m3/rules-and-detection`. Commit `f4f7afc` implements the four fresh readiness fixes on top of commit `1545c81`. Draft PR #11 remains open; its current body reports stale totals (21 focused tests and 86 full-suite tests), while the updated isolated M-3 checkout passes 36 focused and 80 full-suite tests. Unrelated controller/UI/prototype/planning work remains outside the implementation commit and is not included in the proposed file list.

**Testing:** The focused M-3 readiness command passed 36 tests with 0 failures, errors, or skips. `.\mvnw.cmd test` passed 88 tests with 0 failures, errors, or skips. No manual or visual acceptance check was performed.

**Student confirmation (9 December):** M-3 supports circle-circle, circle-square, square-circle, and square-square ordered shape pairs. SC 3.4 requires accurate contact normals for circle/polygon collisions. M-8 remains the owner of TASK-26–29 RuleConfig enablement and parameter work. A live Asana reread confirmed TASK-176 is complete; its notes were updated with this decision and the supporting test evidence.

**Student explanation (verbatim):** I changed collisions to make use of different shapes meaning different shape interaction needed different narrow phase code. Those tasks test that works as intended and fix contact data to work with ccd and time of impact.

**Broadphase design update:** Robert confirmed that `broadPhase()` should sort the supplied body list in place, consistent with D14. D22 records this decision; the 8 December caller-input-preservation behavior is superseded.

**Updated verification:** In the isolated M-3 checkout at `fd2172f` with the current source/test changes, the focused M-3 command passed 36 tests and both `package` and `test` passed 80 tests, with 0 failures, errors, or skips. The hosted PR check still refers to the previous commit and must be rerun after an authorized push.
