package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.SimulationState;
import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;

public abstract class BasicRule implements PhysicsRule {

    public boolean detect(Body a) {
        return true;
    }

    public Vector2D calculate(Body a) {
        throw new UnsupportedOperationException("BasicRule subclasses must implement calculate(Body)");
    }

    @Override
    public void apply(SimulationState state) {
        for (Body body : state.getEntities()) {
            if (!detect(body)) {
                continue;
            }
            Vector2D force = calculate(body);
            body.applyForce(force);
        }
    }
}
