package be.kdg.prog6.waterside.port.in;

import be.kdg.prog6.waterside.port.in.command.InputShippingOrderCommand;

public interface InputShippingOrderUseCase {
    void inputShippingOrder(InputShippingOrderCommand command);
}