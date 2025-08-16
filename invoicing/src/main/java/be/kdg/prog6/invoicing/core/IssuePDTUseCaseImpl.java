package be.kdg.prog6.invoicing.core;

import be.kdg.prog6.invoicing.domain.PDT;
import be.kdg.prog6.invoicing.port.in.IssuePDTUseCase;
import be.kdg.prog6.invoicing.port.in.command.CreatePDTCommand;
import be.kdg.prog6.invoicing.port.in.command.EnrichPDTCommand;
import be.kdg.prog6.invoicing.port.out.LoadPDTPort;
import be.kdg.prog6.invoicing.port.out.SavePDTPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class IssuePDTUseCaseImpl implements IssuePDTUseCase {
    private final SavePDTPort savePDTPort;
    private final LoadPDTPort loadPDTPort;
    private static final Logger LOGGER = LoggerFactory.getLogger(IssuePDTUseCaseImpl.class);

    public IssuePDTUseCaseImpl(SavePDTPort savePDTPort, LoadPDTPort loadPDTPort) {
        this.savePDTPort = savePDTPort;
        this.loadPDTPort = loadPDTPort;
    }

    @Override
    public void createPDT(CreatePDTCommand command) {
        PDT pdt = new PDT(
                UUID.randomUUID(),
                command.rawMaterial(),
                command.deliveryTime(),
                command.warehouseNumber(),
                command.dockNumber(),
                command.licensePlate()
        );

        savePDTPort.savePDT(pdt);

        LOGGER.info("Issued pdt {} {} {} {}",
                pdt.getRawMaterial().getName(),
                pdt.getWarehouseNumber(),
                pdt.getWarehouseConveyorBeltNumber(),
                pdt.getDeliveryTime());
    }

    @Override
    public void updatePDT(EnrichPDTCommand command) {
        PDT pdt = loadPDTPort.loadPDTForUpdate(command.truckLicensePlate(), command.materialWeightTime());
        pdt.setRecordedWeight(command.netMaterialWeight());
        LOGGER.info("NEW WEIGHT: {}", pdt.getRecordedWeight());
        savePDTPort.savePDT(pdt);

        LOGGER.info("Updated pdt");
    }
}