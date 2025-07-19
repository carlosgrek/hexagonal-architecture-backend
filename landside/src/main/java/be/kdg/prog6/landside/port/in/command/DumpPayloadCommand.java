package be.kdg.prog6.landside.port.in.command;

import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.landside.domain.truck.LicensePlate;

public record DumpPayloadCommand(RawMaterial rawMaterial, LicensePlate licensePlate, int warehouseNumber,
                                 int dockNumber) {


}
