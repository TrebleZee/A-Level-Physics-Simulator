package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.core.rigidbodies.Shape;

import java.util.Map;

public final class DragRule extends BasicRule {
    private final double rho;
    private final Map<Shape.ShapeType, Double> SHAPE_TO_CD = Map.of(
            Shape.ShapeType.CIRCLE, 0.47,
            Shape.ShapeType.SQUARE, 1.05,
            Shape.ShapeType.RECTANGLE, 1.28
    );

    public DragRule(double rho) {
        this.rho = rho;
    }

    @Override
    public Vector2D calculate(Body a) {
        if (a == null) {
            throw new IllegalArgumentException("Body must not be null.");
        }

        Vector2D velocity = a.getVelocity();
        double speed = velocity.magnitude();
        if (speed == 0) {
            return Vector2D.zero();
        }
        Shape shape = a.getShape();
        double cd = SHAPE_TO_CD.getOrDefault(shape.getShapeType(), 1.0);
        double area = shape.getArea();


        double dragMagnitude = 0.5 * rho * speed * speed * cd * area;
        return velocity.normalize().negate().scale(dragMagnitude);
    }
}
