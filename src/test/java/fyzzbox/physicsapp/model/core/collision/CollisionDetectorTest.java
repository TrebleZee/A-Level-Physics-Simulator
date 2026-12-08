package fyzzbox.physicsapp.model.core.collision;

import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.core.rigidbodies.CircleShape;
import fyzzbox.physicsapp.model.core.rigidbodies.SquareShape;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CollisionDetectorTest {
    private final CollisionDetector detector = new CollisionDetector();

    @Test
    void broadPhase_emitsOverlappingAabbsAndExcludesSeparatedBodies() {
        Body first = createBody(1, 0.0, 0.0);
        Body overlapping = createBody(2, 0.75, 0.0);
        Body separatedOnY = createBody(3, 0.75, 2.0);

        List<Map<Body, Body>> pairs = detector.broadPhase(new ArrayList<>(List.of(first, overlapping, separatedOnY)));

        assertEquals(1, pairs.size());
        assertTrue(containsPair(pairs, first, overlapping));
        assertFalse(containsPair(pairs, first, separatedOnY));
        assertFalse(containsPair(pairs, overlapping, separatedOnY));
    }

    @Test
    void broadPhase_includesAabbsThatTouchAtTheirEdges() {
        Body left = createBody(1, 0.0, 0.0);
        Body right = createBody(2, 1.0, 0.0);

        List<Map<Body, Body>> pairs = detector.broadPhase(new ArrayList<>(List.of(left, right)));

        assertEquals(1, pairs.size());
        assertTrue(containsPair(pairs, left, right));
    }

    @Test
    void broadPhase_preservesCallerOrderAndAcceptsUnmodifiableInput() {
        Body right = createBody(1, 3.0, 0.0);
        Body left = createBody(2, 0.0, 0.0);
        List<Body> bodies = Collections.unmodifiableList(List.of(right, left));

        detector.broadPhase(bodies);

        assertEquals(List.of(right, left), bodies);
    }

    @Test
    void broadPhase_reducesCandidatesBelowAllPairsForTwentyBodies() {
        List<Body> bodies = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            bodies.add(createBody(i + 1, i, 0.0));
        }

        List<Map<Body, Body>> candidates = detector.broadPhase(bodies);

        assertEquals(19, candidates.size());
        assertTrue(candidates.size() < 20 * 19 / 2);
    }

    @Test
    void broadPhaseAndNarrowPhaseMeetT05ForTwentyDispersedBodies() {
        List<Body> bodies = new ArrayList<>();
        for (int row = 0; row < 4; row++) {
            for (int column = 0; column < 5; column++) {
                bodies.add(createBody(row * 5 + column + 1,
                        column * 4.0, row * 4.0));
            }
        }

        List<Map<Body, Body>> candidates = detector.broadPhase(bodies);
        List<ContactData> narrowPhaseResults = detector.narrowPhase(
                candidates, List.of(), Map.of(), 1 / 60.0, 30);
        int narrowPhaseCalls = candidates.size();

        assertEquals(0, candidates.size());
        assertEquals(0, narrowPhaseCalls);
        assertTrue(narrowPhaseCalls < 190);
        assertTrue(narrowPhaseResults.isEmpty());
    }

    @Test
    void broadPhase_includesEveryOverlappingOrTouchingAabbPair() {
        List<Body> bodies = List.of(
                createBody(1, 0.0, 0.0),
                createBody(2, 1.0, 0.0),
                new Body(3, new SquareShape(2), new Vector2D(0, 1.5), Vector2D.zero(), 1, 0),
                new Body(4, new SquareShape(1), new Vector2D(5, 5), Vector2D.zero(), 1, 0),
                new Body(5, new CircleShape(2), new Vector2D(2.5, 0), Vector2D.zero(), 1, 0));

        List<Map<Body, Body>> candidates = detector.broadPhase(new ArrayList<>(bodies));
        int expectedCandidateCount = 0;
        for (int i = 0; i < bodies.size(); i++) {
            for (int j = i + 1; j < bodies.size(); j++) {
                Body first = bodies.get(i);
                Body second = bodies.get(j);
                boolean aabbsOverlapOrTouch = first.getMinX() <= second.getMaxX()
                        && first.getMaxX() >= second.getMinX()
                        && first.getMinY() <= second.getMaxY()
                        && first.getMaxY() >= second.getMinY();
                if (aabbsOverlapOrTouch) {
                    expectedCandidateCount++;
                    assertTrue(containsPair(candidates, first, second));
                } else {
                    assertFalse(containsPair(candidates, first, second));
                }
            }
        }

        assertEquals(expectedCandidateCount, candidates.size());
    }

    @Test
    void narrowPhase_returnsCircleCircleContactAndPenetration() {
        Body a = new Body(1, new CircleShape(0.5), new Vector2D(0, 0), Vector2D.zero(), 1, 0);
        Body b = new Body(2, new CircleShape(0.5), new Vector2D(0.75, 0), Vector2D.zero(), 1, 0);
        Map<Body, Body> pair = Map.of(a, b);

        List<ContactData> contacts = detector.narrowPhase(
                List.of(pair), List.of(), Map.of(), 1 / 60.0, 10);

        assertEquals(1, contacts.size());
        assertEquals(0.25, contacts.getFirst().penetration(), 1e-9);
        assertNormalMatchesDirection(contacts.getFirst(), a, b, new Vector2D(1, 0), 1e-9);
        assertEquals(0, contacts.getFirst().timeOfImpact(), 1e-9);
    }

    @Test
    void narrowPhase_returnsCircleCircleContactAtExactTouchWithZeroPenetration() {
        Body a = new Body(1, new CircleShape(1), new Vector2D(0, 0), Vector2D.zero(), 1, 0);
        Body b = new Body(2, new CircleShape(1), new Vector2D(1.2, 1.6), Vector2D.zero(), 1, 0);

        List<ContactData> contacts = detector.narrowPhase(
                List.of(Map.of(a, b)), List.of(), Map.of(), 1 / 60.0, 10);

        assertEquals(1, contacts.size());
        ContactData contact = contacts.getFirst();
        assertEquals(0, contact.penetration(), 1e-9);
        assertNormalMatchesDirection(contact, a, b, new Vector2D(0.6, 0.8), 1e-9);
        assertEquals(0, contact.timeOfImpact(), 1e-9);
    }

    @Test
    void narrowPhase_returnsSeparatedCircleCircleWithoutContact() {
        Body a = new Body(1, new CircleShape(0.5), new Vector2D(0, 0),
                Vector2D.zero(), 1, 0);
        Body b = new Body(2, new CircleShape(0.5), new Vector2D(2, 0),
                Vector2D.zero(), 1, 0);

        List<ContactData> contacts = detector.narrowPhase(
                List.of(Map.of(a, b)), List.of(), Map.of(), 1 / 60.0, 10);

        assertTrue(contacts.isEmpty());
    }

    @Test
    void narrowPhase_detectsSquareSquareOverlap() {
        Body a = new Body(1, new SquareShape(2), new Vector2D(0, 0), Vector2D.zero(), 1, 0);
        Body b = new Body(2, new SquareShape(2), new Vector2D(1.5, 0), Vector2D.zero(), 1, 0);

        List<ContactData> contacts = detector.narrowPhase(
                List.of(Map.of(a, b)), List.of(), Map.of(), 1 / 60.0, 10);

        assertEquals(1, contacts.size());
        assertEquals(0.5, contacts.getFirst().penetration(), 1e-9);
        assertEquals(1, contacts.getFirst().normal().x(), 1e-9);
    }

    @Test
    void narrowPhase_detectsCircleSquareOverlap() {
        Body circle = new Body(1, new CircleShape(0.8), new Vector2D(0, 0),
                Vector2D.zero(), 1, 0);
        Body square = new Body(2, new SquareShape(1), new Vector2D(0.9, 0.9),
                Vector2D.zero(), 1, 0);

        List<ContactData> contacts = detector.narrowPhase(
                List.of(Map.of(circle, square)), List.of(), Map.of(), 1 / 60.0, 10);

        assertEquals(1, contacts.size());
        ContactData contact = contacts.getFirst();
        assertNotNull(contact.normal());
        Vector2D circleToClosestPoint = new Vector2D(0.4, 0.4).normalize();
        assertNormalMatchesDirection(contact, circle, square, circleToClosestPoint, 0.01);
        double cosine = Math.max(-1, Math.min(1, contact.normal().dot(
                contact.bodyA() == circle ? circleToClosestPoint : circleToClosestPoint.negate())));
        assertTrue(Math.acos(cosine) < 0.01);
    }

    @Test
    void narrowPhase_detectsSquareCircleOverlapWithMatchingNormal() {
        Body square = new Body(1, new SquareShape(1), new Vector2D(0, 0),
                Vector2D.zero(), 1, 0);
        Body circle = new Body(2, new CircleShape(0.8), new Vector2D(0.9, 0.9),
                Vector2D.zero(), 1, 0);

        List<ContactData> contacts = detector.narrowPhase(
                List.of(Map.of(square, circle)), List.of(), Map.of(), 1 / 60.0, 10);

        assertEquals(1, contacts.size());
        ContactData contact = contacts.getFirst();
        Vector2D squareToCircle = new Vector2D(0.4, 0.4).normalize();
        assertNormalMatchesDirection(contact, square, circle, squareToCircle, 0.01);
        double cosine = Math.max(-1, Math.min(1,
                contact.normal().dot(squareToCircle)));
        assertTrue(Math.acos(cosine) < 0.01);
    }

    private static Body createBody(int id, double x, double y) {
        return new Body(id, new CircleShape(0.5), new Vector2D(x, y), Vector2D.zero(), 1.0, 0.0);
    }

    private static boolean containsPair(List<Map<Body, Body>> pairs, Body first, Body second) {
        return pairs.stream().anyMatch(pair -> pair.entrySet().stream().anyMatch(entry ->
                entry.getKey() == first && entry.getValue() == second
                        || entry.getKey() == second && entry.getValue() == first));
    }

    private static void assertNormalMatchesDirection(ContactData contact, Body first, Body second,
                                                     Vector2D firstToSecond, double tolerance) {
        Vector2D expected = contact.bodyA() == first ? firstToSecond.normalize()
                : firstToSecond.normalize().negate();
        assertTrue(contact.bodyA() == first && contact.bodyB() == second
                        || contact.bodyA() == second && contact.bodyB() == first);
        assertEquals(expected.x(), contact.normal().x(), tolerance);
        assertEquals(expected.y(), contact.normal().y(), tolerance);
    }
}
