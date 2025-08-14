package be.kdg.prog6.waterside.adapters.out;

import be.kdg.prog6.waterside.adapters.out.jpa.operations.inspection.InspectionJpaRepo;
import be.kdg.prog6.waterside.adapters.out.jpa.operations.inspection.InspectionOperationJpaEntity;
import be.kdg.prog6.waterside.domain.vessel.InspectionOperation;
import be.kdg.prog6.waterside.port.out.InspectionOperationQueryPort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class InspectionOperationDatabaseAdapter implements InspectionOperationQueryPort {
    private final InspectionJpaRepo inspectionOperationJpaRepository;

    public InspectionOperationDatabaseAdapter(InspectionJpaRepo inspectionOperationJpaRepository) {
        this.inspectionOperationJpaRepository = inspectionOperationJpaRepository;
    }

    @Override
    public List<InspectionOperation> getOutstandingInspections() {
        return inspectionOperationJpaRepository.findAllByCompletedFalse().stream().map(this::toDomain).toList();
    }

    private InspectionOperation toDomain(InspectionOperationJpaEntity inspectionOperationJpaEntity) {
        return new InspectionOperation(
                inspectionOperationJpaEntity.getId(),
                inspectionOperationJpaEntity.getPlannedDate(),
                inspectionOperationJpaEntity.getInspectionOfficer(),
                inspectionOperationJpaEntity.isCompleted());
    }
}
