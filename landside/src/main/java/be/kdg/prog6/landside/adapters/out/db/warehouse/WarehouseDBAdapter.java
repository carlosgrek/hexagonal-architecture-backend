package be.kdg.prog6.landside.adapters.out.db.warehouse;

import be.kdg.prog6.landside.domain.RawMaterial;
import be.kdg.prog6.landside.domain.Seller;
import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.ports.out.WarehouseLoadPort;
import be.kdg.prog6.landside.ports.out.WarehouseUpdatePort;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class WarehouseDBAdapter implements WarehouseUpdatePort, WarehouseLoadPort {

    private final WarehouseRepository warehouseRepository;

    public WarehouseDBAdapter(WarehouseRepository warehouseRepository) {
        this.warehouseRepository = warehouseRepository;
    }

    @Override
    public void updateWarehouse(Warehouse warehouse) {
        WarehouseJpaEntity warehouseJpaEntity = new WarehouseJpaEntity(warehouse.getWarehouseUUID().uuid());
        warehouseJpaEntity.setSellerUUID(warehouse.getSellerUUID().uuid());
        warehouseJpaEntity.setCurrentStorage(warehouse.getCurrentStorage());
        warehouseJpaEntity.setRawMaterial(warehouse.getRawMaterial());
        warehouseRepository.save(warehouseJpaEntity);
    }

    @Override
    public Optional<Warehouse> findBySellerUUIDAndRawMaterial(UUID sellerUUID, RawMaterial rawMaterial) {
        Optional<WarehouseJpaEntity> warehouseJpaEntity = warehouseRepository.findBySellerUUIDAndRawMaterial(sellerUUID, rawMaterial);
        return warehouseJpaEntity.map(this::toWarehouse);
    }

    @Override
    public Optional<Warehouse> loadWarehouse(UUID warehouseUUID) {
        Optional<WarehouseJpaEntity> warehouseJpaEntity = warehouseRepository.findWarehouseJpaEntityByWarehouseUUID(warehouseUUID);
        return warehouseJpaEntity.map(this::toWarehouse);
    }

    private Warehouse toWarehouse(WarehouseJpaEntity entity) {
        Warehouse warehouse = new Warehouse(
                new Warehouse.WarehouseUUID(entity.getWarehouseUUID()),
                new Seller.SellerUUID(entity.getSellerUUID()),
                entity.getRawMaterial()
        );
        warehouse.setCurrentStorage(entity.getCurrentStorage());
        return warehouse;
    }

}
