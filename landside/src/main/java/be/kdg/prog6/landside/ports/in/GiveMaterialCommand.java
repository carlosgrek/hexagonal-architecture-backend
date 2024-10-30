package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.Seller;

public record GiveMaterialCommand(Seller.SellerUUID sellerUUID, String licensePlate) {
}
