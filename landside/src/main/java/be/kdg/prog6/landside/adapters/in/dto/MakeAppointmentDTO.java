package be.kdg.prog6.landside.adapters.in.dto;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.landside.domain.truck.LicensePlate;

import java.time.LocalDateTime;

public class MakeAppointmentDTO {
    private LicensePlate licensePlate;
    private RawMaterial rawMaterial;
    private LocalDateTime dateTime;
    private CustomerId sellerId;

    public LicensePlate getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(LicensePlate licensePlate) {
        this.licensePlate = licensePlate;
    }

    public RawMaterial getRawMaterial() {
        return rawMaterial;
    }

    public void setRawMaterial(RawMaterial rawMaterial) {
        this.rawMaterial = rawMaterial;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public CustomerId getSellerId() {
        return sellerId;
    }

    public void setSellerId(CustomerId sellerId) {
        this.sellerId = sellerId;
    }


}
