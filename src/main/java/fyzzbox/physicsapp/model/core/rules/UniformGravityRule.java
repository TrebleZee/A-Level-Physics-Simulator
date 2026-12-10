package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.SimulationState;
import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;

public final class UniformGravityRule extends BasicRule {
    private final double surfaceGravity;

    public UniformGravityRule(double surfaceGravity) {
        this.surfaceGravity = surfaceGravity;
    }

    @Override
    public Vector2D calculate(Body b) {
        // Implementation for uniform gravity calculation
        return new Vector2D(0, surfaceGravity * b.getMass());
    }
}
