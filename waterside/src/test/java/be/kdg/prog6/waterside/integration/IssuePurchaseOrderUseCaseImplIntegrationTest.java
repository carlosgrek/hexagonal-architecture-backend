package be.kdg.prog6.waterside.integration;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.waterside.TestId;
import be.kdg.prog6.waterside.adapters.out.jpa.purchaseOrder.PurchaseOrderJpaEntity;
import be.kdg.prog6.waterside.adapters.out.jpa.purchaseOrder.PurchaseOrderJpaRepository;
import be.kdg.prog6.waterside.domain.orders.PurchaseOrder;
import be.kdg.prog6.waterside.port.in.IssuePurchaseOrderUseCase;
import be.kdg.prog6.waterside.port.in.command.IssuePurchaseOrderCommand;
import be.kdg.prog6.waterside.domain.orders.PurchaseOrderLine;
import be.kdg.prog6.waterside.port.out.LoadPurchaseOrderPort;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class IssuePurchaseOrderUseCaseImplIntegrationTest extends AbstractDatabaseTest {
    @Autowired
    private IssuePurchaseOrderUseCase useCase;

    @Autowired
    PurchaseOrderJpaRepository purchaseOrderJpaRepository;

    @Test
    void shouldIssuePurchaseOrder() {
        // arrange
        purchaseOrderJpaRepository.save(new PurchaseOrderJpaEntity(
                TestId.NEW_SHIPPING_ORDER_NUMBER.orderId()));

        IssuePurchaseOrderCommand command = new IssuePurchaseOrderCommand(
                LocalDate.now(),
                new CustomerId(UUID.randomUUID()),
                List.of(
                        new PurchaseOrderLine(new RawMaterial("cement"), 10.5, BigDecimal.valueOf(95.00)),
                        new PurchaseOrderLine(new RawMaterial("slag"), 5.0, BigDecimal.valueOf(160.00))
                ),
                false
        );

        // act
        useCase.issuePurchaseOrder(command);

        // assert
        final PurchaseOrderJpaEntity purchaseOrderJpaEntity =
                purchaseOrderJpaRepository.findByPurchaseOrderNumber(TestId.NEW_SHIPPING_ORDER_NUMBER.orderId());

        assertNotNull(purchaseOrderJpaEntity);
//        assertEquals(purchaseOrderJpaEntity.getPurchaseOrderLines().size(), command.purchaseOrderLines().size());
    }
}