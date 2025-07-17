package be.kdg.prog6.landside.adapters.in.dto;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.landside.domain.truck.LicensePlate;

public class TruckWeightDTO {
    private LicensePlate licensePlate;
    private RawMaterial rawMaterial;
    private CustomerId sellerId;

    public TruckWeightDTO(LicensePlate licensePlate, RawMaterial rawMaterial, CustomerId customerId) {
        this.licensePlate = licensePlate;
        this.rawMaterial = rawMaterial;
        this.sellerId = customerId;
    }

    public TruckWeightDTO() {
    }

    public void setLicensePlate(LicensePlate licensePlate) {
        this.licensePlate = licensePlate;
    }

    public void setRawMaterial(RawMaterial rawMaterial) {
        this.rawMaterial = rawMaterial;
    }

    public CustomerId getSellerId() {
        return sellerId;
    }

    public void setSellerId(CustomerId sellerId) {
        this.sellerId = sellerId;
    }

    public LicensePlate getLicensePlate() {
        return licensePlate;
    }

    public RawMaterial getRawMaterial() {
        return rawMaterial;
    }

    public CustomerId getCustomerId() {
        return sellerId;
    }
}
