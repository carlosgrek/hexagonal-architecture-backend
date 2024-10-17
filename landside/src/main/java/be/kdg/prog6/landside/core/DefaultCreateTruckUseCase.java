package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.in.CreateTruckCommand;
import be.kdg.prog6.landside.ports.in.CreateTruckUseCase;
import be.kdg.prog6.landside.ports.out.TruckCreatedPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DefaultCreateTruckUseCase implements CreateTruckUseCase {

    private final List<TruckCreatedPort> truckCreatedPorts;

    public DefaultCreateTruckUseCase(final List<TruckCreatedPort> truckCreatedPorts) {
        this.truckCreatedPorts = truckCreatedPorts;
    }

    @Transactional
    @Override
    public Truck createTruck(CreateTruckCommand createTruckCommand) {
        Truck truck = new Truck(createTruckCommand);

        this.truckCreatedPorts.forEach(port -> {
            port.truckCreated(truck);
        });
        return truck;
    }

}
