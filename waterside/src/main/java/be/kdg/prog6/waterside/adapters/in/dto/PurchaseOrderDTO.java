package be.kdg.prog6.waterside.adapters.in.dto;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.waterside.domain.orders.PurchaseOrderLine;

import java.time.LocalDate;
import java.util.List;

public class PurchaseOrderDTO {
    private LocalDate purchaseDate;
    private CustomerId buyerId;
    private List<PurchaseOrderLine> purchaseOrderLines;

    public PurchaseOrderDTO(LocalDate purchaseDate, CustomerId buyerId, List<PurchaseOrderLine> purchaseOrderLines) {
        this.purchaseDate = purchaseDate;
        this.buyerId = buyerId;
        this.purchaseOrderLines = purchaseOrderLines;
    }

    public PurchaseOrderDTO() {
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public CustomerId getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(CustomerId buyerId) {
        this.buyerId = buyerId;
    }

    public List<PurchaseOrderLine> getPurchaseOrderLines() {
        return purchaseOrderLines;
    }

    public void setPurchaseOrderLines(List<PurchaseOrderLine> purchaseOrderLines) {
        this.purchaseOrderLines = purchaseOrderLines;
    }
}