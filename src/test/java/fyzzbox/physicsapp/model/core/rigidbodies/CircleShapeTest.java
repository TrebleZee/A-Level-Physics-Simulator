package fyzzbox.physicsapp.model.core.rigidbodies;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CircleShapeTest {
    @Test
    void constructor_acceptsPositiveFiniteRadiusAndProvidesGeometry() {
        CircleShape shape = new CircleShape(2.0);

        assertEquals(2.0, shape.getRadius());
        assertEquals(Shape.ShapeType.CIRCLE, shape.getShapeType());
        assertEquals(4.0 * Math.PI, shape.getArea(), 1e-10);
        assertEquals(2.0, shape.getHalfWidth());
        assertEquals(2.0, shape.getHalfHeight());
    }

    @Test
    void constructor_rejectsNonPositiveOrNonFiniteRadius() {
        for (double radius : new double[]{0.0, -1.0, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class, () -> new CircleShape(radius));
        }
    }
}