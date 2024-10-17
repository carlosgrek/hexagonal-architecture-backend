package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.Truck;

import java.util.List;
import java.util.Optional;

public interface TruckLoadPort {

    List<Truck> getAll();

    Optional<Truck> findByLicensePlate(String licensePlate);
}
