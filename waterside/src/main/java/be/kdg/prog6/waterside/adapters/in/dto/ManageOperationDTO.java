package be.kdg.prog6.waterside.adapters.in.dto;

import be.kdg.prog6.waterside.domain.orders.OrderNumber;

public class ManageOperationDTO {
    private OrderNumber orderNumber;
    private boolean isCompleted;

    public ManageOperationDTO(OrderNumber orderNumber, boolean isCompleted) {
        this.orderNumber = orderNumber;
        this.isCompleted = isCompleted;
    }

    public ManageOperationDTO() {
    }

    public OrderNumber getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(OrderNumber orderNumber) {
        this.orderNumber = orderNumber;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    @Override
    public String toString() {
        return "ManageOperationDTO{" +
                "orderNumber=" + orderNumber +
                ", isCompleted=" + isCompleted +
                '}';
    }
}