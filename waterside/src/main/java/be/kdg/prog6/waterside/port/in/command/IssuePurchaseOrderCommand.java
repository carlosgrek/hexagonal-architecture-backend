package be.kdg.prog6.waterside.port.in.command;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.waterside.domain.orders.PurchaseOrderLine;

import java.time.LocalDate;
import java.util.List;

public record IssuePurchaseOrderCommand(LocalDate purchaseDate, CustomerId buyerId,
                                        List<PurchaseOrderLine> purchaseOrderLines, boolean fulfilled) {
}