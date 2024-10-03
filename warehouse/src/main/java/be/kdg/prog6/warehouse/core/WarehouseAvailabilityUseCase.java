//package be.kdg.prog6.boundedcontextB.core;
//
//import be.kdg.prog6.boundedcontextB.domain.Warehouse;
//import be.kdg.prog6.boundedcontextB.ports.out.WarehouseRepository;
//import org.springframework.stereotype.Service;
//
//@Service
//public class WarehouseAvailabilityUseCase {
//    private final WarehouseRepository warehouseRepository;
//
//    public WarehouseAvailabilityUseCase(WarehouseRepository warehouseRepository) {
//        this.warehouseRepository = warehouseRepository;
//    }
//
//    public boolean isWarehouseAvailable(String rawMaterialType, double quantity) {
//        Warehouse warehouse = warehouseRepository.findWarehouseByMaterialType(rawMaterialType);
//        return warehouse.hasCapacityFor(quantity);
//    }
//}
