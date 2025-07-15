package be.kdg.prog6.landside.adapters.out;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.landside.adapters.out.jpa.truck.LicensePlateEmbeddable;
import be.kdg.prog6.landside.adapters.out.jpa.truck.TruckJpaEntity;
import be.kdg.prog6.landside.adapters.out.jpa.truck.TruckJpaRepository;
import be.kdg.prog6.landside.domain.truck.LicensePlate;
import be.kdg.prog6.landside.domain.truck.Truck;
import be.kdg.prog6.landside.domain.truck.TruckStatus;
import be.kdg.prog6.landside.port.out.CountTrucksQueryPort;
import be.kdg.prog6.landside.port.out.LoadTruckPort;
import be.kdg.prog6.landside.port.out.UpdateTruckStatusPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
@Component
public class TruckAdapter implements LoadTruckPort, CountTrucksQueryPort, UpdateTruckStatusPort {
    private static final Logger log = LoggerFactory.getLogger(TruckAdapter.class);
    private final TruckJpaRepository truckJpaRepository;

    public TruckAdapter(TruckJpaRepository truckJpaRepository) {
        this.truckJpaRepository = truckJpaRepository;
    }

    @Override
    public Optional<Truck> getTruckByLicensePlate(LicensePlate licensePlate) {
        return Optional.ofNullable(toTruck(truckJpaRepository.findByLicensePlate(new LicensePlateEmbeddable(licensePlate.toString()))));
    }

    @Override
    public List<Truck> getAllTrucks() {
        return truckJpaRepository.findAll().stream().map(this::toTruck).toList();
    }

    public Truck toTruck(TruckJpaEntity truckJpaEntity) {
        final LicensePlate licensePlate = new LicensePlate(truckJpaEntity.getLicensePlate().getTruckLicensePlate());
        return new Truck(licensePlate, new CustomerId(truckJpaEntity.getSellerId()), TruckStatus.fromString(truckJpaEntity.getStatus()));
    }

    @Override
    public int countTrucks() {
        return truckJpaRepository.countTrucksOnSite();
    }

    @Override
    public int countTrucksAtWarehouse() {
        return truckJpaRepository.countTrucksOnWarehouseDock();
    }

    @Override
    public int countTrucksAtWeightBridge() {
        return truckJpaRepository.countTrucksOnWeightBridge();
    }

    @Override
    public void updateTruckStatus(Truck truck) {
        final TruckJpaEntity truckJpaEntity = truckJpaRepository.findByLicensePlate(new LicensePlateEmbeddable(truck.getLicensePlate().licensePlate()));
        truckJpaEntity.setStatus(truck.getStatus().name().toLowerCase());
        log.info("Updating truck status to {}", truck.getStatus());
        truckJpaRepository.save(truckJpaEntity);
    }
}
