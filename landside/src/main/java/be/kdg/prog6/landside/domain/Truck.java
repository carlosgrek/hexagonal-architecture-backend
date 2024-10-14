package be.kdg.prog6.landside.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Truck {

    private String licensePlate;
    private double tareWeight;

    public Truck(String licensePlate, double tareWeight) {
        this.licensePlate = licensePlate;
        this.tareWeight = tareWeight;
    }

    public double calculateNetWeight(double grossWeight) {
        return grossWeight - this.tareWeight;
    }
}