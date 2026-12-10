package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;

public class ElectricFieldRule extends PairwiseRule {
    private final double COULOMBS_CONSTANT = 8.988e9;

    @Override
    public boolean detect(Body a, Body b) {
        // Only apply the electric field rule to charged bodies
        return a.getCharge() != 0 && b.getCharge() != 0;
    }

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

        double forceMagnitude = (COULOMBS_CONSTANT * a.getCharge() * b.getCharge()) / (rMag * rMag);
        return r.normalize().scale(-forceMagnitude);
    }
}
