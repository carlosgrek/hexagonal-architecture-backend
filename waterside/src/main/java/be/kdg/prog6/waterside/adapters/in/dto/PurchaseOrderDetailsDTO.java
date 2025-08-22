package be.kdg.prog6.waterside.adapters.in.dto;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.waterside.domain.orders.OrderNumber;
import be.kdg.prog6.waterside.domain.orders.PurchaseOrderLine;

import java.time.LocalDate;
import java.util.List;

public class PurchaseOrderDetailsDTO {
    private OrderNumber purchaseOrderNumber;
    private LocalDate purchaseDate;
    private CustomerId buyerId;
    private List<PurchaseOrderLine> orderLines;
    private boolean fulfilled;

    public PurchaseOrderDetailsDTO(OrderNumber purchaseOrderNumber, LocalDate purchaseDate, CustomerId buyerId, List<PurchaseOrderLine> orderLines, boolean fulfilled) {
        this.purchaseOrderNumber = purchaseOrderNumber;
        this.purchaseDate = purchaseDate;
        this.buyerId = buyerId;
        this.orderLines = orderLines;
        this.fulfilled = fulfilled;
    }

    public PurchaseOrderDetailsDTO() {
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

    public List<PurchaseOrderLine> getOrderLines() {
        return orderLines;
    }

    public void setOrderLines(List<PurchaseOrderLine> orderLines) {
        this.orderLines = orderLines;
    }

    public OrderNumber getPurchaseOrderNumber() {
        return purchaseOrderNumber;
    }

    public void setPurchaseOrderNumber(OrderNumber purchaseOrderNumber) {
        this.purchaseOrderNumber = purchaseOrderNumber;
    }

    public boolean isFulfilled() {
        return fulfilled;
    }

    public void setFulfilled(boolean fulfilled) {
        this.fulfilled = fulfilled;
    }
}