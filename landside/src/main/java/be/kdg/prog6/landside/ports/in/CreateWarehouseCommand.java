package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.RawMaterial;
import be.kdg.prog6.landside.domain.Seller;

public record CreateWarehouseCommand(
        Seller.SellerUUID selleruuid,
        RawMaterial rawMaterial
        ) {
}
