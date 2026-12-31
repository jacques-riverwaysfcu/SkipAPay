package org.riverways.skipapay.mappers;

import org.riverways.corelation.model.Record;

/**
 * Base class for mappers that read a Corelation record from a specific table.
 */
public abstract class Mapper {

    protected final Record record;

    protected Mapper(Record record, String tableName) {
        if (!tableName.equals(record.getTableName()))
            throw new IllegalArgumentException("Record is not a " + tableName + " record.");

        this.record = record;
    }

    protected String requiredValue(String columnName) {
        return record.getFieldValueByColumnName(columnName)
                .orElseThrow(() -> new IllegalArgumentException(
                        record.getTableName() + " record has no " + columnName + " value."));
    }
}
