package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.vessel.InspectionOperation;
import be.kdg.prog6.waterside.port.in.GetOutstandingInspectionsUseCase;
import be.kdg.prog6.waterside.port.out.InspectionOperationQueryPort;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class GetOutstandingInspectionsUseCaseImpl implements GetOutstandingInspectionsUseCase {
    private final InspectionOperationQueryPort inspectionOperationQueryPort;

    public GetOutstandingInspectionsUseCaseImpl(InspectionOperationQueryPort inspectionOperationQueryPort) {
        this.inspectionOperationQueryPort = inspectionOperationQueryPort;
    }

    @Override
    public List<InspectionOperation> getOutstandingInspections() {
        return inspectionOperationQueryPort.getOutstandingInspections();
    }
}
