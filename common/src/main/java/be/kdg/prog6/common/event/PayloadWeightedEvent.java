package be.kdg.prog6.common.event;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;

import java.time.LocalDateTime;

public class PayloadWeightedEvent {
    private String truckLicensePlate;
    private double netMaterialWeight;
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime materialWeightTime;
    private int warehouseNum;

    public PayloadWeightedEvent(String truckLicensePlate, double netMaterialWeight, LocalDateTime materialWeightTime, int warehouseNum) {
        this.truckLicensePlate = truckLicensePlate;
        this.netMaterialWeight = netMaterialWeight;
        this.materialWeightTime = materialWeightTime;
        this.warehouseNum = warehouseNum;
    }

    public PayloadWeightedEvent(){}

    public String getTruckLicensePlate() {
        return truckLicensePlate;
    }

    public void setTruckLicensePlate(String truckLicensePlate) {
        this.truckLicensePlate = truckLicensePlate;
    }

    public double getNetMaterialWeight() {
        return netMaterialWeight;
    }

    public void setNetMaterialWeight(double netMaterialWeight) {
        this.netMaterialWeight = netMaterialWeight;
    }

    public LocalDateTime getMaterialWeightTime() {
        return materialWeightTime;
    }

    public void setMaterialWeightTime(LocalDateTime materialWeightTime) {
        this.materialWeightTime = materialWeightTime;
    }

    public int getWarehouseNum() {
        return warehouseNum;
    }

    public void setWarehouseNum(int warehouseNum) {
        this.warehouseNum = warehouseNum;
    }
}
