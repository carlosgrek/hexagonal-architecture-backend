package be.kdg.prog6.landside.adapters.in.web;

import be.kdg.prog6.landside.domain.Truck;

public record TruckDTO(
        String licensePlate,
        double grossWeight,
        double tareWeight,
        double netWeight
) {
    public TruckDTO(Truck truck) {
        this(
                truck.getLicensePlate().toString(),
                truck.getGrossWeight(),
                truck.getTareWeight(),
                truck.getNetWeight()
        );
    }
}