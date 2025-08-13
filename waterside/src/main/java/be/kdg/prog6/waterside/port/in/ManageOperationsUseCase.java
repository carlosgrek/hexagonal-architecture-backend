package be.kdg.prog6.waterside.port.in;

import be.kdg.prog6.waterside.port.in.command.UpdateOperationCommand;

public interface ManageOperationsUseCase {
    void updateBunkerStatus(UpdateOperationCommand updateOperationCommand);
    void updateInspectionStatus(UpdateOperationCommand updateOperationCommand);
}