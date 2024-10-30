package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.Seller;

public record CreateTruckCommand(
        String licensePlate,
        Seller.SellerUUID selleruuid,
        double grossWeight,
        double tareWeight,
        double netWeight) {
}
