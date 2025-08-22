package be.kdg.prog6.waterside.adapters.in.mapper;

import be.kdg.prog6.waterside.adapters.in.dto.PurchaseOrderDetailsDTO;
import be.kdg.prog6.waterside.domain.orders.PurchaseOrder;
import org.springframework.stereotype.Component;

@Component
public class PurchaseOrderMapper {
    public PurchaseOrderDetailsDTO toDTO(PurchaseOrder purchaseOrder) {
        return new PurchaseOrderDetailsDTO(
                purchaseOrder.purchaseOrderNumber(),
                purchaseOrder.purchaseDate(),
                purchaseOrder.buyerId(),
                purchaseOrder.orderLines(),
                purchaseOrder.fulfilled()
        );
    }
}

