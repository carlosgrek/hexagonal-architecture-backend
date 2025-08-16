package be.kdg.prog6.invoicing.adapters.out;

import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.invoicing.adapters.out.jpa.pdt.PDTJpaEntity;
import be.kdg.prog6.invoicing.adapters.out.jpa.pdt.PDTJpaRepository;
import be.kdg.prog6.invoicing.domain.PDT;
import be.kdg.prog6.invoicing.port.out.LoadPDTPort;
import be.kdg.prog6.invoicing.port.out.SavePDTPort;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class InvoiceDatabaseAdapter implements SavePDTPort, LoadPDTPort {
    private final PDTJpaRepository pdtJpaRepository;

    public InvoiceDatabaseAdapter(PDTJpaRepository pdtJpaRepository) {
        this.pdtJpaRepository = pdtJpaRepository;
    }

    @Override
    public PDT savePDT(PDT pdt) {
        PDTJpaEntity pdtJpaEntity = new PDTJpaEntity(
                pdt.getPdtId(),
                pdt.getRawMaterial().getName(),
                pdt.getWarehouseNumber(),
                pdt.getWarehouseConveyorBeltNumber(),
                pdt.getDeliveryTime(),
                pdt.getLicensePlate(),
                pdt.getRecordedWeight()
        );

        return toPDT(pdtJpaRepository.save(pdtJpaEntity));
    }

    @Override
    public PDT loadPDTForUpdate(String licensePlate, LocalDateTime time) {
        PDTJpaEntity pdtToUpdate = pdtJpaRepository.findMostRecentPDTByLicensePlateAndTime(licensePlate, time);
        return toPDT(pdtToUpdate);
    }


    private PDT toPDT(PDTJpaEntity pdtJpaEntity) {
        return new PDT(
                pdtJpaEntity.getPdtId(),
                new RawMaterial(pdtJpaEntity.getRawMaterial()),
                pdtJpaEntity.getTime(),
                pdtJpaEntity.getDockNumber(),
                pdtJpaEntity.getWarehouseNumber(),
                (pdtJpaEntity.getRecordedWeight()),
                pdtJpaEntity.getLicensePlate()
        );
    }
}
