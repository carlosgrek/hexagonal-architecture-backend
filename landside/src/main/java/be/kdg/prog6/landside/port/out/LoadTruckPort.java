package be.kdg.prog6.landside.port.out;

import be.kdg.prog6.landside.domain.truck.LicensePlate;
import be.kdg.prog6.landside.domain.truck.Truck;

import java.util.List;
import java.util.Optional;

public interface LoadTruckPort {
    Optional<Truck> getTruckByLicensePlate(LicensePlate licensePlate);
    List<Truck> getAllTrucks();
}