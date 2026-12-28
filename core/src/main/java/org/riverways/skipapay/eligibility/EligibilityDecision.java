package org.riverways.skipapay.eligibility;

import java.util.List;

public record EligibilityDecision(boolean eligible, List<RuleResult> results) {

    public EligibilityDecision {
        results = List.copyOf(results);
    }
}
