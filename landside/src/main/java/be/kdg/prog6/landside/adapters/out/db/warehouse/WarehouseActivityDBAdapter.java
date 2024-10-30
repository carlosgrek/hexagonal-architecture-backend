package be.kdg.prog6.landside.adapters.out.db.warehouse;

import be.kdg.prog6.landside.domain.WarehouseActivity;
import be.kdg.prog6.landside.ports.out.WarehouseActivityPort;
import org.springframework.stereotype.Repository;

@Repository
public class WarehouseActivityDBAdapter implements WarehouseActivityPort {

    private final WarehouseActivityRepository warehouseActivityRepository;

    public WarehouseActivityDBAdapter(WarehouseActivityRepository warehouseActivityRepository) {
        this.warehouseActivityRepository = warehouseActivityRepository;
    }

    @Override
    public void saveState(WarehouseActivity warehouseActivity) {
        WarehouseActivityJpaEntity warehouseActivityJpaEntity = new WarehouseActivityJpaEntity();
        warehouseActivityJpaEntity.setWarehouseAction(warehouseActivity.action());
        warehouseActivityJpaEntity.setPit(warehouseActivity.pit());
        warehouseActivityJpaEntity.setAmount(warehouseActivity.amount());
        warehouseActivityRepository.save(warehouseActivityJpaEntity);
    }
}
