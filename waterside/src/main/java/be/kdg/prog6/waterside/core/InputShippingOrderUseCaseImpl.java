package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.orders.ShippingOrder;
import be.kdg.prog6.waterside.port.in.InputShippingOrderUseCase;
import be.kdg.prog6.waterside.port.in.command.InputShippingOrderCommand;
import be.kdg.prog6.waterside.port.out.BunkeringOperationsQueryPort;
import be.kdg.prog6.waterside.port.out.SaveShippingOrderPort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Map;

@Service
public class InputShippingOrderUseCaseImpl implements InputShippingOrderUseCase {
    private final SaveShippingOrderPort saveShippingOrderPort;
    private final BunkeringOperationsQueryPort bunkeringOperationsQueryPort;

    public InputShippingOrderUseCaseImpl(SaveShippingOrderPort saveShippingOrderPort, BunkeringOperationsQueryPort bunkeringOperationsQueryPort) {
        this.saveShippingOrderPort = saveShippingOrderPort;
        this.bunkeringOperationsQueryPort = bunkeringOperationsQueryPort;
    }

    @Override
    public void inputShippingOrder(InputShippingOrderCommand command) {
        ShippingOrder shippingOrder = new ShippingOrder(
                command.purchaseOrderNumber(),
                command.vesselNumber(),
                command.estimatedArrivalDate(),
                command.estimatedDepartureDate()
        );

        shippingOrder.planInspectionOperation();

        LocalDate estimatedArrivalDate = shippingOrder.getEstimatedArrivalDate();
        LocalDate estimatedDepartureDate = shippingOrder.getEstimatedDepartureDate();

        Map<LocalDate, Long> bunkeringCountsByDate = bunkeringOperationsQueryPort.getBunkeringOperationsCountByDateRange(estimatedArrivalDate, estimatedDepartureDate);

        shippingOrder.planBunkeringOperation(bunkeringCountsByDate);

        saveShippingOrderPort.saveShippingOrder(shippingOrder);
    }
}