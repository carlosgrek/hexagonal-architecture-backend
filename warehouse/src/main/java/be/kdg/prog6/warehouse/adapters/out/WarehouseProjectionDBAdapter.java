package be.kdg.prog6.warehouse.adapters.out;

import be.kdg.prog6.warehouse.adapters.in.WarehouseProjectionsRepository;
import be.kdg.prog6.warehouse.domain.RawMaterial;
import be.kdg.prog6.warehouse.domain.Warehouse;
import be.kdg.prog6.warehouse.ports.out.WarehouseProjectionPort;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class WarehouseProjectionDBAdapter implements WarehouseProjectionPort {

    private final WarehouseProjectionsRepository warehouseProjectionsRepository;

    public WarehouseProjectionDBAdapter(WarehouseProjectionsRepository warehouseProjectionsRepository) {
        this.warehouseProjectionsRepository = warehouseProjectionsRepository;
    }

    @Override
    public Optional<Warehouse> loadWarehouse(UUID warehouseUUID) {
        Optional<WarehouseProjectionJpaEntity> warehouseProjectionJpaEntity = warehouseProjectionsRepository.findByWarehouseUUID(warehouseUUID);
        if (warehouseProjectionJpaEntity.isPresent()) {
            Warehouse warehouse = new Warehouse(new Warehouse.WarehouseUUID(warehouseUUID), RawMaterial.valueOf(String.valueOf(warehouseProjectionJpaEntity.get().getRawMaterial())), new Warehouse.SellerUUID(warehouseProjectionJpaEntity.get().getSellerUUID()));
            warehouse.setInitialStorage(warehouseProjectionJpaEntity.get().getCurrentStorage());
            return Optional.of(warehouse);
        }
        return Optional.empty();

    }

    @Override
    public void saveWarehouse(Warehouse warehouse) {
        Optional<WarehouseProjectionJpaEntity> piggyBankJpaEntity = warehouseProjectionsRepository.findByWarehouseUUID(warehouse.getWarehouseUUID().uuid());
        if (piggyBankJpaEntity.isPresent()) {
            WarehouseProjectionJpaEntity toUpdate = piggyBankJpaEntity.get();
            toUpdate.setCurrentStorage(warehouse.getStorage());
            warehouseProjectionsRepository.save(toUpdate);
        } else {
            WarehouseProjectionJpaEntity toCreate = new WarehouseProjectionJpaEntity();
            toCreate.setUuid(UUID.randomUUID());
            toCreate.setWarehouseUUID(warehouse.getWarehouseUUID().uuid());
            toCreate.setSellerUUID(warehouse.getSellerUUID().uuid());
            toCreate.setCurrentStorage(warehouse.getInitialStorage());
            warehouseProjectionsRepository.save(toCreate);
        }

    }
}
