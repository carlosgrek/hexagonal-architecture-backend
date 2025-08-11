package be.kdg.prog6.common.event;

public record WarehouseActivityCreatedEvent(int warehouseNumber, StockActivityType eventType, double weight) {
}
