package com.leadicon.ruleengine.service;

import com.leadicon.ruleengine.model.Rule;
import com.leadicon.ruleengine.model.Transaction;
import com.leadicon.ruleengine.storage.RuleStorage;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import java.util.ArrayList;
import java.util.List;

public class RuleService {

    public static void saveRules(List<Rule> rules) {
        RuleStorage.addRules(rules);
    }

    public static List<Transaction> evaluate(List<Transaction> transactions) {

        List<Transaction> result = new ArrayList<>();
        List<Rule> rules = RuleStorage.getRules();

        ScriptEngine engine = new ScriptEngineManager().getEngineByName("JavaScript");

        for (Transaction tx : transactions) {

            for (Rule rule : rules) {
                try {
                    engine.put("amount", tx.getAmount());
                    engine.put("type", tx.getType());
                    engine.put("category", tx.getCategory());

                    Boolean match = (Boolean) engine.eval(rule.getCondition());

                    if (match) {
                        result.add(tx);
                        break;
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return result;
    }

    public static List<Rule> getAllRules() {
        return RuleStorage.getRules();
    }
}
