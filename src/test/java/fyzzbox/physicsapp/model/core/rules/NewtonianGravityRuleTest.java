package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.SimulationState;
import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.core.rigidbodies.CircleShape;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NewtonianGravityRuleTest {
    private static final double BIG_G = 6.67430e-11;

    @Test
    void calculate_usesMassesAndInverseSquareDistance() {
        Body first = body(1, 2.0, 0.0);
        Body second = body(2, 3.0, 4.0);

        Vector2D force = new NewtonianGravityRule().calculate(first, second);

        assertEquals(BIG_G * 2.0 * 3.0 / 16.0, force.x(), 1e-20);
        assertEquals(0.0, force.y(), 1e-20);
    }

    @Test
    void apply_attractsEachBodyWithEqualAndOppositeForces() {
        Body first = body(1, 2.0, 0.0);
        Body second = body(2, 3.0, 4.0);
        SimulationState state = new SimulationState();
        state.getEntities().addAll(List.of(first, second));

        new NewtonianGravityRule().apply(state);
        first.update(1.0);
        second.update(1.0);

        assertEquals(BIG_G * 3.0 / 16.0, first.getAcceleration().x(), 1e-20);
        assertEquals(-BIG_G * 2.0 / 16.0, second.getAcceleration().x(), 1e-20);
    }

    @Test
    void calculate_returnsZeroForCoincidentBodies() {
        Body first = body(1, 2.0, 0.0);
        Body second = body(2, 3.0, 0.0);

        Vector2D force = new NewtonianGravityRule().calculate(first, second);

        assertEquals(0.0, force.x());
        assertEquals(0.0, force.y());
    }

    private static Body body(int id, double mass, double x) {
        return new Body(id, new CircleShape(0.5), new Vector2D(x, 0.0),
                Vector2D.zero(), mass, 0.0);
    }
}
