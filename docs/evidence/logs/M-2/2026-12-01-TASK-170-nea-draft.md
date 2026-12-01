# TASK-170 NEA Draft — TASK-21 Quantitative Evidence

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 1 December 2026
**Development:** Updated the TASK-21 evidence draft with the fixed timestep, one-second acceptance inputs, expected result, measured position, and test outcome.
**Reasoning (student review):** [Explain why documenting the numerical result and tolerance makes the F=ma integration check verifiable.]
**Evidence:** `docs/evidence/logs/M-2/2026-11-30-TASK-21-nea-draft.md` records 60 force-reapplied ticks at `1/60 s`, the analytic expected position `4.905 m`, the measured result `4.9050000000000011 m`, and the passing ≤1% criterion from `BodyTest.update_matchesConstantAccelerationAfterOneSecondAtBaseTimeStep`.
**Next step:** Review this draft and the TASK-21 evidence, replacing the reasoning prompt with your own account before treating either as a final NEA entry.
