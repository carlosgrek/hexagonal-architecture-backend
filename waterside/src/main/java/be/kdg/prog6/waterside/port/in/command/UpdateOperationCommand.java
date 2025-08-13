package be.kdg.prog6.waterside.port.in.command;

import be.kdg.prog6.waterside.domain.orders.OrderNumber;

public record UpdateOperationCommand(OrderNumber orderNumber, boolean isCompleted) {
}