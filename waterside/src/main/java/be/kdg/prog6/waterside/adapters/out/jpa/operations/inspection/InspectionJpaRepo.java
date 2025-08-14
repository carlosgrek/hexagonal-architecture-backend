package be.kdg.prog6.waterside.adapters.out.jpa.operations.inspection;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface InspectionJpaRepo extends JpaRepository<InspectionOperationJpaEntity, UUID> {
    List<InspectionOperationJpaEntity> findAllByCompletedFalse();
}