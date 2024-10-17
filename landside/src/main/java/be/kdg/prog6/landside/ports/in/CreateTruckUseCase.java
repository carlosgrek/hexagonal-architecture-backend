package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.Truck;

public interface CreateTruckUseCase {
    Truck createTruck(CreateTruckCommand createTruckCommand);
}
