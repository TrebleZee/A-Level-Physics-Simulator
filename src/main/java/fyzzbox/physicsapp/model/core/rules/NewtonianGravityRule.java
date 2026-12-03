package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.SimulationState;
import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;

public final class NewtonianGravityRule extends PairwiseRule {
    private static final double BIG_G = 6.67430e-11;

    @Override
    public Vector2D calculate(Body a, Body b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Bodies must not be null.");
        }

        Vector2D r = b.getPosition().subtract(a.getPosition());
        double rMag = r.magnitude();
        if (rMag == 0) {
            return Vector2D.zero();
        }
        double minimumDistance = a.getShape().getHalfWidth() + b.getShape().getHalfWidth();
        if (rMag < minimumDistance) {
            rMag = minimumDistance;
        }

        double forceMagnitude = (BIG_G * a.getMass() * b.getMass()) / (rMag * rMag);
        return r.normalize().scale(forceMagnitude);
    }

}
