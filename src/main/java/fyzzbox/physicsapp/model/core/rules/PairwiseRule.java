package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.SimulationState;
import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;

public abstract class PairwiseRule implements PhysicsRule {

    public boolean detect(Body a, Body b) {
        return true;
    }

    public Vector2D calculate(Body a, Body b) {
        throw new UnsupportedOperationException("PairwiseRule subclasses must implement calculate(Body, Body)");
    }

    @Override
    public void apply(SimulationState state) {
        var bodies = state.getEntities();
        for (int i = 0; i < bodies.size(); i++) {
            Body a = bodies.get(i);
            for (int j = i + 1; j < bodies.size(); j++) {
                Body b = bodies.get(j);
                if (!detect(a, b)) {
                    continue;
                }
                Vector2D force = calculate(a, b);
                a.applyForce(force);
                b.applyForce(force.negate());
            }
        }
    }

}
