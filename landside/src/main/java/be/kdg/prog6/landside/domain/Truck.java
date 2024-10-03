package be.kdg.prog6.landside.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Truck {

    private String licensePlate;

    public Truck(String licensePlate) {
        this.licensePlate = licensePlate;
    }
}
