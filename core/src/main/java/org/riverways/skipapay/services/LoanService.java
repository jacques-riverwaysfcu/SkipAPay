package org.riverways.skipapay.services;

import org.riverways.corelation.model.Parameter;
import org.riverways.corelation.model.Query;
import org.riverways.corelation.model.ResultRow;
import org.riverways.corelation.model.Search;
import org.riverways.corelation.xml.CorelationXmlClient;
import org.riverways.corelation.model.Record;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LoanService extends Service {

    private List<ResultRow> userLoans;

    public LoanService(CorelationXmlClient client) {
        super(client);
    }

    public List<ResultRow> getLoans(String filter, Map<String, String> parameters) {
        var search = Search.create("LOAN", filter);
        for (var i : parameters.keySet()) {
            var p = Parameter.create(i, parameters.get(i));
            search.addParameter(p);
        }

        var result = client.post(Query.createSingleStepActionQuery(search));

        if (!result.getSingleTransactionResultCode().equals("posted"))
            throw new IllegalStateException("Transaction failed to complete successfully.");

        return result.unwrapSingleStepActionQueryResult(Search.class).getResultRow();
    }

    public List<ResultRow> getLoans(String filter, String parameterName, String parameterValue) {
        Map<String, String> map = new HashMap<>();
        map.put(parameterName, parameterValue);

        return getLoans(filter, map);
    }

    public List<ResultRow> getAllLoansForBranch(String branchSerial) {
        return getLoans("BY_BRANCH_SERIAL", "BRANCH_SERIAL", branchSerial);
    }

    public List<ResultRow> getAllLoansForUser(String serial) {
        if (userLoans == null) {
            userLoans = getLoans("BY_OPENED_BY_USER_SERIAL", "OPENED_BY_USER_SERIAL", serial);
        }
        return userLoans;
    }

    public List<ResultRow> getAllLoansForAccountNumber(String accountNumber) {
        return getLoans("BY_ACCOUNT_NUMBER_ID_OPEN", "ACCOUNT_NUMBER", accountNumber);
    }

    public Record getRecordforLoan(String serial) {
        var record = getRecord("LOAN", serial);

        if (record.isEmpty())
            throw new IllegalArgumentException("Loan record with serial " + serial + " does not exist.");
        return record.get();
    }
}
