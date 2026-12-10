package fyzzbox.physicsapp.model.core.collision;

import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;

public record ContactData(Body bodyA, Body bodyB, Vector2D normal, double penetration, double timeOfImpact) {
    public static final double MAX_TIME_OF_IMPACT = 1.0 / 60.0;

    public ContactData {
        if (bodyA == null || normal == null) {
            throw new IllegalArgumentException("BodyA and normal cannot be null.");
        }
        if (!Double.isFinite(normal.x()) || !Double.isFinite(normal.y())) {
            throw new IllegalArgumentException("Normal vector components must be finite.");
        }
        if (!Double.isFinite(normal.magnitude())
                || Math.abs(normal.magnitude() - 1.0) > 1e-6) {
            throw new IllegalArgumentException("Normal vector must be a unit vector.");
        }
        if (!Double.isFinite(penetration) || penetration < 0) {
            throw new IllegalArgumentException("Penetration depth must be finite and cannot be negative.");
        }
        if (!Double.isFinite(timeOfImpact) || timeOfImpact < 0
                || timeOfImpact > MAX_TIME_OF_IMPACT) {
            throw new IllegalArgumentException("Time of impact cannot be negative or exceed the time step.");
        }
    }
}
