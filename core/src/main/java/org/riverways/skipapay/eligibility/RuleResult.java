package org.riverways.skipapay.eligibility;

public record RuleResult(String ruleId, RuleStatus status, String reason) {

    public boolean passed() {
        return status == RuleStatus.PASS;
    }
}
