package be.kdg.prog6.waterside.port.in;

import be.kdg.prog6.waterside.domain.vessel.InspectionOperation;

import java.util.List;

public interface GetOutstandingInspectionsUseCase {
    List<InspectionOperation> getOutstandingInspections();
}