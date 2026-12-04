package fyzzbox.physicsapp.model.core.collision;

import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;

public record ContactData(Body bodyA, Body bodyB, Vector2D normal, double penetration, double timeOfImpact) {
    public ContactData {
        if (bodyA == null || bodyB == null || normal == null) {
            throw new IllegalArgumentException("Body and normal cannot be null.");
        }
        if (normal != normal.normalize() && Math.abs(normal.magnitude() - 1.0) > 1e-6) {
            throw new IllegalArgumentException("Normal vector must be a unit vector.");
        }
        if (penetration < 0) {
            throw new IllegalArgumentException("Penetration depth cannot be negative.");
        }
        if (timeOfImpact < 0 || timeOfImpact > 1 / 30.0) {
            throw new IllegalArgumentException("Time of impact cannot be negative or exceed the time step.");
        }
    }
}
