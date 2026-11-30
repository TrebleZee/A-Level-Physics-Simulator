package fyzzbox.physicsapp.model.core;

public final class Vector2D {

    // This class is immutable, so all fields are final and there are no setters.
    private final double x;
    private final double y;

    public Vector2D(double x, double y) {
        // Constructor initialises the vector with x and y components.
        if (Double.isNaN(x) || Double.isNaN(y)) {
            throw new IllegalArgumentException("Vector components cannot be NaN.");
        } else if (Double.isInfinite(x) || Double.isInfinite(y)) {
            throw new IllegalArgumentException("Vector components cannot be infinite.");
        } else {
            this.x = x;
            this.y = y;
        }
    }

    public static Vector2D zero() {
        // Returns a zero vector.
        return new Vector2D(0.0, 0.0);
    }

    public double x() {
        // Returns the x-component of the vector.
        return x;
    }

    public double y() {
        // Returns the y-component of the vector.
        return y;
    }

    public Vector2D add(Vector2D other) {
        // Returns a new vector that is the sum of this vector and another vector.
        return new Vector2D(x + other.x, y + other.y);
    }

    public Vector2D subtract(Vector2D other) {
        // Returns a new vector that is the difference of this vector and another vector.
        return new Vector2D(x - other.x, y - other.y);
    }

    public Vector2D scale(double scalar) {
        // Returns a new vector that is the product of this vector and a scalar.
        return new Vector2D(x * scalar, y * scalar);
    }

    public double magnitude() {
        // Returns the magnitude (length) of the vector.
        return Math.hypot(x, y);
    }

    public Vector2D normalize() {
        // Returns a new vector that is the normalized (unit) vector of this vector.
        double mag = magnitude();
        if (mag == 0.0) {
            return zero();
        }
        return scale(1.0 / mag);
    }

    public double dot(Vector2D other) {
        // Returns the dot product of this vector and another vector.
        return x * other.x + y * other.y;
    }

    public Vector2D negate() {
        // Returns a new vector that is the negation of this vector.
        return new Vector2D(-x, -y);
    }

    public double cross(Vector2D other) {
        // Returns the cross product of this vector and another vector.
        return x * other.y - y * other.x;
    }

}
