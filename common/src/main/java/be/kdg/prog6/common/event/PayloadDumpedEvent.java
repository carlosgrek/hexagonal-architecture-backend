package be.kdg.prog6.common.event;

import be.kdg.prog6.common.domain.RawMaterial;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;

import java.time.LocalDateTime;

public class PayloadDumpedEvent {
    private RawMaterial rawMaterial;
    private String licensePlate;
    private int warehouseNum;
    private int warehouseDockNumber;
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime deliveryTime;

    public PayloadDumpedEvent(RawMaterial rawMaterial, String licensePlate, int warehouseNum, int warehouseDockNumber, LocalDateTime deliveryTime){
        this.rawMaterial = rawMaterial;
        this.licensePlate = licensePlate;
        this.warehouseNum = warehouseNum;
        this.warehouseDockNumber = warehouseDockNumber;
        this.deliveryTime = deliveryTime;
    }

    public PayloadDumpedEvent(){}

    public int getWarehouseNum() {
        return warehouseNum;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public LocalDateTime getDeliveryTime() {
        return deliveryTime;
    }

    public void setDeliveryTime(LocalDateTime deliveryTime) {
        this.deliveryTime = deliveryTime;
    }

    public RawMaterial getRawMaterial() {
        return rawMaterial;
    }

    public void setRawMaterial(RawMaterial rawMaterial) {
        this.rawMaterial = rawMaterial;
    }

    public void setWarehouseNum(int warehouseNum) {
        this.warehouseNum = warehouseNum;
    }

    public int getWarehouseDockNumber() {
        return warehouseDockNumber;
    }

    public void setWarehouseDockNumber(int warehouseDockNumber) {
        this.warehouseDockNumber = warehouseDockNumber;
    }
}
