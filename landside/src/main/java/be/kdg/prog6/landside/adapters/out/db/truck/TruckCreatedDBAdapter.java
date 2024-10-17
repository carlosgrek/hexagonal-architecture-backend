package be.kdg.prog6.landside.adapters.out.db.truck;

import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.out.TruckCreatedPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository
public class TruckCreatedDBAdapter implements TruckCreatedPort {
    private static final Logger LOGGER = LoggerFactory.getLogger(TruckCreatedDBAdapter.class);
    private final TruckRepository truckRepository;

    public TruckCreatedDBAdapter(TruckRepository truckRepository) {
        this.truckRepository = truckRepository;
    }

    @Override
    public void truckCreated(Truck truck) {

        TruckJpaEntity truckJpaEntity = new TruckJpaEntity(truck);
        LOGGER.debug(
                "Saving truck with license plate: {} with a gross weight of {} tons, tare weight of {} tons, net weight of {} tons to the database.",
                truck.getLicensePlate(), truck.getGrossWeight(), truck.getTareWeight(), truck.getNetWeight()
        );
        truckRepository.save(truckJpaEntity);
    }
}
