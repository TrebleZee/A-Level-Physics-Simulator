package fyzzbox.physicsapp.model.core;

import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.world.EnvSettings;

import java.util.ArrayList;
import java.util.List;

public class SimulationState {
    private final List<Body> entities = new ArrayList<>();
    private EnvSettings settings;

    public String toJSON() {
        return null;
    }

    public void fromJSON(String json) {
    }

    public List<Body> getEntities() {
        return entities;
    }
}
