# JDK 25 Coverage Compatibility - NEA Draft

> Student-reviewed draft. Edit to reflect the student's own decisions and account.

**Date:** 28 November 2026
**Problem:** The configured JaCoCo version did not support generating a coverage report for JDK 25 class files.
**Investigation:** The earlier M-0 readiness record identified the JaCoCo report stage as the failure point.
**Fix:** Updated JaCoCo to version 0.8.16. The Surefire report plugin version was also updated to 3.5.2.
**Testing:** `.\mvnw.cmd test` — expected all tests and the JaCoCo report to complete; actual result was 14 tests passed with 0 failures or errors, and JaCoCo analyzed 39 classes; pass.
**Next step:** Keep the normal Maven test command as the verification path for future changes.

Student review placeholder: Add personal reasoning for the plugin version changes and whether this entry accurately describes the development work.
