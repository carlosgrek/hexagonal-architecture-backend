package be.kdg.prog6.waterside.core;

import be.kdg.prog6.common.exception.NotFoundException;
import be.kdg.prog6.waterside.domain.orders.OrderNumber;
import be.kdg.prog6.waterside.domain.orders.ShippingOrder;
import be.kdg.prog6.waterside.domain.vessel.BunkeringOperation;
import be.kdg.prog6.waterside.domain.vessel.InspectionOperation;
import be.kdg.prog6.waterside.port.in.ManageOperationsUseCase;
import be.kdg.prog6.waterside.port.in.command.UpdateOperationCommand;
import be.kdg.prog6.waterside.port.out.LoadShippingOrderPort;
import be.kdg.prog6.waterside.port.out.SaveShippingOrderPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ManageOperationsUseCaseImpl implements ManageOperationsUseCase {
    private final LoadShippingOrderPort loadShippingOrderPort;
    private final SaveShippingOrderPort saveShippingOrderPort;

    public ManageOperationsUseCaseImpl(LoadShippingOrderPort loadShippingOrderPort, SaveShippingOrderPort saveShippingOrderPort) {
        this.loadShippingOrderPort = loadShippingOrderPort;
        this.saveShippingOrderPort = saveShippingOrderPort;
    }

    @Override
    @Transactional
    public void updateBunkerStatus(UpdateOperationCommand updateOperationCommand) {
        Optional<ShippingOrder> shippingOrderOptional = loadShippingOrderPort.findShippingOrderByPurchaseOrderNumber(updateOperationCommand.orderNumber());
        if (shippingOrderOptional.isEmpty()) {
            throw new NotFoundException("Shipping order with purchase order number " + updateOperationCommand.orderNumber() + " not found");
        }

        ShippingOrder shippingOrder = shippingOrderOptional.get();
        BunkeringOperation bunkeringOperation = shippingOrder.getBunkeringOperation();
        bunkeringOperation.setCompleted(updateOperationCommand.isCompleted());
        shippingOrder.setBunkeringOperation(bunkeringOperation);

        saveShippingOrderPort.saveShippingOrder(shippingOrder);

    }

    @Override
    @Transactional
    public void updateInspectionStatus(UpdateOperationCommand updateOperationCommand) {
        Optional<ShippingOrder> shippingOrderOptional = loadShippingOrderPort.findShippingOrderByPurchaseOrderNumber(updateOperationCommand.orderNumber());
        if (shippingOrderOptional.isEmpty()) {
            throw new NotFoundException("Shipping order with purchase order number " + updateOperationCommand.orderNumber() + " not found");
        }

        ShippingOrder shippingOrder = shippingOrderOptional.get();
        InspectionOperation inspectionOperation = shippingOrder.getInspectionOperation();
        inspectionOperation.setCompleted(updateOperationCommand.isCompleted());
        shippingOrder.setInspectionOperation(inspectionOperation);

        saveShippingOrderPort.saveShippingOrder(shippingOrder);
    }
}