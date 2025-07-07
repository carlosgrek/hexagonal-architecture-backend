package be.kdg.prog6.landside.port.in;

import be.kdg.prog6.landside.port.in.command.AssignWarehouseNumberCommand;

public interface AssignWarehouseNumberUseCase {
    void assignWarehouseNumber(AssignWarehouseNumberCommand command);
}
