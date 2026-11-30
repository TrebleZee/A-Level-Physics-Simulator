package fyzzbox.physicsapp.model.core.rigidbodies;

public interface Shape {
    enum ShapeType {
        CIRCLE,
        SQUARE,
        RECTANGLE
    }

    ShapeType getShapeType();
    double getArea();
    double getHalfHeight();
    double getHalfWidth();

}
