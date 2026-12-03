# TASK-37 NEA Development Log Draft

**Student review required:** confirm or replace the reasoning before using this in the NEA.

**Date:** 3 December 2026  
**Tested:** `RulesIntegrationTest.appliesUniformGravityElectricFieldAndDragToSameState`.
**Purpose:** Check that three compatible physics rules can apply forces to the same simulation state without one rule overwriting another. Uniform gravity and Newtonian gravity are not combined because they both model gravity.

| Input / setup | Expected result | Actual result | Outcome |
| --- | --- | --- | --- |
| Two charged circle bodies; apply `UniformGravityRule`, `ElectricFieldRule`, and `DragRule` to the state before updating either body. The first body has mass 1 kg, charge 1 μC, and velocity (2, 0) m/s; the second has mass 2 kg, charge 2 μC, and is 4 m to the right. | First acceleration: approximately (-0.739398, 9.81) m/s². Second acceleration: approximately (0.00056175, 9.81) m/s². Electric forces should be equal and opposite; drag should oppose the first body's motion; uniform gravity should act downward on both. | The focused Maven run reported 1 test, 0 failures, and 0 errors. All combined-acceleration assertions passed. | Pass |

**Conclusion:** The test confirms that uniform gravity, electric force, and drag accumulate on the same bodies when applied sequentially. It deliberately avoids combining two gravity models. Student reasoning for selecting this test scenario: **[review and add personal reasoning]**.
