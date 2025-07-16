package be.kdg.prog6.landside.adapters.in.dto.react;

import be.kdg.prog6.landside.domain.truck.LicensePlate;
import be.kdg.prog6.landside.domain.truck.TruckStatus;

public class TruckDTO {
    private LicensePlate licensePlate;
    private TruckStatus truckStatus;

    public TruckDTO() {
    }

    public TruckDTO(LicensePlate licensePlate, TruckStatus truckStatus) {
        this.licensePlate = licensePlate;
        this.truckStatus = truckStatus;
    }

    public LicensePlate getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(LicensePlate licensePlate) {
        this.licensePlate = licensePlate;
    }

    public TruckStatus getTruckStatus() {
        return truckStatus;
    }

    public void setTruckStatus(TruckStatus truckStatus) {
        this.truckStatus = truckStatus;
    }
}
