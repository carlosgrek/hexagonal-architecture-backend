package be.kdg.prog6.waterside.domain.orders;

import be.kdg.prog6.common.domain.CustomerId;

import java.time.LocalDate;
import java.util.List;

public record PurchaseOrder(OrderNumber purchaseOrderNumber, LocalDate purchaseDate, CustomerId buyerId,
                            List<PurchaseOrderLine> orderLines, boolean fulfilled) {
}
