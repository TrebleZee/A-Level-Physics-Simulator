## Summary

M-1 completes immutable `Vector2D` for the physics model: finite-component construction, arithmetic, magnitude/normalisation/dot product, and full JUnit coverage. The branch also records M-1 NEA evidence drafts and planning updates.

## Classes completed

- Vector2D: immutable 2D vector arithmetic with finite-component validation.

## Tasks included

- TASK-13 - 3f80885
- TASK-14 - 08a9360
- TASK-15 - d6f9590
- TASK-16 - ee00d67

## Test evidence

`.\mvnw.cmd test` passed with 27 tests, 0 failures and 0 errors (AppPreferencesTest 3, SceneManagerTest 11, Vector2DTest 13). JaCoCo reports Vector2D at 100% line and branch coverage. See `docs/evidence/logs/M-1/2026-11-30-M-1-vector2d-dev-log-draft.md` section 3.

## Failed tests and fixes

none in history

## Design drift

- Method spelling: design state `normalise()` vs code `normalize()`.
- Extra methods in code: `negate()`, `cross()`, static `zero()` (not on the design-state method list).
- Proposed class-entry edit (needs Robert decision): update the Vector2D Methods line to match code.

## Design decisions

{{ROBERT: Add the design justifications from your NEA write-up for this milestone.}}

## Checklist for Robert before this leaves draft

- [ ] All `{{ROBERT}}` markers in the resolved milestone dev-log draft are resolved
- [ ] Screenshots inserted (N/A for M-1)
- [ ] Drift items reviewed and decisions recorded
- [ ] Self-audit section deleted

## Next milestone

M-2: Body - depends on this PR merging
