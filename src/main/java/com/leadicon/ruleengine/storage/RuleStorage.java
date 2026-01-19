package com.leadicon.ruleengine.storage;

import com.leadicon.ruleengine.model.Rule;
import java.util.ArrayList;
import java.util.List;

public class RuleStorage {

    private static final List<Rule> rules = new ArrayList<>();

    public static void addRules(List<Rule> newRules) {
        rules.addAll(newRules);
    }

    public static List<Rule> getRules() {
        return rules;
    }
}
