# M-3 Readiness Plan — PhysicsRule + CollisionDetector

**Assessment date:** 9 December 2026

**Decision:** **Locally prepared, but not yet PR-ready.** The M-3-only changes pass the focused and full test suites, the confirmed student decisions are recorded, and all 20 M-3 Asana subtasks are complete. However, the changes are uncommitted, PR #11's hosted check is still red on its previous commit, and its body still reports stale totals (21 focused / 86 full). A fresh hosted CI result and PR-body refresh require authorization to update the existing draft. The M-3 parent remains open pending PR and student-log clearance.

## Follow-up after student decisions and isolated verification — 9 December 2026

- Robert confirmed all four ordered circle/square narrowphase pairs, the SC 3.4 circle/polygon contact-normal requirement, and that RuleConfig enablement/parameter tasks TASK-26–29 remain with M-8. A live Asana reread confirmed all 20 subtasks under the M-3 parent are complete, including TASK-176; TASK-176's notes were updated with the confirmed design and evidence.
- Robert's explanation for TASK-183–186 is recorded verbatim in `docs/evidence/logs/M-3/2026-12-08-TASK-186-nea-draft.md`. The active draft now records the shape, normal, and M-8 decisions instead of leaving them as unanswered prompts.
- Robert confirmed the D14 behavior: `CollisionDetector.broadPhase()` sorts the supplied list in place. The new `broadPhase_sortsCallerListInPlace` test failed before the production change and passed afterward. The previous caller-preservation behavior is superseded and documented as such; dated 8 December evidence remains historical.
- The M-3 branch's committed `SimulationState` dependency on uncommitted M-8 `RuleConfig` APIs was removed in the isolated checkout. From `tmp/m3-readiness-check` at `fd2172f` plus current source/test changes, package passed 80 tests, the focused M-3 command passed 36 tests, and `test` passed 80 tests (0 failures, errors, or skips).
- **Still blocking:** no code or documentation changes have been committed/pushed; hosted PR #11 CI is still red at the old SHA; a fresh hosted CI check has not run on the isolated fixes; and PR #11's body still has obsolete test totals and needs refresh. The final intended file list requires Robert's separate commit/push/PR-body confirmations. The M-3 parent remains incomplete pending PR and student-log clearance. Do not mark the milestone ready until these are resolved.

## Historical fresh assessment at start — 9 December 2026 (superseded by follow-up above)

### Scope and evidence

- Scope: branch `m3/rules-and-detection`, `HEAD` `fd2172ffd3d04b6d113300a4da4dfdbbbba0c6dd`, equal to `origin/m3/rules-and-detection`; base/merge-base `master` `990b1de0cd9edb63314560c9767dd10da66a58e0`. The branch is 17 commits ahead, 0 behind; `master...HEAD` changes 53 files (+2,531/-76). At review start, the worktree had 14 modified tracked files and six untracked paths, with nothing staged. These pre-existing changes concern UI/controller, RuleConfig/M-8, prototype, planning, and test/artifact work; they remain untouched and outside the committed range.
- Sources reviewed: `.claude/CLAUDE.md`, `.github/copilot-instructions.md`, `.agents/skills/nea-commit/SKILL.md`, `.agents/skills/code-review/SKILL.md`, backlog v1 and v6, `design-state.md`, this plan, TASK-183–186 evidence, collision implementation/tests, and PR #11/CI.
- The committed fixes cover all four ordered circle/square narrowphase combinations; `CollisionDetectorTest` checks the square/circle normal within 0.01 radians. `broadPhase` sorts a private copy and the test checks unchanged caller order with an unmodifiable list. `ContactData` enforces `MAX_TIME_OF_IMPACT = 1/60 s`; generated contacts clamp to that limit.
- PR #11 (`https://github.com/TrebleZee/A-Level-Physics-Simulator/pull/11`) remains open as a draft with no hosted reviews. Its latest `build` check (run `48287751842`, 9 Dec) failed in `mvn -B package --no-transfer-progress`: committed `SimulationState.java:17,40–41` references `RuleConfig.defaults()`, `RuleConfig.RuleType`, and `getType()`, but committed `RuleConfig.java` is empty. The uncommitted worktree RuleConfig supplies those symbols, so local test success is not branch-only evidence.
- Executed against the current worktree: `.\mvnw.cmd '-Dtest=CollisionDetectorTest,ContactDataTest,PhysicsRuleTest,BasicRuleTest,PairwiseRuleTest,RulesIntegrationTest,UniformGravityRuleTest,NewtonianGravityRuleTest,ElectricFieldRuleTest,DragRuleTest' 'test'` — 36 tests, 0 failures/errors/skips, `BUILD SUCCESS`; `.\mvnw.cmd 'test'` — 88 tests, 0 failures/errors/skips, `BUILD SUCCESS`. Both include uncommitted changes and do not supersede the failing PR check.
- Planning is inconsistent with live task status: backlog v6 marks TASK-176 complete and design-state D20/Q15 records the shape scope as resolved, but the live Asana task (`1221139246332329`) is `completed: false`, has no comments, and still asks to confirm the supported shape pairs. Asana premium search is unavailable; direct read by the backlog GID succeeded.
- TASK-186 is labeled “Student-reviewed draft” and records D20/D21, Q14/Q15, and TASK-183–186 status claims, but its final line asks the student to record why the statuses are supported and confirm M-8 ownership of TASK-26–29. This is a prompt, not evidence that Robert confirmed those decisions. The draft and other student-authored evidence files were not edited.

### Blockers and ordered closure actions

1. **Make the committed M-3 branch build without unrelated M-8 work.** M-8 owns RuleConfig enablement/parameter tasks TASK-26–29 (D19), but PR `HEAD` requires APIs that exist only in the uncommitted RuleConfig edit. Keep the M-8 work out of M-3 unless Robert explicitly changes scope; make the M-3 branch independent of the deferred API or obtain and document an approved scope change. **Verify:** from the exact proposed PR commit tree, run `mvn -B package --no-transfer-progress`, the focused M-3 test command above, and `.\mvnw.cmd 'test'`; require success on that tree and a green PR CI check.
2. **Obtain and record the student’s actual design/status confirmation.** TASK-176’s Asana notes require confirmation of the supported shape pairs because Algorithm 4 is circle-based while SC 3.4 requires circle/polygon normals. TASK-186 currently asks for, but does not contain, Robert’s reasoning or confirmation. **Action:** Robert records his own approved shape matrix/normal interpretation and confirms whether TASK-26–29 remain with M-8; do not infer consent from the draft label or fill in student reasoning. **Verify:** TASK-186 contains an explicit student-authored decision rather than a question/prompt, with matching tests and planning references.
3. **Reconcile live status and planning only after confirmation.** Backlog v6 `[x]`/design-state D20 conflict with live Asana TASK-176 `completed: false`. **Action:** after action 2, reconcile the Asana task and local backlog/design-state to the confirmed scope and actual code/test evidence; leave any unconfirmed status open. **Verify:** reread the live task and the committed planning record; confirm both agree and that M-8 tasks remain assigned to M-8.
4. **Re-review exact PR scope after closure.** Preserve all existing worktree changes; do not stage or commit during this assessment. **Verify:** inspect `git status --short --branch`, `git diff --cached --stat`, and `master...HEAD`; confirm the proposed PR includes only explicitly intended M-3 files and is independently buildable before reconsidering readiness.

### Non-blocking follow-ups

- The T-05 narrowphase-call count is inferred from candidate count for the current one-dispatch-per-candidate loop rather than independently instrumented; preserve the caveat if that implementation changes. No manual/visual acceptance check was performed.
- Local Maven emitted Jansi/restricted-access and `Unsafe` warnings, plus JavaFX/FXML version warnings; tests still passed. PR #11 has no hosted reviews yet. These do not resolve or replace the blockers above.

### Re-assessment gate

Re-review the exact M-3 diff after actions 1–4, rerun the stated checks against the exact PR tree, confirm TASK-176 and the student decision in source records, and verify final PR scope. Do not mark the milestone ready, run milestone-completion logging, or create another PR until every blocker has current evidence.

## Historical closure verification — 8 December 2026 (superseded)

1. TASK-176 is reconciled to D20/D21: all four ordered circle/square narrowphase pairs are represented, and the square/circle test verifies the normal within 0.01 radians.
2. broadPhase now sorts a private copy; caller order is preserved and unmodifiable input is accepted.
3. ContactData defines `MAX_TIME_OF_IMPACT = 1/60 s`; generated circle/square/swept contacts and wall contacts clamp to that bound.
4. Backlog v6 marks M-3 implementation and the four closure fix tasks complete; the design state records D20/D21 and resolves Q14/Q15.

The focused M-3 readiness command passed 36 tests. The full Maven suite passed 88 tests. No manual/visual acceptance check was performed.

## Historical fresh assessment — 8 December 2026 (superseded)

### Scope and evidence

- Branch `m3/rules-and-detection` is at `1545c816ce64802f3f87be30fa746b50e65e4b4e`, equal to `origin/m3/rules-and-detection`. `master` and the merge base are `990b1de0cd9edb63314560c9767dd10da66a58e0`; `master...HEAD` is 15 commits ahead, 0 behind, with 48 files changed (+2,117/-76). The committed diff is M-3 implementation/tests/evidence/planning; unrelated work is outside that range.
- At review start, the worktree had 15 modified tracked paths, six untracked paths, and no staged files. Existing changes include UI/controller/settings, RuleConfig, World/Environment, legacy prototype, planning and tests/artifacts; none were staged, reverted, or edited. The current worktree `design-state.md` update is uncommitted and therefore absent from the committed PR range.
- Reviewed `docs/planning/backlog-v1.md`, `backlog-v5.md`, current `design-state.md`, M-3 evidence and code/tests, `.claude/CLAUDE.md`, `.github/copilot-instructions.md`, `.agents/skills/nea-commit/SKILL.md`, and the `code-review` skill.
- Task records disagree: backlog v5 leaves TASK-38–43 and TASK-175–176 open, while marking local TASK-177–182 complete. Asana search shows the M-3 parent and verification-plan task incomplete; individual TASK-38–43 and TASK-175 are complete, but TASK-176 is incomplete. Asana parent notes retain stale scope statements, including RuleConfig tasks now moved to M-8. Worktree D20 claims Q14/Q15 resolved, but that planning change is uncommitted and TASK-176 remains open.
- Current T-05 test uses 20 dispersed bodies, produces zero candidates, calls `narrowPhase()` on the empty candidate list, and asserts zero per-pair checks (`CollisionDetectorTest.java:70–89`). The production loop processes each candidate once, so the zero result follows for this implementation; its count is derived from candidate size rather than instrumented. The old TASK-39 evidence draft still describes the pre-integration state.
- Checks run: `.\mvnw.cmd '-Dtest=CollisionDetectorTest,ContactDataTest,PhysicsRuleTest,BasicRuleTest,PairwiseRuleTest,RulesIntegrationTest,UniformGravityRuleTest,NewtonianGravityRuleTest,ElectricFieldRuleTest,DragRuleTest' 'test'` — 34 tests, 0 failures/errors/skips, `BUILD SUCCESS`; `.\mvnw.cmd 'test'` — 86 tests, 0 failures/errors/skips, `BUILD SUCCESS`. Both ran against the current worktree; the full run is not an isolated test of `master...HEAD`. No manual/visual acceptance check was performed. JaCoCo analyzed 51 classes without the previously reported mismatch in these runs; no coverage claim is made.

### Blockers and ordered closure actions

1. **Resolve TASK-176 and verify the approved shape matrix.** TASK-176 requires reconciling circle-based Algorithm 4 with SC 3.4 contact-normal coverage. The worktree D20 says all four ordered circle/square pairs are supported, but TASK-176 is open in Asana/backlog and the committed planning record lacks D20. The detector dispatches four ordered pairs (`CollisionDetector.java:45–50`), but tests cover circle/circle, circle/square, and square/square only; no square/circle narrowphase test exists (`CollisionDetectorTest.java:122–196`). Confirm the approved scope against the NEA, test every claimed pair and normal orientation (including SC 3.4’s `<= 0.01 rad` requirement), then reconcile TASK-176 and the parent/task notes.
2. **Medium review finding — preserve broadphase input (confidence 9).** `CollisionDetector.java:16` sorts the caller’s list in place, contrary to TASK-38’s Asana specification to sort a copy; `CollisionDetectorTest.java:46–54` codifies the mutation. This reorders caller-owned simulation state and throws for an unmodifiable list; sort a copy and test unchanged caller order plus unmodifiable-list input, then rerun focused collision tests.
3. **Medium review finding — align ContactData TOI bound (confidence 9).** TASK-41 requires CCD `timeOfImpact` within `[0, dt]`; design-state D5 sets `dt = 1/60 s`, but `ContactData.java:21–22` accepts through `1/30 s`, so `0.02 s` is accepted. Align the bound with the documented step (or make the bound explicit in the API), test the valid maximum and rejection above `1/60 s`, and confirm generated contacts comply.
4. **Reconcile planning/task-status evidence.** Local TASK-181 is marked complete while backlog v5, Asana child/parent records, and the uncommitted D20 decision conflict. After resolving the technical/design items, reconcile the local backlog/design-state and current Asana statuses to actual evidence; keep M-8 RuleConfig tasks out of M-3. Recheck `git status --short --branch` and `master...HEAD` to ensure any PR scope excludes all unrelated worktree changes.

### Non-blocking follow-ups

- The T-05 count is derived from the candidate count, which is exact for the current one-dispatch-per-candidate loop; consider instrumentation or a recorded result if that implementation relationship changes.
- Do not use the 4 December TASK-39 draft as evidence for the newer T-05 test; update evidence only in the authorized milestone workflow. No historical log was edited here.
- Maven emitted Java/Jansi/Unsafe and JavaFX/FXML compatibility warnings, but tests passed. SC 10.1–10.7 remain an unplanned project-level follow-up, not an M-3 blocker.

### Re-assessment gate

Review the exact M-3 diff after actions 1–4, rerun the focused command and `.\mvnw.cmd 'test'`, reconcile the task/design evidence, and confirm the final PR boundary. Do not create the M-3 PR or completion NEA log until each blocker is closed with evidence.

## Historical prior assessment — superseded by the fresh assessment above

The following section is retained as a historical snapshot only. Its branch hash, task/status conclusions, and blocker list are not the current review.

## Closure assessment — 8 December 2026

**Code-ready decision:** the M-3 technical blockers identified in this plan have been resolved or made verifiable:
- ElectricFieldRule behavior is confirmed as pairwise Coulomb forces; calculate() hooks remain public; circle, square, and mixed shape-pair coverage is required and implemented.
- BasicRule and PairwiseRule now throw UnsupportedOperationException when calculate() is not implemented.
- ContactData rejects NaN and infinite penetration/time-of-impact values.
- A deterministic 20-body dispersed T-05-style collision test records zero candidate pairs and zero narrowphase calls.
- Focused M-3 tests: 21 run, 0 failures.
- Full Maven suite: 86 run, 0 failures.

**PR boundary:** the M-3 commit range is `master...HEAD` (45 committed files). Unrelated uncommitted UI/controller/prototype/planning work remains outside the M-3 PR scope. The readiness fixes are uncommitted and require normal commit confirmation before PR preparation.

## Scope and evidence reviewed

- Current branch: `m3/rules-and-detection`, `HEAD` `6c9e642`.
- Comparison base: `master` at `990b1de`; the branch contains 14 commits and its committed range changes 45 files (+1,662/-76).
- Planning: `docs/planning/backlog-v4.md` and `docs/planning/design-state.md`; repository instructions: `.claude/CLAUDE.md`, `.github/copilot-instructions.md`, and `.agents/skills/nea-commit/SKILL.md`; review procedure: `.agents/skills/code-review/SKILL.md`.
- M-3 code/tests and existing drafts under `docs/evidence/logs/M-3/`, including the collision-detector implementation and TASK-38–43/175 entries.
- At review start, the worktree had 15 modified tracked files and six untracked paths: `.awb/`, `dependency-reduced-pom.xml`, an NEA backup, an M-2 readiness plan, controller tests, and `RuleConfigTest`. These worktree changes are additional to the committed range; none were staged, edited, or otherwise changed during this assessment. The readiness plan is the only file created for this assessment. The modified paths include unrelated controller/settings/UI, RuleConfig, legacy prototype, and planning work.
- Executed `.\mvnw.cmd 'test'` from the repository root: 78 tests, 0 failures, 0 errors, 0 skipped; `BUILD SUCCESS`. This was run against the current worktree, so it is not isolated evidence for only the committed M-3 range. No manual/visual acceptance check was performed. The design-state records a JaCoCo execution-data/class mismatch on an earlier run; no coverage conclusion is drawn here. Live Asana status was not available for this assessment.

The backlog still marks TASK-38–43 and TASK-175–176 open. Meanwhile, the design-state implementation note dated 3 December still says `CollisionDetector` is a stub and `ContactData` is empty, contradicted by the current branch and later M-3 drafts. Treat those statuses/notes as unresolved evidence, not proof either way.

## Blockers and ordered closure actions

### 1. Resolve the M-3 requirement/design gates

**Unmet/unverified criteria:** TASK-176 and design-state Q15 (reconcile circle-based Algorithm 4 with SC 3.4's circle/polygon contact-normal requirement); SC 4.4 / TASK-32 and TASK-34 rule equivalence; design-state Q14 on `BasicRule`/`PairwiseRule.calculate()` visibility.

**Evidence:** The design-state retains Q14/Q15 as open. Its ElectricFieldRule note says the implemented rule uses pairwise Coulomb forces between charged bodies, whereas the earlier task/NEA description uses `qE` and a field model, and explicitly calls for student review before claiming equivalence. The current collision test covers one circle/square corner-normal case; it does not itself settle the remaining shape-coverage question.

**Actions:** Robert must confirm the intended electric-field behavior and the required shape/API scope against the authoritative NEA and project decisions. Then implement the agreed behavior if needed, add tests for the agreed cases, and record the decisions; do not silently infer that the present implementations are equivalent.

**Re-assessment verification:** Review the confirmed requirement/design decision, matching implementation and tests; verify TASK-176/Q14/Q15 are resolved in the applicable planning/evidence records. For ElectricFieldRule, verify tests exercise the agreed `qE` or pairwise-Coulomb behavior, including the expected force direction and magnitude for the confirmed model.

### 2. Fix template failure behavior and ContactData numeric invariants

**Unmet criterion:** TASK-25's reusable rule-template contract and TASK-41's ContactData field invariants are not safely enforced for invalid/default values.

**Review findings:**

- **Medium — `BasicRule.java:13–15` and `PairwiseRule.java:13–15`:** both default `calculate()` methods return `null`; their `apply()` methods pass that value to `Body.applyForce()`, which rejects null. A concrete subclass that omits a calculation therefore fails at runtime instead of being forced to provide one or failing clearly at the template boundary. Existing template tests use subclasses that override `calculate()`.
- **Medium — `ContactData.java:11–18`:** the normal-magnitude, penetration, and time-of-impact comparisons do not reject `NaN` (comparisons with `NaN` are false), so invalid contact data can pass constructor validation. There are no tests showing rejection of non-finite fields.

**Actions:** Make the template calculation contract fail-fast (for example, require an implementation or throw an explicit unsupported-operation exception) and add a test for the missing-calculation path. Explicitly reject non-finite normal components/magnitude, penetration, and time of impact; add constructor tests for `NaN` and infinities and retain the existing valid-value cases.

**Re-assessment verification:** Run the focused rule-template and ContactData tests, then the full Maven test suite. Confirm invalid values are rejected and all valid collision contacts still construct successfully.

### 3. Produce direct evidence for the broadphase performance criterion

**Unverified criterion:** TASK-39 and the T-05 evidence described in `design-state.md` require a 20-body scenario with fewer than 190 narrowphase calls and recorded candidate/call counts.

**Evidence:** `CollisionDetectorTest.broadPhase_reducesCandidatesBelowAllPairsForTwentyBodies()` asserts 19 broadphase candidates against the 190 all-pairs maximum, but does not invoke or count narrowphase operations or record the T-05 call count. Existing TASK-39/TASK-175 drafts are useful context, not a substitute for the missing direct measurement.

**Actions:** Add or run a deterministic 20-body T-05-style check that records broadphase candidates and actual narrowphase processing/calls, including the specified dispersed arrangement; retain candidate-completeness coverage including inclusive AABB touches.

**Re-assessment verification:** The test/evidence must show the exact 20-body setup, measured candidate and narrowphase counts, the `<190` result, and a passing test output. Re-run `CollisionDetectorTest` and the full suite.

### 4. Reconcile task status and implementation notes

**Unmet evidence requirement:** The local planning record does not accurately describe the current branch, and collision tasks remain marked open despite committed implementations and later test drafts.

**Actions:** After resolving the technical/design gates, verify task status against the maintainer's current source of truth (including Asana, if available). Then reconcile the M-3 checklist and dated design-state implementation note with the reviewed code, tests, and remaining gaps. Do not mark tasks complete solely because a commit message says “Closes” or a draft reports a pass.

**Re-assessment verification:** Compare the updated task statuses and design-state statements with the exact branch diff and captured test results; ensure remaining gaps are explicitly listed and no stale “stub/empty” claims remain.

### 5. Keep unrelated work out of the M-3 PR

**PR-scope blocker:** The current worktree contains unrelated uncommitted controller/settings/UI, RuleConfig, legacy-prototype, planning, and untracked test/artifact changes. Existing work must be preserved; no files were staged or reverted for this assessment.

**Actions:** Keep these changes untouched and separate from M-3. Before any PR preparation, confirm the exact intended PR source/range and named files; isolate unrelated work in its proper branch/worktree or leave it uncommitted. Do not stage or commit as part of this assessment.

**Re-assessment verification:** Capture `git status --short --branch`, `git diff --stat`, and the exact `master...HEAD` diff; confirm the proposed PR contains only the reviewed M-3 commits/files and no unrelated uncommitted changes.

## Non-blocking follow-ups

- The full test suite passed, but this does not establish completion of uncovered requirements or design decisions.
- The repository planning notes flag the earlier JaCoCo execution-data/class mismatch; investigate it before using coverage percentages as evidence. This review makes no coverage claim.
- The backlog separately records unmapped SC 10.1–10.7 tiered-interface criteria; confirm their milestone owner during planning, but they are not treated as an M-3 blocker here.

## Re-assessment gate

Re-review the exact M-3 diff after the design decisions and code findings are resolved, reconcile planning/evidence, and run the focused collision/rule tests plus `.\mvnw.cmd 'test'`. Confirm the final worktree/PR scope explicitly. Until those checks are supported by evidence, do not claim M-3 ready, create a milestone PR, or draft a milestone-completion NEA log.