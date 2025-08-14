package be.kdg.prog6.waterside.port.out;

import be.kdg.prog6.waterside.domain.vessel.InspectionOperation;

import java.util.List;

public interface InspectionOperationQueryPort {
    List<InspectionOperation> getOutstandingInspections();
}