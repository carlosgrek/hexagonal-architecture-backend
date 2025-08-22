package be.kdg.prog6.waterside.stub;

import be.kdg.prog6.waterside.core.MatchPOWithSOUseCaseImpl;
import be.kdg.prog6.waterside.domain.orders.OrderNumber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class MatchPOWithSOUseCaseImplStubTest {

    private MatchPOWithSOUseCaseImpl matchPOWithSOUseCase;


    @BeforeEach
    public void setUp() {
        matchPOWithSOUseCase = new MatchPOWithSOUseCaseImpl(new LoadShippingOrderStub(), new LoadPurchaseOrderPortStub());
    }

    @Test
    void shouldMatchPOWithSO() {
        // act
        boolean isMatching = matchPOWithSOUseCase.isSOMatchingWithPO(
                LoadPurchaseOrderPortStub.purchaseOrderNumber, LoadShippingOrderStub.purchaseOrderNumber
        );

        // assert
        assertTrue(isMatching, "The purchase order should match the shipping order!");
    }

    @Test
    void shouldNotMatchWhenShippingOrderNotFound() {
        // arrange
        OrderNumber nonMatchingShippingOrder = new OrderNumber(UUID.randomUUID());

        // act
        boolean isMatching = matchPOWithSOUseCase.isSOMatchingWithPO(
                LoadPurchaseOrderPortStub.purchaseOrderNumber, nonMatchingShippingOrder
        );

        // assert
        assertFalse(isMatching, "The purchase order should not match a non-existent shipping order!");
    }

    @Test
    void shouldNotMatchWhenPurchaseOrderNotFound() {
        // arrange
        OrderNumber nonMatchingPurchaseOrder = new OrderNumber(UUID.randomUUID());

        // act
        boolean isMatching = matchPOWithSOUseCase.isSOMatchingWithPO(
                nonMatchingPurchaseOrder, LoadShippingOrderStub.purchaseOrderNumber
        );

        // assert
        assertFalse(isMatching, "The shipping order should not match a non-existent purchase order!");
    }

}
