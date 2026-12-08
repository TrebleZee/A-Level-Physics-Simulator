package fyzzbox.physicsapp.model.core.rigidbodies;


import fyzzbox.physicsapp.model.core.Vector2D;

public class Body {
    public final int ID;
    private Vector2D position;
    private Vector2D velocity;
    private Vector2D acceleration;
    private Vector2D force;
    private double mass;
    private double charge;
    private Shape shape;

    public Body(int id, Shape shape, Vector2D startPos, Vector2D startVel, double mass, double charge) {
        if (shape == null || startPos == null || startVel == null || !Double.isFinite(mass) || mass <= 0 || id <= 0) {
            throw new IllegalArgumentException("Invalid input parameters");
        }
        this.ID = id;
        this.shape = shape;
        this.position = startPos;
        this.velocity = startVel;
        this.mass = mass;
        this.charge = charge;
        this.force = new Vector2D(0,0);
        this.acceleration = new Vector2D(0,0);
    }

    public void applyForce(Vector2D f) {
        if (f == null) {
            throw new IllegalArgumentException("Invalid input parameters");
        }
        force = force.add(f);
    }

    public void update(double dt) {
        acceleration = force.scale(1.0 / mass);
        position = position.add(velocity.scale(dt).add(acceleration.scale(0.5 * dt * dt)));
        velocity = velocity.add(acceleration.scale(dt));
        force = Vector2D.zero();
    }

    // Getters

    public double getMinX() {
        return position.x() - shape.getHalfWidth();
    }

    public double getMaxX() {
        return position.x() + shape.getHalfWidth();
    }

    public double getMinY() {
        return position.y() - shape.getHalfHeight();
    }

    public double getMaxY() {
        return position.y() + shape.getHalfHeight();
    }

    public Vector2D getPosition() {
        return position;
    }

    public Vector2D getVelocity() {
        return velocity;
    }

    public Vector2D getAcceleration() {
        return acceleration;
    }

    public double getMass() {
        return mass;
    }

    public double getCharge() {
        return charge;
    }

    public Shape getShape() {
        return shape;
    }

    // Setters

    public void setCharge(double charge) {
        this.charge = charge;
    }

    public void setMass(double mass) {
        if (!Double.isFinite(mass) || mass <= 0) {
            throw new IllegalArgumentException("Invalid input parameters");
        }
        this.mass = mass;
    }

    public void setForce(Vector2D force) {
        if (force == null) {
            throw new IllegalArgumentException("Invalid input parameters");
        }
        this.force = force;
    }

    public void setAcceleration(Vector2D acceleration) {
        if (acceleration == null) {
            throw new IllegalArgumentException("Invalid input parameters");
        }
        this.acceleration = acceleration;
    }

    public void setVelocity(Vector2D velocity) {
        if (velocity == null) {
            throw new IllegalArgumentException("Invalid input parameters");
        }
        this.velocity = velocity;
    }

    public void setPosition(Vector2D position) {
        if (position == null) {
            throw new IllegalArgumentException("Invalid input parameters");
        }
        this.position = position;
    }

    public void setShape(Shape shape) {
        if (shape == null) {
            throw new IllegalArgumentException("Invalid input parameters");
        }
        this.shape = shape;
    }
}
