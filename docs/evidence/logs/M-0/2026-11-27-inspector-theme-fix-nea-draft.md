**Date:** 2026-11-27
**Problem:** The Object Inspector used a shared `ScrollPane` but the dark and light theme stylesheets did not explicitly style the control or its viewport, leaving the backing area vulnerable to the default white background in dark mode.
**Fix:** Added `.inspector-scroll-pane` and `.inspector-scroll-pane .viewport` rules to both theme stylesheets so the control and viewport match the theme's inspector panel.
**Testing:** JDK 25 compile passed. `SceneManagerTest` passed 11 tests, and the full suite passed 14 tests with `jacoco.skip=true`. The default JaCoCo report remains incompatible with JDK 25 class files. The user completed a manual visual recheck and confirmed the Object Inspector backing issue is fixed.
**Next step:** Complete the remaining M-0 housekeeping and reconcile backlog/tracker status against the verified evidence.

Student review placeholder: Add personal reasoning about how the shared FXML include and theme stylesheet inheritance led to the defect.
