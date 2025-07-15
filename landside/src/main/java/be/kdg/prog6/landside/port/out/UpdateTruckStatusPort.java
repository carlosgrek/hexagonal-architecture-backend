package be.kdg.prog6.landside.port.out;

import be.kdg.prog6.landside.domain.truck.Truck;

@FunctionalInterface
public interface UpdateTruckStatusPort {
    void updateTruckStatus(Truck truck);
}
