package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.SimulationState;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.core.Vector2D;

public interface PhysicsRule {
    boolean detect(Body b);

    Vector2D calculate(Body b);

    default void apply(SimulationState state) {
        for (Body b : state.getEntities()) {
            if (detect(b)) {
                Vector2D force = calculate(b);
                b.applyForce(force);
            }
        }
    };
}
