package org.riverways.skipapay.models;

public enum LoanType {
    BOAT_RV("20", "Boat/RV"),
    EQUIPMENT("402", "Equipment"),
    NEW_VEHICLE("24", "New Vehicle"),
    NEW_VEHICLE_OP("20603", "New Vehicle OP"),
    SECURED_LOAN("14", "Secured Loan"),
    UNSECURED("2", "Unsecured"),
    USED_MOTORCYCLE("401", "Used Motorcycle"),
    USED_VEHICLE("3", "Used Vehicle"),
    USED_VEHICLE_OP("20604", "Used Vehicle OP");

    private final String serial;
    private final String description;

    LoanType(String serial, String description) {
        this.serial = serial;
        this.description = description;
    }

    public String getSerial() {
        return serial;
    }

    public String getDescription() {
        return description;
    }
}
