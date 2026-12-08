package fyzzbox.physicsapp.model.core.collision;

import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.core.rigidbodies.CircleShape;
import fyzzbox.physicsapp.model.core.rigidbodies.SquareShape;

import java.util.*;

public class CollisionDetector {
    private final double CONTACT_EPSILON = 1e-6;
    private static final double CCD_THRESHOLD = 1.0;

    public List<Map<Body, Body>> broadPhase(List<Body> bodies) {
        List<Map<Body, Body>> pairs = new ArrayList<>();
        List<Body> sweepBodies = new ArrayList<>(bodies);
        sweepBodies.sort(Comparator.comparingDouble(Body::getMinX));
        List<Body> active = new ArrayList<>();

        for (Body a : sweepBodies) {
            int j = 0;
            while (j < active.size()) {
                Body b = active.get(j);
                if (b.getMaxX() < a.getMinX()) {
                    active.remove(j);
                } else {
                    j++;
                }
            }
            for (Body b : active) {
                if (a.getMinY() <= b.getMaxY() && a.getMaxY() >= b.getMinY()) {
                    pairs.add(Map.of(a, b));
                }
            }
            active.add(a);
        }
        return pairs;
    }

    public List<ContactData> narrowPhase(List<Map<Body, Body>> pairs, List<Body> bodies, Map<Integer, Vector2D> previousPositions, double dt, double simWidth) {
        List<ContactData> contacts = new ArrayList<>();
        for (Map<Body, Body> pair : pairs) {
            Map.Entry<Body, Body> entry = pair.entrySet().iterator().next();
            Body a = entry.getKey();
            Body b = entry.getValue();
            String shapePair = a.getShape().getClass().getSimpleName() + "-" + b.getShape().getClass().getSimpleName();
            ContactData contact = switch (shapePair) {
                case "CircleShape-CircleShape" -> narrowPhaseCircleCircle(pair, previousPositions, dt, simWidth);
                case "CircleShape-SquareShape" -> narrowPhaseCircleSquare(pair, previousPositions, dt, simWidth);
                case "SquareShape-CircleShape" -> narrowPhaseSquareCircle(pair, previousPositions, dt, simWidth);
                case "SquareShape-SquareShape" -> narrowPhaseSquareSquare(pair, previousPositions, dt, simWidth);
                default -> null;
            };
            if (contact != null) {
                contacts.add(contact);
            }
        }

        if (bodies != null) {
            for (Body body : bodies) {
                ContactData wallContact = narrowPhaseWall(body, previousPositions, dt, simWidth);
                if (wallContact != null) {
                    contacts.add(wallContact);
                }
            }
        }
        return contacts;
    }

    private ContactData narrowPhaseCircleCircle(Map<Body, Body> pair, Map<Integer, Vector2D> previousPositions, double dt, double simWidth) {
        Map.Entry<Body, Body> entry = pair.entrySet().iterator().next();
        Body a = entry.getKey();
        Body b = entry.getValue();
        Vector2D prevPosA = previousPositions == null ? null : previousPositions.get(a.ID);
        Vector2D prevPosB = previousPositions == null ? null : previousPositions.get(b.ID);
        if (prevPosA == null) {
            prevPosA = a.getPosition();
        }
        if (prevPosB == null) {
            prevPosB = b.getPosition();
        }

        Vector2D delta = b.getPosition().subtract(a.getPosition());
        double distance = delta.magnitude();
        double radiusSum = a.getShape().getHalfWidth() + b.getShape().getHalfWidth();
        if (distance <= radiusSum + CONTACT_EPSILON) {
            Vector2D normal = distance > CONTACT_EPSILON ? delta.normalize() : new Vector2D(1, 0);
            double penetration = Math.max(0, radiusSum - distance);
            return new ContactData(a, b, normal, penetration, 0);
        }

        Vector2D relativeDisplacement = b.getPosition().subtract(prevPosB).subtract(a.getPosition().subtract(prevPosA));
        double relativeDisplacementMagnitude = relativeDisplacement.magnitude();
        double smallerRadius = Math.min(a.getShape().getHalfWidth(), b.getShape().getHalfWidth());
        if (relativeDisplacementMagnitude <= CCD_THRESHOLD * 2 * smallerRadius) {
            return null;
        }

        Vector2D relativeVelocity = b.getVelocity().subtract(a.getVelocity());
        if (dt <= 0) {
            return null;
        }
        Vector2D r0 = prevPosB.subtract(prevPosA);
        Vector2D movement = relativeVelocity.scale(dt);
        double aa = movement.dot(movement);
        if (aa <= CONTACT_EPSILON) {
            return null;
        }
        double bb = 2 * r0.dot(movement);
        double cc = r0.dot(r0) - radiusSum * radiusSum;
        double discriminant = bb * bb - 4 * aa * cc;
        if (discriminant < 0) {
            return null;
        }
        double squareRoot = Math.sqrt(Math.max(0, discriminant));
        double u1 = (-bb - squareRoot) / (2 * aa);
        double u2 = (-bb + squareRoot) / (2 * aa);
        double u = Double.POSITIVE_INFINITY;
        if (u1 >= 0 && u1 <= 1) {
            u = u1;
        }
        if (u2 >= 0 && u2 <= 1 && u2 < u) {
            u = u2;
        }
        if (!Double.isFinite(u)) {
            return null;
        }

        double timeOfImpact = Math.min(u * dt, ContactData.MAX_TIME_OF_IMPACT);
        Vector2D impactA = prevPosA.add(a.getVelocity().scale(timeOfImpact));
        Vector2D impactB = prevPosB.add(b.getVelocity().scale(timeOfImpact));
        Vector2D normal = impactB.subtract(impactA);
        if (normal.magnitude() <= CONTACT_EPSILON) {
            normal = new Vector2D(1, 0);
        } else {
            normal = normal.normalize();
        }
        return new ContactData(a, b, normal, 0, timeOfImpact);
    }

    private ContactData narrowPhaseCircleSquare(Map<Body, Body> pair, Map<Integer, Vector2D> previousPositions, double dt, double simWidth) {
        Map.Entry<Body, Body> entry = pair.entrySet().iterator().next();
        Body circle = entry.getKey();
        Body square = entry.getValue();

        CircleShape circleShape = (CircleShape) circle.getShape();
        SquareShape squareShape = (SquareShape) square.getShape();
        double radius = circleShape.getRadius();
        double halfSide = squareShape.getHalfWidth();
        Vector2D closest = clampToAabb(circle.getPosition(), square.getPosition(), halfSide);
        Vector2D fromCircleToClosest = closest.subtract(circle.getPosition());
        double distance = fromCircleToClosest.magnitude();

        if (distance <= radius + CONTACT_EPSILON) {
            Vector2D normal;
            if (distance > CONTACT_EPSILON) {
                normal = fromCircleToClosest.normalize();
            } else {
                normal = square.getPosition().subtract(circle.getPosition());
                if (normal.magnitude() <= CONTACT_EPSILON) {
                    normal = new Vector2D(1, 0);
                } else {
                    normal = normal.normalize();
                }
            }
            return new ContactData(circle, square, normal, Math.max(0, radius - distance), 0);
        }

        return sweptCircleAabb(circle, square, previousPositions, dt, radius, halfSide, true);
    }

    private ContactData narrowPhaseSquareCircle(Map<Body, Body> pair, Map<Integer, Vector2D> previousPositions, double dt, double simWidth) {
        Map.Entry<Body, Body> entry = pair.entrySet().iterator().next();
        Body square = entry.getKey();
        Body circle = entry.getValue();

        CircleShape circleShape = (CircleShape) circle.getShape();
        SquareShape squareShape = (SquareShape) square.getShape();
        double radius = circleShape.getRadius();
        double halfSide = squareShape.getHalfWidth();
        Vector2D closest = clampToAabb(circle.getPosition(), square.getPosition(), halfSide);
        Vector2D fromClosestToCircle = circle.getPosition().subtract(closest);
        double distance = fromClosestToCircle.magnitude();

        if (distance <= radius + CONTACT_EPSILON) {
            Vector2D normal;
            if (distance > CONTACT_EPSILON) {
                normal = fromClosestToCircle.normalize();
            } else {
                normal = circle.getPosition().subtract(square.getPosition());
                if (normal.magnitude() <= CONTACT_EPSILON) {
                    normal = new Vector2D(1, 0);
                } else {
                    normal = normal.normalize();
                }
            }
            return new ContactData(square, circle, normal, Math.max(0, radius - distance), 0);
        }

        return sweptCircleAabb(square, circle, previousPositions, dt, radius, halfSide, false);
    }

    private ContactData narrowPhaseSquareSquare(Map<Body, Body> pair, Map<Integer, Vector2D> previousPositions, double dt, double simWidth) {
        Map.Entry<Body, Body> entry = pair.entrySet().iterator().next();
        Body a = entry.getKey();
        Body b = entry.getValue();

        double halfWidthA = a.getShape().getHalfWidth();
        double halfHeightA = a.getShape().getHalfHeight();
        double halfWidthB = b.getShape().getHalfWidth();
        double halfHeightB = b.getShape().getHalfHeight();

        double overlapX = halfWidthA + halfWidthB - Math.abs(b.getPosition().x() - a.getPosition().x());
        double overlapY = halfHeightA + halfHeightB - Math.abs(b.getPosition().y() - a.getPosition().y());
        if (overlapX >= -CONTACT_EPSILON && overlapY >= -CONTACT_EPSILON) {
            double penetration;
            Vector2D normal;
            if (overlapX < overlapY) {
                penetration = Math.max(0, overlapX);
                double direction = b.getPosition().x() >= a.getPosition().x() ? 1 : -1;
                normal = new Vector2D(direction, 0);
            } else {
                penetration = Math.max(0, overlapY);
                double direction = b.getPosition().y() >= a.getPosition().y() ? 1 : -1;
                normal = new Vector2D(0, direction);
            }
            if (b.getPosition().x() == a.getPosition().x() && b.getPosition().y() == a.getPosition().y()) {
                normal = new Vector2D(1, 0);
            }
            return new ContactData(a, b, normal, penetration, 0);
        }

        Vector2D prevA = previousPositions == null ? null : previousPositions.get(a.ID);
        Vector2D prevB = previousPositions == null ? null : previousPositions.get(b.ID);
        if (prevA == null) {
            prevA = a.getPosition();
        }
        if (prevB == null) {
            prevB = b.getPosition();
        }
        Vector2D relativeStart = prevB.subtract(prevA);
        Vector2D relativeMovement = b.getVelocity().subtract(a.getVelocity()).scale(dt);
        SweptAabbResult result = sweptAabb(relativeStart, relativeMovement,
                halfWidthA + halfWidthB, halfHeightA + halfHeightB);
        if (result == null) {
            return null;
        }
        Vector2D normal = result.normal();
        if (normal.magnitude() <= CONTACT_EPSILON) {
            normal = new Vector2D(1, 0);
        }
        double timeOfImpact = Math.min(result.timeOfImpact * dt,
                ContactData.MAX_TIME_OF_IMPACT);
        return new ContactData(a, b, normal, 0, timeOfImpact);
    }

    private ContactData sweptCircleAabb(Body first, Body second, Map<Integer, Vector2D> previousPositions,
                                        double dt, double radius, double halfSide, boolean circleFirst) {
        if (dt <= 0) {
            return null;
        }
        Body circle = circleFirst ? first : second;
        Body square = circleFirst ? second : first;
        Vector2D prevCircle = previousPositions == null ? null : previousPositions.get(circle.ID);
        Vector2D prevSquare = previousPositions == null ? null : previousPositions.get(square.ID);
        if (prevCircle == null) {
            prevCircle = circle.getPosition();
        }
        if (prevSquare == null) {
            prevSquare = square.getPosition();
        }

        Vector2D relativeStart = prevCircle.subtract(prevSquare);
        Vector2D relativeMovement = circle.getVelocity().subtract(square.getVelocity()).scale(dt);
        double expandedHalfWidth = halfSide + radius;
        double expandedHalfHeight = halfSide + radius;

        SweptAabbResult result = sweptAabb(relativeStart, relativeMovement,
                expandedHalfWidth, expandedHalfHeight);
        if (result == null) {
            return null;
        }

        Vector2D normal;
        if (circleFirst) {
            normal = result.normal().negate();
        } else {
            normal = result.normal();
        }
        if (normal.magnitude() <= CONTACT_EPSILON) {
            normal = circleFirst ? new Vector2D(-1, 0) : new Vector2D(1, 0);
        }
        double timeOfImpact = Math.min(result.timeOfImpact * dt,
                ContactData.MAX_TIME_OF_IMPACT);
        return new ContactData(first, second, normal, 0, timeOfImpact);
    }

    private Vector2D clampToAabb(Vector2D circlePosition, Vector2D squarePosition, double halfSide) {
        double closestX = Math.max(squarePosition.x() - halfSide,
                Math.min(circlePosition.x(), squarePosition.x() + halfSide));
        double closestY = Math.max(squarePosition.y() - halfSide,
                Math.min(circlePosition.y(), squarePosition.y() + halfSide));
        return new Vector2D(closestX, closestY);
    }

    private SweptAabbResult sweptAabb(Vector2D relativeStart, Vector2D relativeMovement,
                                      double halfWidthSum, double halfHeightSum) {
        AxisInterval entryX = sweptAxisEntry(relativeStart.x(), relativeMovement.x(),
                -halfWidthSum, halfWidthSum);
        AxisInterval entryY = sweptAxisEntry(relativeStart.y(), relativeMovement.y(),
                -halfHeightSum, halfHeightSum);
        if (!entryX.valid() || !entryY.valid()) {
            return null;
        }
        double entryTime = Math.max(entryX.entry(), entryY.entry());
        double exitTime = Math.min(entryX.exit(), entryY.exit());
        if (entryTime > exitTime || entryTime < 0 || entryTime > 1) {
            return null;
        }

        Vector2D normal;
        if (entryX.entry() > entryY.entry()) {
            normal = relativeMovement.x() >= 0 ? new Vector2D(-1, 0) : new Vector2D(1, 0);
        } else {
            normal = relativeMovement.y() >= 0 ? new Vector2D(0, -1) : new Vector2D(0, 1);
        }
        return new SweptAabbResult(entryTime, normal);
    }

    private AxisInterval sweptAxisEntry(double start, double movement, double minimum, double maximum) {
        if (Math.abs(movement) <= CONTACT_EPSILON) {
            if (start < minimum || start > maximum) {
                return new AxisInterval(false, 0, 0);
            }
            return new AxisInterval(true, 0, 1);
        }
        double first = (minimum - start) / movement;
        double second = (maximum - start) / movement;
        double entry = Math.min(first, second);
        double exit = Math.max(first, second);
        return new AxisInterval(true, entry, exit);
    }

    private ContactData narrowPhaseWall(Body body, Map<Integer, Vector2D> previousPositions,
                                        double dt, double simWidth) {
        if (!Double.isFinite(simWidth) || simWidth <= 0) {
            return null;
        }
        Vector2D position = body.getPosition();
        double halfWidth = body.getShape().getHalfWidth();
        Vector2D previous = previousPositions == null ? null : previousPositions.get(body.ID);
        if (previous == null) {
            previous = position;
        }
        double currentMinX = position.x() - halfWidth;
        double currentMaxX = position.x() + halfWidth;

        if (currentMinX <= CONTACT_EPSILON) {
            return wallContact(body, previous, dt, halfWidth, true, simWidth);
        }
        if (currentMaxX >= simWidth - CONTACT_EPSILON) {
            return wallContact(body, previous, dt, halfWidth, false, simWidth);
        }
        return null;
    }

    private ContactData wallContact(Body body, Vector2D previous, double dt,
                                    double halfWidth, boolean leftWall, double simWidth) {
        Vector2D normal = leftWall ? new Vector2D(1, 0) : new Vector2D(-1, 0);
        double currentPosition = body.getPosition().x();
        double penetration;
        double timeOfImpact = 0;

        if (leftWall) {
            penetration = Math.max(0, halfWidth - currentPosition);
            if (previous.x() - halfWidth > 0 && body.getVelocity().x() < 0 && dt > 0) {
                timeOfImpact = (previous.x() - halfWidth) / -body.getVelocity().x();
                timeOfImpact = Math.max(0, Math.min(
                        Math.min(dt, ContactData.MAX_TIME_OF_IMPACT), timeOfImpact));
            }
        } else {
            penetration = Math.max(0, currentPosition + halfWidth - simWidth);
            if (previous.x() + halfWidth < simWidth && body.getVelocity().x() > 0 && dt > 0) {
                timeOfImpact = (simWidth - (previous.x() + halfWidth)) / body.getVelocity().x();
                timeOfImpact = Math.max(0, Math.min(
                        Math.min(dt, ContactData.MAX_TIME_OF_IMPACT), timeOfImpact));
            }
        }
        return new ContactData(body, null, normal, penetration, timeOfImpact);
    }

    private record AxisInterval(boolean valid, double entry, double exit) {
    }

    private record SweptAabbResult(double timeOfImpact, Vector2D normal) {
    }
}
