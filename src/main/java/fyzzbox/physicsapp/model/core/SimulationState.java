package fyzzbox.physicsapp.model.core;

import fyzzbox.physicsapp.model.core.rigidbodies.Body;
import fyzzbox.physicsapp.model.core.rules.RuleConfig;
import fyzzbox.physicsapp.model.world.EnvSettings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class SimulationState {
    private final List<Body> entities = new ArrayList<>();
    private EnvSettings settings;
    private List<RuleConfig> ruleConfigs = RuleConfig.defaults();

    public String toJSON() {
        return null;
    }

    public void fromJSON(String json) {
    }

    public List<Body> getEntities() {
        return entities;
    }

    public List<RuleConfig> getRuleConfigs() {
        return Collections.unmodifiableList(ruleConfigs);
    }

    public void setRuleConfigs(List<RuleConfig> ruleConfigs) {
        List<RuleConfig> configs = new ArrayList<>(Objects.requireNonNull(ruleConfigs,
                "Rule configurations must not be null."));
        if (configs.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("Rule configurations must not contain null.");
        }
        Set<RuleConfig.RuleType> types = new HashSet<>();
        if (configs.stream().anyMatch(config -> !types.add(config.getType()))) {
            throw new IllegalArgumentException("Rule configurations must have unique rule types.");
        }
        this.ruleConfigs = configs;
    }
}
