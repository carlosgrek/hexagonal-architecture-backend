package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.Seller;
import be.kdg.prog6.landside.domain.Warehouse;

import java.util.Optional;

public interface WarehouseLoadPort {

    Optional<Warehouse> loadWarehouseForSeller(Seller.SellerUUID sellerUUID);

}
