package be.kdg.prog6.landside.port.in;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.landside.domain.truck.LicensePlate;
import be.kdg.prog6.landside.port.in.command.CreateWBTCommand;

public interface WeightTruckUseCase {
    void weightTruckBeforeDumpingMaterial(CreateWBTCommand command);
    void weightTruckAfterDumpingMaterial(LicensePlate licensePlate, RawMaterial rawMaterial, CustomerId customerId);
}
