package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.SimulationState;
import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.core.rigidbodies.CircleShape;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PairwiseRuleTest {

    @Test
    void missingCalculateThrowsUnsupportedOperationException() {
        PairwiseRule rule = new PairwiseRule() {};
        Body first = body(1, 0.0);
        Body second = body(2, 1.0);

        assertThrows(UnsupportedOperationException.class,
                () -> rule.apply(stateWith(first, second)));
    }

    @Test
    void appliesEqualAndOppositeForcesForEachUnorderedPair() {
        Body first = body(1, 0.0);
        Body second = body(2, 1.0);
        Body third = body(3, 3.0);
        PairwiseRule rule = new PairwiseRule() {
            @Override
            public Vector2D calculate(Body a, Body b) {
                return new Vector2D(
                        b.getPosition().x() - a.getPosition().x(), 0.0);
            }
        };

        rule.apply(stateWith(first, second, third));
        first.update(1.0);
        second.update(1.0);
        third.update(1.0);

        assertEquals(4.0, first.getAcceleration().x());
        assertEquals(1.0, second.getAcceleration().x());
        assertEquals(-5.0, third.getAcceleration().x());
        assertEquals(0.0, first.getAcceleration().y());
        assertEquals(0.0, second.getAcceleration().y());
        assertEquals(0.0, third.getAcceleration().y());
    }

    @Test
    void doesNotCalculateOrApplyForRejectedPairs() {
        Body first = body(1, 0.0);
        Body second = body(2, 1.0);
        Body third = body(3, 3.0);
        PairwiseRule rule = new PairwiseRule() {
            @Override
            public boolean detect(Body a, Body b) {
                return a != first || b != third;
            }

            @Override
            public Vector2D calculate(Body a, Body b) {
                return new Vector2D(
                        b.getPosition().x() - a.getPosition().x(), 0.0);
            }
        };

        rule.apply(stateWith(first, second, third));
        first.update(1.0);
        second.update(1.0);
        third.update(1.0);

        assertEquals(1.0, first.getAcceleration().x());
        assertEquals(1.0, second.getAcceleration().x());
        assertEquals(-2.0, third.getAcceleration().x());
    }

    private static Body body(int id, double x) {
        return new Body(id, new CircleShape(0.5), new Vector2D(x, 0.0),
                Vector2D.zero(), 1.0, 0.0);
    }

    private static SimulationState stateWith(Body... bodies) {
        SimulationState state = new SimulationState();
        state.getEntities().addAll(List.of(bodies));
        return state;
    }
}
