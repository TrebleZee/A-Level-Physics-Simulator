package fyzzbox.physicsapp.model.core.rigidbodies;

import fyzzbox.physicsapp.model.core.Vector2D;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
        assertEquals(0.0, body.getAcceleration().x());
        assertEquals(0.0, body.getAcceleration().y());
    }

    @Test
    void constructor_rejectsNonPositiveOrNonFiniteMass() {
        for (double mass : new double[]{0.0, -1.0, Double.NaN, Double.POSITIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class, () -> createBody(mass));
        }
    }

    @Test
    void setMass_rejectsNonPositiveOrNonFiniteMass() {
        Body body = createBody(2.0);

        for (double mass : new double[]{0.0, -1.0, Double.NaN, Double.POSITIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class, () -> body.setMass(mass));
        }
    }

    @Test
    void applyForce_accumulatesForcesAndUpdateIntegratesAcceleration() {
        Body body = createBody(2.0);
        body.applyForce(new Vector2D(6.0, -4.0));
        body.applyForce(new Vector2D(2.0, 8.0));

        body.update(0.5);

        assertEquals(4.0, body.getAcceleration().x());
        assertEquals(2.0, body.getAcceleration().y());
        assertEquals(0.0, body.getPosition().x());
        assertEquals(0.0, body.getPosition().y());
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
    void update_clearsAccumulatedForceAfterTheTick() {
        Body body = createBody(2.0);
        body.applyForce(new Vector2D(4.0, 0.0));

        body.update(0.5);
        body.update(0.5);

        assertEquals(1.0, body.getVelocity().x());
        assertEquals(0.0, body.getAcceleration().x());
        assertEquals(0.5, body.getPosition().x());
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

        assertSame(position, body.getPosition());
        assertSame(velocity, body.getVelocity());
        assertEquals(3.0, body.getMass());
        assertSame(shape, body.getShape());
    }

    private static Body createBody(double mass) {
        return new Body(1, TEST_SHAPE, Vector2D.zero(), Vector2D.zero(), mass, 0.0);
    }
}