package be.kdg.prog6.landside.domain;

import be.kdg.prog6.landside.domain.truck.LicensePlate;

import java.time.LocalDateTime;
import java.util.UUID;

public class WBT {
    private final UUID uuid;
    private double startWeight;
    private double endWeight;
    private double netWeight;
    private final LocalDateTime startTime;
    private LocalDateTime endTime;
    private final LicensePlate truck;

    public WBT(UUID uuid, double startWeight, double endWeight, double netWeight, LocalDateTime startTime, LocalDateTime endTime, LicensePlate truck) {
        this.uuid = uuid;
        this.startWeight = startWeight;
        this.endWeight = endWeight;
        this.netWeight = netWeight;
        this.startTime = startTime;
        this.endTime = endTime;
        this.truck = truck;
    }

    public WBT(UUID uuid, LicensePlate licensePlate, double startWeight, LocalDateTime measureTime) {
        this.truck = licensePlate;
        this.uuid = uuid;
        this.startWeight = startWeight;
        this.startTime = measureTime;
    }


    public double getStartWeight() {
        return startWeight;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LicensePlate getTruck() {
        return truck;
    }

    public double getEndWeight() {
        return endWeight;
    }

    public double getNetWeight() {
        return netWeight;
    }

    public UUID getUuid() {
        return uuid;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setStartWeight(double startWeight) {
        this.startWeight = startWeight;
    }

    public void setEndWeight(double endWeight) {
        this.endWeight = endWeight;
    }

    public void setNetWeight(double netWeight) {
        this.netWeight = netWeight;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public void enrichWBT(double endWeight, double netWeight, LocalDateTime endTime) {
        setEndTime(endTime);
        setNetWeight(netWeight);
        setEndWeight(endWeight);
    }
}
