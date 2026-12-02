package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.SimulationState;
import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.core.rigidbodies.CircleShape;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PhysicsRuleTest {

    @Test
    void physicsRuleAllowsCustomStateLevelApplication() {
        Body body = body(1, 2.0, 0.0);
        PhysicsRule rule = state -> state.getEntities().get(0)
                .applyForce(new Vector2D(6.0, 0.0));

        rule.apply(stateWith(body));
        body.update(1.0);

        assertEquals(3.0, body.getAcceleration().x());
    }

    private static Body body(int id, double mass, double x) {
        return new Body(id, new CircleShape(0.5), new Vector2D(x, 0.0),
                Vector2D.zero(), mass, 0.0);
    }

    private static SimulationState stateWith(Body... bodies) {
        SimulationState state = new SimulationState();
        state.getEntities().addAll(List.of(bodies));
        return state;
    }
}
