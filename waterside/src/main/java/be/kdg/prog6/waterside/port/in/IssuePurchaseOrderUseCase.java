package be.kdg.prog6.waterside.port.in;

import be.kdg.prog6.waterside.port.in.command.IssuePurchaseOrderCommand;

public interface IssuePurchaseOrderUseCase {
    void issuePurchaseOrder(IssuePurchaseOrderCommand command);
}