package be.kdg.prog6.landside.adapters.out.db.warehouse;

import be.kdg.prog6.landside.domain.ActivityWindow;
import be.kdg.prog6.landside.domain.Seller;
import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.domain.WarehouseActivity;
import be.kdg.prog6.landside.events.AgendaActivityCreated;
import be.kdg.prog6.landside.ports.out.WarehouseActivityLoadPort;
import be.kdg.prog6.landside.ports.out.WarehouseLoadPort;
import be.kdg.prog6.landside.ports.out.WarehouseUpdatePort;
import be.kdg.prog6.landside.ports.out.WarehouseActivityCreatePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class WarehouseDBAdapter implements WarehouseUpdatePort, WarehouseLoadPort, WarehouseActivityLoadPort, WarehouseActivityCreatePort {

    private static final Logger LOGGER = LoggerFactory.getLogger(WarehouseDBAdapter.class);

    private final WarehouseRepository warehouseRepository;
    private final WarehouseActivityRepository warehouseActivityRepository;


    public WarehouseDBAdapter(WarehouseRepository warehouseRepository, WarehouseActivityRepository warehouseActivityRepository) {
        this.warehouseRepository = warehouseRepository;
        this.warehouseActivityRepository = warehouseActivityRepository;
    }

    @Override
    public void updateWarehouse(Warehouse warehouse) {
        WarehouseJpaEntity warehouseJpaEntity = new WarehouseJpaEntity(warehouse.getWarehouseUUID().uuid());
        warehouseJpaEntity.setSeller(warehouse.getSeller().uuid());
        warehouseJpaEntity.setBaseStorage(warehouse.getBaseStorage());
        warehouseJpaEntity.setBaseStorageDate(warehouse.getBaseStorageDate());
        warehouseRepository.save(warehouseJpaEntity);
    }

    @Override
    public Optional<Warehouse> loadWarehouseForSeller(Seller.SellerUUID sellerUUID) {
        Optional<WarehouseJpaEntity> warehouseJpaEntity = warehouseRepository.findBySeller(sellerUUID.uuid());
        if (warehouseJpaEntity.isEmpty()) {
            return Optional.empty();
        }
        Warehouse warehouse = new Warehouse(new Warehouse.WarehouseUUID(warehouseJpaEntity.get().getUuid()), new Seller.SellerUUID(warehouseJpaEntity.get().getSeller()), new ActivityWindow(), warehouseJpaEntity.get().getBaseStorage(), warehouseJpaEntity.get().getBaseStorageDate());

        List<WarehouseActivityJpaEntity> warehouseActivityJpaEntityList = null;
        if (warehouseJpaEntity.get().getBaseStorageDate() != null) {
            warehouseActivityJpaEntityList = warehouseActivityRepository.findByWarehouseAndPitGreaterThan(warehouseJpaEntity.get().getUuid(), warehouseJpaEntity.get().getBaseStorageDate());
        } else {
            warehouseActivityJpaEntityList = warehouseActivityRepository.findByWarehouse(warehouseJpaEntity.get().getUuid());
        }

        for (WarehouseActivityJpaEntity warehouseActivity : warehouseActivityJpaEntityList) {
            warehouse.addWarehouseActivity((new WarehouseActivity(warehouseActivity.getWarehouseAction(), warehouseActivity.getAmount(), warehouseActivity.getPit())));
        }
        return Optional.of(warehouse);
    }

    @Override
    public void createWarehouseActivity(Warehouse.WarehouseUUID warehouseUUID, WarehouseActivity warehouseActivity) {
        WarehouseActivityJpaEntity warehouseActivityJpaEntity = new WarehouseActivityJpaEntity();
        warehouseActivityJpaEntity.setAmount(warehouseActivity.amount());
        warehouseActivityJpaEntity.setWarehouseAction(warehouseActivity.action());
        warehouseActivityJpaEntity.setWarehouse(warehouseUUID.uuid());
        warehouseActivityJpaEntity.setPit(warehouseActivity.pit());
        warehouseActivityRepository.save(warehouseActivityJpaEntity);
    }

    @Override
    public Optional<Warehouse> loadWarehouse(UUID sellerUUID, LocalDateTime start, LocalDateTime end) {
        Optional<WarehouseJpaEntity> warehouseJpaEntity = warehouseRepository.findBySeller(sellerUUID);
        if (warehouseJpaEntity.isEmpty()) {
            return Optional.empty();
        }

        Warehouse warehouse = new Warehouse(new Warehouse.WarehouseUUID(warehouseJpaEntity.get().getUuid()), new Seller.SellerUUID(warehouseJpaEntity.get().getSeller()), new ActivityWindow());

        List<WarehouseActivityJpaEntity> warehouseActivityList = warehouseActivityRepository.findByWarehouseAndPitBetween(warehouseJpaEntity.get().getUuid(), start, end);
        for (WarehouseActivityJpaEntity warehouseActivity : warehouseActivityList) {
            warehouse.addWarehouseActivity(new WarehouseActivity(warehouseActivity.getWarehouseAction(), warehouseActivity.getAmount(), warehouseActivity.getPit()));
        }
        return Optional.of(warehouse);
    }

    @EventListener
    public void createSnapshot(AgendaActivityCreated event) {
        LOGGER.info("Creating Snapshot");
        Optional<Warehouse> optionalWarehouse = this.loadWarehouseForSeller(new Seller.SellerUUID(event.sellerUUID()));
        if (optionalWarehouse.isPresent()) {
            Warehouse warehouse = optionalWarehouse.get();
            warehouse.snapshotStorage();
            this.updateWarehouse(warehouse);
        }
    }


}
