package be.kdg.prog6.warehouse.core;

import be.kdg.prog6.warehouse.domain.Warehouse;
import be.kdg.prog6.warehouse.domain.WarehouseActivity;
import be.kdg.prog6.warehouse.port.in.AddStockCommand;
import be.kdg.prog6.warehouse.port.in.AddStockToWarehouseUseCase;
import be.kdg.prog6.warehouse.port.out.LoadWarehousePort;
import be.kdg.prog6.warehouse.port.out.UpdateWarehousePort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddStockToWarehouseUseCaseImpl implements AddStockToWarehouseUseCase {
    private final LoadWarehousePort loadWarehousePort;
    private final List<UpdateWarehousePort> updateWarehousePorts;

    public AddStockToWarehouseUseCaseImpl(LoadWarehousePort loadWarehousePort, List<UpdateWarehousePort> updateWarehousePorts) {
        this.loadWarehousePort = loadWarehousePort;
        this.updateWarehousePorts = updateWarehousePorts;
    }

    @Override
    @Transactional
    public void addStockToWarehouse(AddStockCommand addStockCommand) {
        Warehouse warehouseReceivingMaterials = loadWarehousePort.getWarehouseByNumber(addStockCommand.warehouseNumber());
        WarehouseActivity warehouseActivity = warehouseReceivingMaterials.addStock(addStockCommand.stockWeight());
        updateWarehousePorts.forEach(port -> port.storageActivityAdded(warehouseReceivingMaterials, warehouseActivity));
    }
}
