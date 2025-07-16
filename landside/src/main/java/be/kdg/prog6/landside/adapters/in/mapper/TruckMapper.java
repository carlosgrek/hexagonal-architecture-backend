package be.kdg.prog6.landside.adapters.in.mapper;

import be.kdg.prog6.landside.adapters.in.dto.react.TruckDTO;
import be.kdg.prog6.landside.domain.truck.Truck;
import org.springframework.stereotype.Component;

@Component
public class TruckMapper implements EntityMapper<Truck, TruckDTO> {
    public TruckDTO toDTO(Truck truck) {
        return new TruckDTO(
                truck.getLicensePlate(),
                truck.getStatus()
        );
    }
}
