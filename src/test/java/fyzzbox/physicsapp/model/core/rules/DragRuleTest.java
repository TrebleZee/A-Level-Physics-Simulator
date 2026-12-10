package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.core.rigidbodies.CircleShape;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DragRuleTest {

    @Test
    void calculate_usesDynamicPressureAndOpposesVelocity() {
        Body body = new Body(1, new CircleShape(1.0), Vector2D.zero(),
                new Vector2D(2.0, 0.0), 1.0, 0.0);

        Vector2D drag = new DragRule(1.0).calculate(body);

        assertEquals(-0.5 * 1.0 * 4.0 * 0.47 * Math.PI, drag.x(), 1e-10);
        assertEquals(0.0, drag.y(), 1e-10);
    }

    @Test
    void calculate_returnsZeroForStationaryBody() {
        Body body = new Body(1, new CircleShape(1.0), Vector2D.zero(),
                Vector2D.zero(), 1.0, 0.0);

        Vector2D drag = new DragRule(1.0).calculate(body);

        assertEquals(0.0, drag.x());
        assertEquals(0.0, drag.y());
    }
}
