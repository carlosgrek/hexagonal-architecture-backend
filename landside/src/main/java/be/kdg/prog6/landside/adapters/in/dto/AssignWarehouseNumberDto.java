package be.kdg.prog6.landside.adapters.in.dto;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.landside.domain.truck.LicensePlate;

public class AssignWarehouseNumberDto {
    private LicensePlate licensePlate;
    private CustomerId sellerId;
    private RawMaterial rawMaterial;

    public AssignWarehouseNumberDto(LicensePlate licensePlate, CustomerId sellerId, RawMaterial rawMaterial) {
        this.licensePlate = licensePlate;
        this.sellerId = sellerId;
        this.rawMaterial = rawMaterial;
    }

    public AssignWarehouseNumberDto() {
    }

    public LicensePlate getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(LicensePlate licensePlate) {
        this.licensePlate = licensePlate;
    }

    public CustomerId getSellerId() {
        return sellerId;
    }

    public void setSellerId(CustomerId sellerId) {
        this.sellerId = sellerId;
    }

    public RawMaterial getRawMaterial() {
        return rawMaterial;
    }

    public void setRawMaterial(RawMaterial rawMaterial) {
        this.rawMaterial = rawMaterial;
    }
}
