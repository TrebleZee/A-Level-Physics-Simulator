package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.SimulationState;
import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.core.rigidbodies.CircleShape;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ElectricFieldRuleTest {
    private static final double COULOMBS_CONSTANT = 8.988e9;

    @Test
    void detect_onlyAcceptsPairsWhereBothBodiesAreCharged() {
        ElectricFieldRule rule = new ElectricFieldRule();
        Body positive = body(1, 1e-6, 0.0);
        Body negative = body(2, -2e-6, 4.0);
        Body neutral = body(3, 0.0, 8.0);

        assertTrue(rule.detect(positive, negative));
        assertFalse(rule.detect(positive, neutral));
        assertFalse(rule.detect(neutral, negative));
    }

    @Test
    void calculate_repelsLikeChargesAlongTheSeparationAxis() {
        Body first = body(1, 1e-6, 0.0);
        Body second = body(2, 2e-6, 4.0);

        Vector2D force = new ElectricFieldRule().calculate(first, second);

        assertEquals(-COULOMBS_CONSTANT * 1e-6 * 2e-6 / 16.0, force.x(), 1e-15);
        assertEquals(0.0, force.y(), 1e-15);
    }

    @Test
    void calculate_attractsUnlikeChargesAlongTheSeparationAxis() {
        Body first = body(1, 1e-6, 0.0);
        Body second = body(2, -2e-6, 4.0);

        Vector2D force = new ElectricFieldRule().calculate(first, second);

        assertEquals(COULOMBS_CONSTANT * 1e-6 * 2e-6 / 16.0, force.x(), 1e-15);
        assertEquals(0.0, force.y(), 1e-15);
    }

    @Test
    void apply_skipsNeutralBodiesAndAppliesEqualAndOppositeForces() {
        Body positive = body(1, 1e-6, 0.0, 1.0);
        Body neutral = body(2, 0.0, 2.0, 1.0);
        Body negative = body(3, -2e-6, 4.0, 2.0);
        SimulationState state = new SimulationState();
        state.getEntities().addAll(List.of(positive, neutral, negative));

        new ElectricFieldRule().apply(state);
        positive.update(1.0);
        neutral.update(1.0);
        negative.update(1.0);

        assertEquals(COULOMBS_CONSTANT * 2e-12 / 16.0,
                positive.getAcceleration().x(), 1e-15);
        assertEquals(0.0, neutral.getAcceleration().x(), 0.0);
        assertEquals(-COULOMBS_CONSTANT * 2e-12 / 16.0 / 2.0,
                negative.getAcceleration().x(), 1e-15);
    }

    private static Body body(int id, double charge, double x) {
        return body(id, charge, x, 1.0);
    }

    private static Body body(int id, double charge, double x, double mass) {
        return new Body(id, new CircleShape(0.5), new Vector2D(x, 0.0),
                Vector2D.zero(), mass, charge);
    }
}
