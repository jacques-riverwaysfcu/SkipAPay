package org.riverways.skipapay.eligibility.rules;

import org.riverways.skipapay.eligibility.EligibilityRule;
import org.riverways.skipapay.eligibility.RuleResult;
import org.riverways.skipapay.eligibility.RuleStatus;
import org.riverways.skipapay.eligibility.SkipContext;
import org.riverways.skipapay.models.LoanType;

public class LoanTypeRule implements EligibilityRule {

    private static final String RULE_ID = "LOAN_TYPE";

    @Override
    public RuleResult evaluate(SkipContext context) {
        var loan = context.loan();
        if (loan == null || loan.typeSerial() == null) {
            return new RuleResult(RULE_ID, RuleStatus.ERROR, "Loan type is unavailable.");
        }

        for (var type : LoanType.values()) {
            if (type.getSerial().equals(loan.typeSerial())) {
                return new RuleResult(RULE_ID, RuleStatus.PASS, type.getDescription());
            }
        }

        return new RuleResult(RULE_ID, RuleStatus.FAIL,
                "Loan type " + loan.typeSerial() + " is not eligible.");
    }
}
