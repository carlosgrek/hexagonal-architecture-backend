package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.Seller;

import java.math.BigDecimal;

public interface WarehouseStorageQuery {

    BigDecimal getStorage(WarehouseStorageCommand warehouseStorageCommand);

    BigDecimal getStorageForWarehouseSeller(Seller.SellerUUID sellerUUID);
}
