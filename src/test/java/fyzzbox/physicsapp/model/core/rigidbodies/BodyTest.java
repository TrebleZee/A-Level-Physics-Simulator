package fyzzbox.physicsapp.model.core.rigidbodies;

import fyzzbox.physicsapp.model.core.Vector2D;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BodyTest {
    private static final Shape TEST_SHAPE = new Shape() {
        @Override
        public ShapeType getShapeType() {
            return ShapeType.CIRCLE;
        }

        @Override
        public double getArea() {
            return 1.0;
        }

        @Override
        public double getHalfHeight() {
            return 1.0;
        }

        @Override
        public double getHalfWidth() {
            return 1.0;
        }
    };

    @Test
    void constructor_acceptsPositiveMass() {
        Body body = createBody(2.0);

        assertEquals(2.0, body.getMass());
        assertSame(TEST_SHAPE, body.getShape());
        assertEquals(0.0, body.getPosition().x());
        assertEquals(0.0, body.getPosition().y());
        assertEquals(0.0, body.getVelocity().x());
        assertEquals(0.0, body.getVelocity().y());
        assertEquals(0.0, body.getCharge());
        assertEquals(0.0, body.getAcceleration().x());
        assertEquals(0.0, body.getAcceleration().y());
    }

    @Test
    void constructor_rejectsNonPositiveOrNonFiniteMass() {
        for (double mass : new double[]{0.0, -1.0, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class, () -> createBody(mass));
        }
    }

    @Test
    void constructor_rejectsInvalidIdOrNullState() {
        Vector2D zero = Vector2D.zero();

        assertThrows(IllegalArgumentException.class, () -> new Body(0, TEST_SHAPE, zero, zero, 1.0, 0.0));
        assertThrows(IllegalArgumentException.class, () -> new Body(-1, TEST_SHAPE, zero, zero, 1.0, 0.0));
        assertThrows(IllegalArgumentException.class, () -> new Body(1, null, zero, zero, 1.0, 0.0));
        assertThrows(IllegalArgumentException.class, () -> new Body(1, TEST_SHAPE, null, zero, 1.0, 0.0));
        assertThrows(IllegalArgumentException.class, () -> new Body(1, TEST_SHAPE, zero, null, 1.0, 0.0));
    }

    @Test
    void setMass_rejectsNonPositiveOrNonFiniteMass() {
        Body body = createBody(2.0);

        for (double mass : new double[]{0.0, -1.0, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class, () -> body.setMass(mass));
        }
        assertEquals(2.0, body.getMass());
    }

    @Test
    void applyForce_accumulatesForcesAndUpdateIntegratesAcceleration() {
        Body body = createBody(2.0);
        body.applyForce(new Vector2D(6.0, -4.0));
        body.applyForce(new Vector2D(2.0, 8.0));

        body.update(0.5);

        assertEquals(4.0, body.getAcceleration().x());
        assertEquals(2.0, body.getAcceleration().y());
        assertEquals(0.5, body.getPosition().x());
        assertEquals(0.25, body.getPosition().y());
        assertEquals(2.0, body.getVelocity().x());
        assertEquals(1.0, body.getVelocity().y());
    }

    @Test
    void applyForce_allowsOpposingForcesToCancel() {
        Body body = createBody(2.0);
        body.applyForce(new Vector2D(6.0, -4.0));
        body.applyForce(new Vector2D(-6.0, 4.0));

        body.update(1.0);

        assertEquals(0.0, body.getAcceleration().x());
        assertEquals(0.0, body.getAcceleration().y());
    }

    @Test
    void applyForce_rejectsNull() {
        Body body = createBody(2.0);

        assertThrows(IllegalArgumentException.class, () -> body.applyForce(null));
    }

    @Test
    void setForce_replacesTheForceAccumulator() {
        Body body = createBody(2.0);
        body.applyForce(new Vector2D(100.0, 100.0));
        body.setForce(new Vector2D(4.0, -2.0));

        body.update(0.0);

        assertEquals(2.0, body.getAcceleration().x());
        assertEquals(-1.0, body.getAcceleration().y());
    }

    @Test
    void update_usesConstantAccelerationForPositionBeforeUpdatingVelocity() {
        Body body = new Body(1, TEST_SHAPE, new Vector2D(1.0, 2.0), new Vector2D(3.0, -4.0), 2.0, 0.0);
        body.applyForce(new Vector2D(4.0, 2.0));

        body.update(0.5);

        assertEquals(2.75, body.getPosition().x());
        assertEquals(0.125, body.getPosition().y());
        assertEquals(4.0, body.getVelocity().x());
        assertEquals(-3.5, body.getVelocity().y());
        assertEquals(2.0, body.getAcceleration().x());
        assertEquals(1.0, body.getAcceleration().y());
    }

    @Test
    void update_matchesConstantAccelerationAfterOneSecondAtBaseTimeStep() {
        Body body = createBody(1.0);
        double timeStep = 1.0 / 60.0;
        double expectedPosition = 0.5 * 9.81;

        for (int tick = 0; tick < 60; tick++) {
            body.applyForce(new Vector2D(9.81, 0.0));
            body.update(timeStep);
        }

        double actualPosition = body.getPosition().x();
        double relativeError = Math.abs(actualPosition - expectedPosition) / expectedPosition;

        assertTrue(relativeError <= 0.01, "Position error must be at most 1% after one simulated second");
        assertEquals(expectedPosition, actualPosition, 1.0e-10);
        assertEquals(9.81, body.getVelocity().x(), 1.0e-10);
        assertEquals(9.81, body.getAcceleration().x(), 1.0e-10);
        assertEquals(0.0, body.getPosition().y(), 1.0e-10);
    }

    @Test
    void update_clearsAccumulatedForceAfterTheTick() {
        Body body = createBody(2.0);
        body.applyForce(new Vector2D(4.0, 0.0));

        body.update(0.5);
        assertEquals(2.0, body.getAcceleration().x());
        assertEquals(0.0, body.getAcceleration().y());
        assertEquals(1.0, body.getVelocity().x());
        assertEquals(0.25, body.getPosition().x());

        body.update(0.5);

        assertEquals(1.0, body.getVelocity().x());
        assertEquals(0.0, body.getAcceleration().x());
        assertEquals(0.0, body.getAcceleration().y());
        assertEquals(0.75, body.getPosition().x());
    }

    @Test
    void gettersAndSetters_exposeBodyState() {
        Body body = createBody(2.0);
        Vector2D position = new Vector2D(3.0, 4.0);
        Vector2D velocity = new Vector2D(5.0, 6.0);
        Shape shape = new Shape() {
            @Override
            public ShapeType getShapeType() {
                return ShapeType.SQUARE;
            }

            @Override
            public double getArea() {
                return 4.0;
            }

            @Override
            public double getHalfHeight() {
                return 1.0;
            }

            @Override
            public double getHalfWidth() {
                return 1.0;
            }
        };

        body.setPosition(position);
        body.setVelocity(velocity);
        body.setMass(3.0);
        body.setShape(shape);
        body.setCharge(-2.0);
        Vector2D acceleration = new Vector2D(9.0, 10.0);
        body.setAcceleration(acceleration);

        assertSame(position, body.getPosition());
        assertSame(velocity, body.getVelocity());
        assertEquals(3.0, body.getMass());
        assertSame(shape, body.getShape());
        assertEquals(-2.0, body.getCharge());
        assertSame(acceleration, body.getAcceleration());
    }

    @Test
    void setters_rejectNullState() {
        Body body = createBody(2.0);

        assertThrows(IllegalArgumentException.class, () -> body.setPosition(null));
        assertThrows(IllegalArgumentException.class, () -> body.setVelocity(null));
        assertThrows(IllegalArgumentException.class, () -> body.setShape(null));
        assertThrows(IllegalArgumentException.class, () -> body.setForce(null));
        assertThrows(IllegalArgumentException.class, () -> body.setAcceleration(null));
    }

    private static Body createBody(double mass) {
        return new Body(1, TEST_SHAPE, Vector2D.zero(), Vector2D.zero(), mass, 0.0);
    }
}