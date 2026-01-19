package com.leadicon.ruleengine.controller;

import com.leadicon.ruleengine.model.Rule;
import com.leadicon.ruleengine.model.Transaction;
import com.leadicon.ruleengine.service.RuleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RuleController {

    @PostMapping("/rules")
    public String addRules(@RequestBody List<Rule> rules) {
        RuleService.saveRules(rules);
        return "Rules saved successfully!";
    }

    @PostMapping("/evaluate")
    public List<Transaction> evaluate(@RequestBody List<Transaction> transactions) {
        return RuleService.evaluate(transactions);
    }

    @GetMapping("/rules")
    public List<Rule> getRules() {
        return RuleService.getAllRules();
    }
}
