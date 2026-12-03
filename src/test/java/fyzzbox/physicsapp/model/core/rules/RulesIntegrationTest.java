package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.SimulationState;
import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.core.rigidbodies.CircleShape;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RulesIntegrationTest {
    private static final double COULOMBS_CONSTANT = 8.988e9;
    private static final double SURFACE_GRAVITY = 9.81;
    private static final double AIR_DENSITY = 1.0;
    private static final double CIRCLE_DRAG_COEFFICIENT = 0.47;
    private static final double RADIUS = 0.5;

    @Test
    void appliesUniformGravityElectricFieldAndDragToSameState() {
        double firstMass = 1.0;
        double secondMass = 2.0;
        double firstCharge = 1e-6;
        double secondCharge = 2e-6;
        double distance = 4.0;
        double speed = 2.0;
        Body first = body(1, firstMass, firstCharge, 0.0, new Vector2D(speed, 0.0));
        Body second = body(2, secondMass, secondCharge, distance, Vector2D.zero());
        SimulationState state = new SimulationState();
        state.getEntities().addAll(List.of(first, second));

        List<PhysicsRule> rules = List.of(
                new UniformGravityRule(SURFACE_GRAVITY),
                new ElectricFieldRule(),
                new DragRule(AIR_DENSITY));
        rules.forEach(rule -> rule.apply(state));
        first.update(1.0);
        second.update(1.0);

        double electricForce = COULOMBS_CONSTANT * firstCharge * secondCharge
                / (distance * distance);
        double dragForce = 0.5 * AIR_DENSITY * speed * speed
                * CIRCLE_DRAG_COEFFICIENT * Math.PI * RADIUS * RADIUS;
        assertEquals((-electricForce - dragForce) / firstMass,
                first.getAcceleration().x(), 1e-10);
        assertEquals(SURFACE_GRAVITY, first.getAcceleration().y(), 1e-10);
        assertEquals(electricForce / secondMass, second.getAcceleration().x(), 1e-10);
        assertEquals(SURFACE_GRAVITY, second.getAcceleration().y(), 1e-10);
    }

    private static Body body(int id, double mass, double charge, double x, Vector2D velocity) {
        return new Body(id, new CircleShape(RADIUS), new Vector2D(x, 0.0), velocity, mass, charge);
    }
}
