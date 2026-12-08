package fyzzbox.physicsapp.model.core.collision;

import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.core.rigidbodies.CircleShape;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ContactDataTest {
    private final Body bodyA = body(1);
    private final Body bodyB = body(2);

    @Test
    void constructsWithFiniteValidValues() {
        assertDoesNotThrow(() -> new ContactData(
                bodyA, bodyB, new Vector2D(1, 0), 0.25,
                ContactData.MAX_TIME_OF_IMPACT));
    }

    @Test
    void rejectsTimeOfImpactAboveFixedTimestep() {
        assertThrows(IllegalArgumentException.class,
                () -> new ContactData(bodyA, bodyB, new Vector2D(1, 0),
                        0.25, ContactData.MAX_TIME_OF_IMPACT + 1e-6));
    }

    @Test
    void rejectsNaNPenetration() {
        assertThrows(IllegalArgumentException.class,
                () -> new ContactData(bodyA, bodyB, new Vector2D(1, 0),
                        Double.NaN, 0.01));
    }

    @Test
    void rejectsInfinitePenetration() {
        assertThrows(IllegalArgumentException.class,
                () -> new ContactData(bodyA, bodyB, new Vector2D(1, 0),
                        Double.POSITIVE_INFINITY, 0.01));
    }

    @Test
    void rejectsNaTtimeOfImpact() {
        assertThrows(IllegalArgumentException.class,
                () -> new ContactData(bodyA, bodyB, new Vector2D(1, 0),
                        0.25, Double.NaN));
    }

    @Test
    void rejectsInfiniteTimeOfImpact() {
        assertThrows(IllegalArgumentException.class,
                () -> new ContactData(bodyA, bodyB, new Vector2D(1, 0),
                        0.25, Double.POSITIVE_INFINITY));
    }

    private static Body body(int id) {
        return new Body(id, new CircleShape(1), Vector2D.zero(),
                Vector2D.zero(), 1, 0);
    }
}
