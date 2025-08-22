package be.kdg.prog6.waterside.mock;

import be.kdg.prog6.waterside.TestId;
import be.kdg.prog6.waterside.core.ManageOperationsUseCaseImpl;
import be.kdg.prog6.waterside.domain.orders.ShippingOrder;
import be.kdg.prog6.waterside.domain.vessel.BunkeringOperation;
import be.kdg.prog6.waterside.domain.vessel.InspectionOperation;
import be.kdg.prog6.waterside.port.in.command.UpdateOperationCommand;
import be.kdg.prog6.waterside.port.out.BunkeringOperationsQueryPort;
import be.kdg.prog6.waterside.port.out.LoadShippingOrderPort;
import be.kdg.prog6.waterside.port.out.SaveShippingOrderPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class ManageOperationsUseCaseImplMockTest {

    private LoadShippingOrderPort loadShippingOrderPort;

    private SaveShippingOrderPort saveShippingOrderPort;

    private ManageOperationsUseCaseImpl manageOperationsUseCase;


    @BeforeEach
    void setUp() {
        loadShippingOrderPort = mock(LoadShippingOrderPort.class);
        saveShippingOrderPort = mock(SaveShippingOrderPort.class);
        manageOperationsUseCase = new ManageOperationsUseCaseImpl(loadShippingOrderPort, saveShippingOrderPort);
    }

    @Test
    void shouldSetBunkeringAsCompleted() {
        // arrange
        ShippingOrder shippingOrder = mock(ShippingOrder.class);
        BunkeringOperation bunkeringOperation = mock(BunkeringOperation.class);
        when(shippingOrder.getBunkeringOperation()).thenReturn(bunkeringOperation);

        final UpdateOperationCommand command =
                new UpdateOperationCommand(TestId.PURCHASE_ORDER_NUMBER, true);

        when(loadShippingOrderPort
                .findShippingOrderByPurchaseOrderNumber(TestId.PURCHASE_ORDER_NUMBER))
                .thenReturn(Optional.of(shippingOrder)
                );

        // act
        manageOperationsUseCase.updateBunkerStatus(command);

        // assert
        verify(bunkeringOperation).setCompleted(command.isCompleted());

        ArgumentCaptor<ShippingOrder> captor = ArgumentCaptor.forClass(ShippingOrder.class);
        verify(saveShippingOrderPort).saveShippingOrder(captor.capture());
        assertEquals(captor.getValue(), shippingOrder);
    }

    @Test
    void shouldSetInspectionAsCompleted() {
        // arrange
        ShippingOrder shippingOrder = mock(ShippingOrder.class);
        InspectionOperation inspectionOperation = mock(InspectionOperation.class);
        when(shippingOrder.getInspectionOperation()).thenReturn(inspectionOperation);

        final UpdateOperationCommand command =
                new UpdateOperationCommand(TestId.PURCHASE_ORDER_NUMBER, true);

        when(loadShippingOrderPort
                .findShippingOrderByPurchaseOrderNumber(TestId.PURCHASE_ORDER_NUMBER))
                .thenReturn(Optional.of(shippingOrder));

        // act
        manageOperationsUseCase.updateInspectionStatus(command);

        // assert
        verify(inspectionOperation).setCompleted(command.isCompleted());

        ArgumentCaptor<ShippingOrder> captor = ArgumentCaptor.forClass(ShippingOrder.class);
        verify(saveShippingOrderPort).saveShippingOrder(captor.capture());

        assertEquals(captor.getValue(), shippingOrder);
    }

}