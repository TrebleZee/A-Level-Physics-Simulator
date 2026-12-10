package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.SimulationState;
import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.core.rigidbodies.CircleShape;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BasicRuleTest {

    @Test
    void missingCalculateThrowsUnsupportedOperationException() {
        BasicRule rule = new BasicRule() {};
        SimulationState state = stateWith(body(1, 1.0));

        assertThrows(UnsupportedOperationException.class, () -> rule.apply(state));
    }

    @Test
    void appliesCalculatedForceOnlyToDetectedBodies() {
        Body selected = body(1, 2.0);
        Body skipped = body(2, 4.0);
        SimulationState state = stateWith(selected, skipped);
        BasicRule rule = new BasicRule() {
            @Override
            public boolean detect(Body body) {
                return body == selected;
            }

            @Override
            public Vector2D calculate(Body body) {
                assertSame(selected, body);
                return new Vector2D(4.0, -2.0);
            }
        };

        rule.apply(state);
        selected.update(1.0);
        skipped.update(1.0);

        assertEquals(2.0, selected.getAcceleration().x());
        assertEquals(-1.0, selected.getAcceleration().y());
        assertEquals(0.0, skipped.getAcceleration().x());
        assertEquals(0.0, skipped.getAcceleration().y());
    }

    private static Body body(int id, double mass) {
        return new Body(id, new CircleShape(0.5), Vector2D.zero(),
                Vector2D.zero(), mass, 0.0);
    }

    private static SimulationState stateWith(Body... bodies) {
        SimulationState state = new SimulationState();
        state.getEntities().addAll(List.of(bodies));
        return state;
    }
}
