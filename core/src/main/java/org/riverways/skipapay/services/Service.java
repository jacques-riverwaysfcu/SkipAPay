package org.riverways.skipapay.services;

import org.riverways.corelation.model.Query;
import org.riverways.corelation.xml.CorelationXmlClient;
import org.riverways.corelation.model.Record;

import javax.swing.text.html.Option;
import java.util.Optional;

public abstract class Service {
    protected CorelationXmlClient client;

    public Service(CorelationXmlClient client) {
        this.client = client;
    }

    protected Optional<Record> getRecord(String table, String serial) {
        var result = client.post(Query.createSingleStepActionQuery(
                org.riverways.corelation.model.Record.getRecordForView(table, serial)));
        if (result.getSingleTransactionResultCode().equals("posted")) {
            return Optional.of(result.unwrapSingleStepActionQueryResult(org.riverways.corelation.model.Record.class));
        } else {
            return Optional.empty();
        }
    }
}
