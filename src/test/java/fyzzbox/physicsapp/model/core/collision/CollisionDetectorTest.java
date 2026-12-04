package fyzzbox.physicsapp.model.core.collision;

import fyzzbox.physicsapp.model.core.Vector2D;
import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.core.rigidbodies.CircleShape;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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
    void broadPhase_sortsInputBodiesInPlaceByMinX() {
        Body right = createBody(1, 3.0, 0.0);
        Body left = createBody(2, 0.0, 0.0);
        List<Body> bodies = new ArrayList<>(List.of(right, left));

        detector.broadPhase(bodies);

        assertEquals(List.of(left, right), bodies);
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

    private static Body createBody(int id, double x, double y) {
        return new Body(id, new CircleShape(0.5), new Vector2D(x, y), Vector2D.zero(), 1.0, 0.0);
    }

    private static boolean containsPair(List<Map<Body, Body>> pairs, Body first, Body second) {
        return pairs.stream().anyMatch(pair -> pair.entrySet().stream().anyMatch(entry ->
                entry.getKey() == first && entry.getValue() == second
                        || entry.getKey() == second && entry.getValue() == first));
    }
}
