package be.kdg.prog6.landside.adapters.out.rabbitmq;

import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.common.event.PayloadDumpedEvent;
import be.kdg.prog6.common.event.PayloadWeightedEvent;
import be.kdg.prog6.landside.domain.truck.LicensePlate;
import be.kdg.prog6.landside.port.out.PayloadMessagesPublisherPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Component
public class LandsideMessagingPublisher implements PayloadMessagesPublisherPort {
    private static final Logger LOGGER = LoggerFactory.getLogger(LandsideMessagingPublisher.class);
    private static final String EXCHANGE_NAME = "landside_events";
    private final RabbitTemplate rabbitTemplate;

    public LandsideMessagingPublisher(final RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void publishPayloadDumpedEvent(RawMaterial rawMaterial, LicensePlate licensePlate, int warehouseNumber, int warehouseDockNumber, LocalDateTime deliveryTime) {
        String routingKey = "warehouse." + warehouseNumber + ".dock." + warehouseDockNumber + ".materials.dumped";
        LOGGER.info("Notifying RabbitMQ for truck offloading material routing key {}", routingKey);
        rabbitTemplate.convertAndSend(
                EXCHANGE_NAME,
                routingKey,
                new PayloadDumpedEvent(
                        rawMaterial,
                        licensePlate.licensePlate(),
                        warehouseNumber,
                        warehouseDockNumber,
                        deliveryTime));
    }

    @Override
    public void publishPayloadWeightedEvent(int warehouseNumber, LicensePlate licensePlate, double weight, LocalDateTime weightingTime) {
        String formattedWeight = String.format("%.2f", weight).replace(".", "_");
        String routingKey = "truck." + licensePlate + ".material.weight." + formattedWeight;
        BigDecimal roundedWeight = BigDecimal.valueOf(weight).setScale(2, RoundingMode.HALF_UP);
        LOGGER.info("Notifying RabbitMq for material weighted event with routing key: {}", routingKey);
        rabbitTemplate.convertAndSend(EXCHANGE_NAME, routingKey, new PayloadWeightedEvent(licensePlate.licensePlate(), roundedWeight.doubleValue(), weightingTime, warehouseNumber));
    }

}
