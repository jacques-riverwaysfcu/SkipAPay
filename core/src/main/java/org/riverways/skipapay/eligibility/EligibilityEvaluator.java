package org.riverways.skipapay.eligibility;

import java.util.List;

public final class EligibilityEvaluator {

    private static final System.Logger LOGGER = System.getLogger(EligibilityEvaluator.class.getName());

    private final List<EligibilityRule> rules;

    public EligibilityEvaluator(List<EligibilityRule> rules) {
        if (rules == null || rules.isEmpty()) {
            throw new IllegalArgumentException("rules must not be null or empty");
        }
        this.rules = List.copyOf(rules);
    }

    public EligibilityDecision evaluate(SkipContext context) {
        List<RuleResult> results = rules.stream()
                .map(rule -> evaluateRule(rule, context))
                .toList();
        boolean eligible = results.stream().allMatch(RuleResult::passed);

        return new EligibilityDecision(eligible, results);
    }

    // A rule that throws or returns null becomes an ERROR, so the remaining rules still run.
    private RuleResult evaluateRule(EligibilityRule rule, SkipContext context) {
        String ruleName = rule.getClass().getName();
        try {
            RuleResult result = rule.evaluate(context);
            if (result != null) {
                return result;
            }
            return new RuleResult(ruleName, RuleStatus.ERROR, "Rule returned no result");
        } catch (RuntimeException e) {
            LOGGER.log(System.Logger.Level.ERROR, "Eligibility rule failed: " + ruleName, e);
            return new RuleResult(ruleName, RuleStatus.ERROR, "Rule could not be evaluated");
        }
    }
}
