package fyzzbox.physicsapp.model.core.rules;

import fyzzbox.physicsapp.model.core.SimulationState;

public interface PhysicsRule {
    void apply(SimulationState state);
}
