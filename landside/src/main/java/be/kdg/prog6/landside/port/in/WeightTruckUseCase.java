package be.kdg.prog6.landside.port.in;

import be.kdg.prog6.landside.port.in.command.CreateWBTCommand;

public interface WeightTruckUseCase {
    void weightTruckBeforeDumpingMaterial(CreateWBTCommand command);
}
