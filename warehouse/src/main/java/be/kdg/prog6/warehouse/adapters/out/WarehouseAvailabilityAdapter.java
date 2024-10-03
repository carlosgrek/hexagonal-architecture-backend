//package be.kdg.prog6.boundedcontextB.adapters.out;
//
//import be.kdg.prog6.boundedcontextB.core.WarehouseAvailabilityUseCase;
//import be.kdg.prog6.boundedcontextB.ports.out.WarehouseAvailabilityPort;
//import org.springframework.stereotype.Component;
//
//@Component
//public class WarehouseAvailabilityAdapter implements WarehouseAvailabilityPort {
//    private final WarehouseAvailabilityUseCase warehouseAvailabilityUseCase;
//
//    public WarehouseAvailabilityAdapter(WarehouseAvailabilityUseCase warehouseAvailabilityUseCase) {
//        this.warehouseAvailabilityUseCase = warehouseAvailabilityUseCase;
//    }
//
//    @Override
//    public boolean checkWarehouseAvailability(String rawMaterialType, double quantity) {
//        return warehouseAvailabilityUseCase.isWarehouseAvailable(rawMaterialType, quantity);
//    }
//}