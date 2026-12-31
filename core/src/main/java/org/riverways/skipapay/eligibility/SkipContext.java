package org.riverways.skipapay.eligibility;

import org.riverways.skipapay.models.Loan;

/**
 * Immutable input to eligibility evaluation. Holds domain data only, no Corelation types.
 */
public record SkipContext(Loan loan) {
}
