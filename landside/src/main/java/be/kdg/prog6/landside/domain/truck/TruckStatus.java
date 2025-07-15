package be.kdg.prog6.landside.domain.truck;

public enum TruckStatus {
    WEIGHT_BRIDGE, WAREHOUSE_DOCK, EXITED;

    public static TruckStatus fromString(String status) {
        for (TruckStatus truckStatus : TruckStatus.values()) {
            if (truckStatus.name().equalsIgnoreCase(status)) {
                return truckStatus;
            }
        }
        throw new IllegalArgumentException("Unknown TruckStatus: " + status);
    }

}
