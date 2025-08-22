package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.orders.OrderNumber;
import be.kdg.prog6.waterside.domain.orders.PurchaseOrder;
import be.kdg.prog6.waterside.port.in.IssuePurchaseOrderUseCase;
import be.kdg.prog6.waterside.port.in.command.IssuePurchaseOrderCommand;
import be.kdg.prog6.waterside.port.out.SavePurchaseOrderPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class IssuePurchaseOrderUseCaseImpl implements IssuePurchaseOrderUseCase {
    private final SavePurchaseOrderPort savePurchaseOrderPort;
    private final static Logger logger = LoggerFactory.getLogger(IssuePurchaseOrderUseCaseImpl.class);

    public IssuePurchaseOrderUseCaseImpl(SavePurchaseOrderPort savePurchaseOrderPort) {
        this.savePurchaseOrderPort = savePurchaseOrderPort;
    }

    @Override
    public void issuePurchaseOrder(IssuePurchaseOrderCommand command) {
        PurchaseOrder purchaseOrder = new PurchaseOrder(
                new OrderNumber(UUID.randomUUID()),
                command.purchaseDate(),
                command.buyerId(),
                command.purchaseOrderLines(),
                command.fulfilled());

        savePurchaseOrderPort.savePO(purchaseOrder);
        logger.info("Purchase order with number {} has been saved", purchaseOrder.purchaseOrderNumber().orderId());
    }
}
