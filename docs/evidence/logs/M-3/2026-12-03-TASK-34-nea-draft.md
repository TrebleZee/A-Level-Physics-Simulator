# TASK-34 NEA Draft — Electric Field Calculation

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 3 December 2026  
**Tested:** `ElectricFieldRule.calculate(Body, Body)` and pairwise force application.  
**Purpose:** Check Coulomb-force magnitude and direction for like and unlike charges and confirm that neutral bodies are skipped when the rule is applied.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Charges \(+1\mu C\), \(+2\mu C\), 4 m apart. | Force on the first body points away from the second with magnitude \(k(1\mu C)(2\mu C)/16\). | The test passed after correcting the calculated force direction. | Pass |
| Charges \(+1\mu C\), \(-2\mu C\), 4 m apart. | Force on the first body points toward the second with the same magnitude. | The test passed. | Pass |
| A positive body, a neutral body and a negative body in one state. | The neutral body receives no force; the charged pair receives equal and opposite forces. | Acceleration assertions passed for all three bodies. | Pass |

**Conclusion:** The focused Maven run executed 4 tests with 0 failures, errors, or skips.
