package org.riverways.skipapay.eligibility;

public interface EligibilityRule {

    RuleResult evaluate(SkipContext context);
}
