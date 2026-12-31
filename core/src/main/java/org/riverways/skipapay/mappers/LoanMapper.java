package org.riverways.skipapay.mappers;

import org.riverways.corelation.model.Record;
import org.riverways.skipapay.models.Loan;

/**
 * Maps Corelation LOAN records to {@link Loan} models.
 */
public class LoanMapper extends Mapper implements MapperBehavior<Loan> {

    public LoanMapper(Record record) {
        super(record, "LOAN");
    }

    @Override
    public Loan map() {
        return new Loan(record.getTargetSerial(),
                requiredValue("TYPE_SERIAL"),
                requiredValue("ID"),
                record.getFieldValueByColumnName("DESCRIPTION").orElse(""));
    }
}
