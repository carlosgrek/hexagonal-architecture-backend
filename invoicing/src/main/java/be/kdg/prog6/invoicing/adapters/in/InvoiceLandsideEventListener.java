package be.kdg.prog6.invoicing.adapters.in;

import be.kdg.prog6.common.event.PayloadWeightedEvent;
import be.kdg.prog6.common.event.PayloadDumpedEvent;
import be.kdg.prog6.invoicing.port.in.IssuePDTUseCase;
import be.kdg.prog6.invoicing.port.in.command.CreatePDTCommand;
import be.kdg.prog6.invoicing.port.in.command.EnrichPDTCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class InvoiceLandsideEventListener {
    private static final String PAYLOAD_DUMPED_QUEUE = "payload_dumped_queue";
    private static final String MATERIAL_WEIGHTED_QUEUE = "material_weighted_queue";
    private final IssuePDTUseCase issuePDTUseCase;
    private static final Logger LOGGER = LoggerFactory.getLogger(InvoiceLandsideEventListener.class);

    public InvoiceLandsideEventListener(IssuePDTUseCase issuePDTUseCase) {
        this.issuePDTUseCase = issuePDTUseCase;
    }

    @RabbitListener(queues = PAYLOAD_DUMPED_QUEUE, containerFactory = "rabbitListenerContainerFactory")
    public void createPDT(PayloadDumpedEvent payloadDumpedEvent) {
        CreatePDTCommand command = new CreatePDTCommand(
                payloadDumpedEvent.getLicensePlate(),
                payloadDumpedEvent.getRawMaterial(),
                payloadDumpedEvent.getWarehouseDockNumber(),
                payloadDumpedEvent.getWarehouseDockNumber(),
                payloadDumpedEvent.getDeliveryTime()
        );

        issuePDTUseCase.createPDT(command);
    }

    @RabbitListener(queues = MATERIAL_WEIGHTED_QUEUE)
    public void updatePDT(PayloadWeightedEvent payloadWeightedEvent) {
        EnrichPDTCommand command = new EnrichPDTCommand(
                payloadWeightedEvent.getTruckLicensePlate(),
                payloadWeightedEvent.getNetMaterialWeight(),
                payloadWeightedEvent.getMaterialWeightTime()
        );
        LOGGER.info("Updating PDT with {} weight", payloadWeightedEvent.getNetMaterialWeight());
        issuePDTUseCase.updatePDT(command);
    }
}
