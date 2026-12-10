package fyzzbox.physicsapp.model.core.rigidbodies;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SquareShapeTest {
    @Test
    void constructor_acceptsPositiveFiniteSideLengthAndProvidesGeometry() {
        SquareShape shape = new SquareShape(4.0);

        assertEquals(Shape.ShapeType.SQUARE, shape.getShapeType());
        assertEquals(24.0, shape.getArea());
        assertEquals(2.0, shape.getHalfWidth());
        assertEquals(2.0, shape.getHalfHeight());
    }

    @Test
    void constructor_rejectsNonPositiveOrNonFiniteSideLength() {
        for (double sideLength : new double[]{0.0, -1.0, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class, () -> new SquareShape(sideLength));
        }
    }
}