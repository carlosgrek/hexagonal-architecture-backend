package be.kdg.prog6.landside.adapters.in.web;

import be.kdg.prog6.landside.domain.RawMaterial;
import be.kdg.prog6.landside.domain.Truck;

import java.util.UUID;

public record TruckDTO(
        String licensePlate,
        UUID selleruuid,
        RawMaterial rawMaterial,
        double grossWeight,
        double tareWeight,
        double netWeight
) {
    public TruckDTO(Truck truck) {
        this(
                truck.getLicensePlate(),
                truck.getSellerUUID().uuid(),
                truck.getRawMaterial(),
                truck.getGrossWeight(),
                truck.getTareWeight(),
                truck.getNetWeight()
        );
    }
}