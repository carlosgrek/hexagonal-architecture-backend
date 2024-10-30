package be.kdg.prog6.landside.adapters.out.db.truck;

import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.out.TruckUpdatePort;
import org.springframework.stereotype.Repository;

@Repository
public class TruckUpdateDBAdapter implements TruckUpdatePort {

    private final TruckRepository truckRepository;

    public TruckUpdateDBAdapter(TruckRepository truckRepository) {
        this.truckRepository = truckRepository;
    }

    @Override
    public void updateTruck(Truck truck) {
        TruckJpaEntity truckJpaEntity = new TruckJpaEntity(truck.getLicensePlate());
        truckJpaEntity.setSellerUUID(truck.getSellerUUID().uuid());
        truckJpaEntity.setGrossWeight(truck.getGrossWeight());
        truckJpaEntity.setTareWeight(truck.getTareWeight());
        truckJpaEntity.setNetWeight(truck.calculateNetWeight(truck.getGrossWeight()));
        truckRepository.save(truckJpaEntity);
    }
}
