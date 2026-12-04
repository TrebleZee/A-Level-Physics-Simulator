package fyzzbox.physicsapp.model.core.collision;

import fyzzbox.physicsapp.model.core.rigidbodies.Body;

import java.util.*;

public class CollisionDetector {
    private final double CONTACT_EPSILON = 1e-6;

    public List<Map<Body, Body>> broadPhase(List<Body> bodies) {
        List<Map<Body, Body>> pairs = new ArrayList<>();
        bodies.sort(Comparator.comparingDouble(Body::getMinX));
        List<Body> active = new ArrayList<>();

        for (Body a : bodies) {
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

}
