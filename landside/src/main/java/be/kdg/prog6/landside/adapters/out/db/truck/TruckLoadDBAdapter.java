package be.kdg.prog6.landside.adapters.out.db.truck;

import be.kdg.prog6.landside.adapters.out.db.appointment.AppointmentLoadDBAdapter;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.out.TruckLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TruckLoadDBAdapter implements TruckLoadPort {

    private static final Logger LOGGER = LoggerFactory.getLogger(TruckLoadDBAdapter.class);

    private final TruckRepository truckRepository;

    public TruckLoadDBAdapter(TruckRepository truckRepository) {
        this.truckRepository = truckRepository;
    }

    @Override
    public List<Truck> getAll() {
        var trucks = truckRepository.findAll().stream().map(TruckJpaEntity::toTruck).toList();
        LOGGER.debug("Loaded {} trucks from the database.", trucks.size());
        return trucks;
    }

    @Override
    public Optional<Truck> findByLicensePlate(String licensePlate) {
        return truckRepository.findById(licensePlate).map(TruckJpaEntity::toTruck);
    }
}
