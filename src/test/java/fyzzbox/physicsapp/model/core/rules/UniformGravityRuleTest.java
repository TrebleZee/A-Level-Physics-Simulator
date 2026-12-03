package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.SimulationState;
import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.core.rigidbodies.CircleShape;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UniformGravityRuleTest {
    @Test
    void calculate_returnsMassTimesSurfaceGravityDownward() {
        Body body = body(1, 3.0);

        Vector2D force = new UniformGravityRule(9.81).calculate(body);

        assertEquals(0.0, force.x());
        assertEquals(29.43, force.y(), 1e-10);
    }

    @Test
    void apply_givesEveryBodyTheSameGravitationalAcceleration() {
        Body first = body(1, 2.0);
        Body second = body(2, 5.0);
        SimulationState state = new SimulationState();
        state.getEntities().addAll(List.of(first, second));

        new UniformGravityRule(9.81).apply(state);
        first.update(1.0);
        second.update(1.0);

        assertEquals(9.81, first.getAcceleration().y(), 1e-10);
        assertEquals(9.81, second.getAcceleration().y(), 1e-10);
    }

    private static Body body(int id, double mass) {
        return new Body(id, new CircleShape(0.5), Vector2D.zero(),
                Vector2D.zero(), mass, 0.0);
    }
}
