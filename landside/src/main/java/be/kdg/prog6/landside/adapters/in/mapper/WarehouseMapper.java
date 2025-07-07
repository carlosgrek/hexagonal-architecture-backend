package be.kdg.prog6.landside.adapters.in.mapper;

import be.kdg.prog6.landside.adapters.in.dto.react.WarehouseDTO;
import be.kdg.prog6.landside.domain.Warehouse;
import org.springframework.stereotype.Component;

@Component
public class WarehouseMapper implements EntityMapper<Warehouse, WarehouseDTO> {

    public WarehouseDTO toDTO(Warehouse warehouse) {
        return new WarehouseDTO(
                warehouse.getWarehouseNumber(),
                warehouse.getRawMaterial(),
                (warehouse.getCurrentCapacity() / warehouse.getMAX_CAPACITY()) * 100,
                warehouse.getSellerId()
        );
    }

}
