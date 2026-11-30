package fyzzbox.physicsapp.model.core.rigidbodies;

public final class CircleShape implements Shape {
    private final double radius;

    public CircleShape(double radius) {
        if (!Double.isFinite(radius) || radius <= 0) {
            throw new IllegalArgumentException("Radius must be a positive finite number");
        }
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public ShapeType getShapeType() {
        return ShapeType.CIRCLE;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getHalfHeight() {
        return radius;
    }

    @Override
    public double getHalfWidth() {
        return radius;
    }
}
