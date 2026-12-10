package fyzzbox.physicsapp.model.core.rigidbodies;

public final class SquareShape implements Shape {
    private final double sideLength;

    public SquareShape(double sideLength) {
        if (sideLength <= 0 || !Double.isFinite(sideLength)) {
            throw new IllegalArgumentException("Side length must be positive and finite");
        }
        this.sideLength = sideLength;
    }

    @Override
    public double getArea() {
        // A cube's mean projected area over all orientations is its surface area divided by four.
        return 3.0 / 2.0 * sideLength * sideLength;
    }

    @Override
    public double getHalfWidth() {
        return sideLength / 2;
    }

    @Override
    public double getHalfHeight() {
        return sideLength / 2;
    }

    @Override
    public ShapeType getShapeType() {
        return ShapeType.SQUARE;
    }
}
