package fyzzbox.physicsapp.model.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Vector2DTest {

    @Test
    void constructor_acceptsFiniteComponents() {
        Vector2D vector = new Vector2D(3.0, -4.0);

        assertEquals(3.0, vector.x());
        assertEquals(-4.0, vector.y());
    }

    @Test
    void constructor_rejectsNaNComponents() {
        assertThrows(IllegalArgumentException.class, () -> new Vector2D(Double.NaN, 1.0));
        assertThrows(IllegalArgumentException.class, () -> new Vector2D(1.0, Double.NaN));
    }

    @Test
    void constructor_rejectsInfiniteComponents() {
        assertThrows(IllegalArgumentException.class, () -> new Vector2D(Double.POSITIVE_INFINITY, 1.0));
        assertThrows(IllegalArgumentException.class, () -> new Vector2D(1.0, Double.NEGATIVE_INFINITY));
    }

    @Test
    void add_returnsComponentWiseSumWithoutChangingOperand() {
        Vector2D first = new Vector2D(1.0, 2.0);
        Vector2D second = new Vector2D(3.0, -4.0);

        Vector2D result = first.add(second);

        assertEquals(4.0, result.x());
        assertEquals(-2.0, result.y());
        assertNotSame(first, result);
        assertEquals(1.0, first.x());
        assertEquals(2.0, first.y());
    }

    @Test
    void subtract_returnsComponentWiseDifference() {
        Vector2D result = new Vector2D(5.0, 2.0).subtract(new Vector2D(3.0, -1.0));

        assertEquals(2.0, result.x());
        assertEquals(3.0, result.y());
    }

    @Test
    void scale_returnsScaledVectorWithoutChangingOperand() {
        Vector2D original = new Vector2D(2.0, -3.0);

        Vector2D result = original.scale(4.0);

        assertEquals(8.0, result.x());
        assertEquals(-12.0, result.y());
        assertEquals(2.0, original.x());
        assertEquals(-3.0, original.y());
    }

    @Test
    void magnitude_returnsVectorLength() {
        assertEquals(5.0, new Vector2D(3.0, 4.0).magnitude());
    }

    @Test
    void normalize_returnsUnitVector() {
        Vector2D result = new Vector2D(3.0, 4.0).normalize();

        assertEquals(0.6, result.x(), 1e-10);
        assertEquals(0.8, result.y(), 1e-10);
    }

    @Test
    void normalize_returnsZeroVectorForZeroInput() {
        Vector2D result = Vector2D.zero().normalize();

        assertEquals(0.0, result.x());
        assertEquals(0.0, result.y());
    }

    @Test
    void dot_returnsScalarProduct() {
        double result = new Vector2D(2.0, 3.0).dot(new Vector2D(4.0, -1.0));

        assertEquals(5.0, result);
    }

    @Test
    void negate_returnsNegativeOfBothComponents() {
        Vector2D result = new Vector2D(2.0, -3.0).negate();

        assertEquals(-2.0, result.x());
        assertEquals(3.0, result.y());
    }

    @Test
    void cross_returnsScalarCrossProduct() {
        double result = new Vector2D(2.0, 3.0).cross(new Vector2D(4.0, -1.0));

        assertEquals(-14.0, result);
    }

    @Test
    void zero_returnsVectorWithBothComponentsZero() {
        Vector2D result = Vector2D.zero();

        assertEquals(0.0, result.x());
        assertEquals(0.0, result.y());
    }
}
