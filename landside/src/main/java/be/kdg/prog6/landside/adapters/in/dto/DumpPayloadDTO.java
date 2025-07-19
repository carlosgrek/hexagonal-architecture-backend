package be.kdg.prog6.landside.adapters.in.dto;

import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.landside.domain.truck.LicensePlate;

public class DumpPayloadDTO {
    private RawMaterial rawMaterial;
    private LicensePlate licensePlate;
    private int warehouseNumber;
    private int dockNumber;

    public DumpPayloadDTO(RawMaterial rawMaterial, LicensePlate licensePlate, int warehouseNumber, int dockNumber) {
        this.rawMaterial = rawMaterial;
        this.licensePlate = licensePlate;
        this.warehouseNumber = warehouseNumber;
        this.dockNumber = dockNumber;
    }

    public DumpPayloadDTO() {
    }


    public LicensePlate getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(LicensePlate licensePlate) {
        this.licensePlate = licensePlate;
    }

    public int getWarehouseNumber() {
        return warehouseNumber;
    }

    public void setWarehouseNumber(int warehouseNumber) {
        this.warehouseNumber = warehouseNumber;
    }

    public int getDockNumber() {
        return dockNumber;
    }

    public void setDockNumber(int dockNumber) {
        this.dockNumber = dockNumber;
    }

    public RawMaterial getRawMaterial() {
        return rawMaterial;
    }

    public void setRawMaterial(RawMaterial rawMaterial) {
        this.rawMaterial = rawMaterial;
    }
}
