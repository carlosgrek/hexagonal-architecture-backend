package be.kdg.prog6.landside.port.out;

import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.landside.domain.truck.LicensePlate;

import java.time.LocalDateTime;

public interface PayloadMessagesPublisherPort {
    void publishPayloadDumpedEvent(RawMaterial rawMaterial, LicensePlate licensePlate, int warehouseNumber, int warehouseDockNumber, LocalDateTime deliveryTime);
    void publishPayloadWeightedEvent(int warehouseNumber, LicensePlate licensePlate, double weight, LocalDateTime weightingTime);
}
