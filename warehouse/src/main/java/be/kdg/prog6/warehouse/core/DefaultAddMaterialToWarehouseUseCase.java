package be.kdg.prog6.warehouse.core;

import be.kdg.prog6.warehouse.domain.Warehouse;
import be.kdg.prog6.warehouse.domain.WarehouseActivity;
import be.kdg.prog6.warehouse.ports.in.AddMaterialCommand;
import be.kdg.prog6.warehouse.ports.in.AddMaterialToWarehouseUseCase;
import be.kdg.prog6.warehouse.ports.out.LoadWarehousePort;
import be.kdg.prog6.warehouse.ports.out.UpdateWarehousePort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DefaultAddMaterialToWarehouseUseCase implements AddMaterialToWarehouseUseCase {

    private final LoadWarehousePort loadWarehousePort;
    private final List<UpdateWarehousePort> updateWarehousePorts;

    public DefaultAddMaterialToWarehouseUseCase(
            LoadWarehousePort loadWarehousePort,
            List<UpdateWarehousePort> updateWarehousePorts) {
        this.loadWarehousePort = loadWarehousePort;
        this.updateWarehousePorts = updateWarehousePorts;
    }

    @Override
    @Transactional
    public void addMaterialToWarehouse(AddMaterialCommand addMaterialCommand) {
        Warehouse receivingWarehouse = loadWarehousePort.getWarehouseByUUID(addMaterialCommand.warehouseUUID());
        WarehouseActivity warehouseActivity = receivingWarehouse.addMaterial(addMaterialCommand.amount());
        updateWarehousePorts.forEach(port -> port.materialActivityAdded(receivingWarehouse, warehouseActivity));
    }
}
