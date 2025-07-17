package be.kdg.prog6.landside.adapters.out;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.landside.adapters.out.jpa.truck.LicensePlateEmbeddable;
import be.kdg.prog6.landside.adapters.out.jpa.truck.TruckJpaEntity;
import be.kdg.prog6.landside.adapters.out.jpa.truck.TruckJpaRepository;
import be.kdg.prog6.landside.adapters.out.jpa.wbt.WBTJpaEntity;
import be.kdg.prog6.landside.adapters.out.jpa.wbt.WBTJpaRepository;
import be.kdg.prog6.landside.domain.WBT;
import be.kdg.prog6.landside.domain.truck.LicensePlate;
import be.kdg.prog6.landside.domain.truck.Truck;
import be.kdg.prog6.landside.domain.truck.TruckStatus;
import be.kdg.prog6.landside.port.out.LoadWBTPort;
import be.kdg.prog6.landside.port.out.UpdateOrCreateWBTPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class WBTAdapter implements LoadWBTPort, UpdateOrCreateWBTPort {
    private final WBTJpaRepository wbtJpaRepository;
    private final TruckJpaRepository truckJpaRepository;
    private static final Logger LOG = LoggerFactory.getLogger(WBTAdapter.class);

    public WBTAdapter(WBTJpaRepository wbtJpaRepository, TruckJpaRepository truckJpaRepository) {
        this.wbtJpaRepository = wbtJpaRepository;
        this.truckJpaRepository = truckJpaRepository;
    }

    @Override
    public WBT loadWBT(String licensePlate) {
        return toWBT(wbtJpaRepository.findFirstByTruckJpaEntity_LicensePlate_TruckLicensePlateOrderByStartWeighingTimeDesc(licensePlate));
    }

    @Override
    public void createWBT(WBT wbt) {
        BigDecimal roundedWeight = BigDecimal.valueOf(wbt.getStartWeight()).setScale(3, RoundingMode.HALF_UP);

        WBTJpaEntity initialWBT = new WBTJpaEntity();
        Truck truck = toTruck(truckJpaRepository.findByLicensePlate
                (new LicensePlateEmbeddable(wbt.getTruck().licensePlate())));

        initialWBT.setTruckJpaEntity(
                toTruckJpaEntity(truck));

        initialWBT.setStartWeight(roundedWeight.toBigInteger().doubleValue());
        initialWBT.setStartWeighingTime(wbt.getStartTime());
        initialWBT.setWbtId(wbt.getUuid());

        wbtJpaRepository.save(initialWBT);

        LOG.info("Saved a WBT with start weight {}, truck {},  start time {}", wbt.getStartWeight(), wbt.getTruck().licensePlate(), wbt.getStartTime());
    }

    public void updateWBT(WBT wbt) {
        wbtJpaRepository.save(toWbtJpaEntity(wbt));
    }

    public WBT toWBT(WBTJpaEntity wbtJpaEntity) {
        Truck truck = toTruck(wbtJpaEntity.getTruckJpaEntity());
        return new WBT(
                wbtJpaEntity.getWbtId(),
                wbtJpaEntity.getStartWeight(),
                wbtJpaEntity.getEndWeight(),
                wbtJpaEntity.getNetWeight(),
                wbtJpaEntity.getStartWeighingTime(),
                wbtJpaEntity.getEndWeighingTime(),
                truck.getLicensePlate());
    }

    public WBTJpaEntity toWbtJpaEntity(WBT wbt){
        TruckJpaEntity truckJpaEntity = truckJpaRepository.findByLicensePlate(new LicensePlateEmbeddable(wbt.getTruck().licensePlate()));
        return new WBTJpaEntity(
                wbt.getUuid(),
                wbt.getStartTime(),
                wbt.getNetWeight(),
                wbt.getStartWeight(),
                wbt.getEndTime(),
                wbt.getEndWeight(),
                truckJpaEntity
        );
    }

    public TruckJpaEntity toTruckJpaEntity(Truck truck) {
        LicensePlateEmbeddable licensePlateEmbeddable = new LicensePlateEmbeddable(truck.getLicensePlate().licensePlate());
        return new TruckJpaEntity(licensePlateEmbeddable, truck.getSellerId().customerId());
    }

    public Truck toTruck(TruckJpaEntity truckJpaEntity) {
        final LicensePlate licensePlate = new LicensePlate(truckJpaEntity.getLicensePlate().getTruckLicensePlate());
        return new Truck(licensePlate, new CustomerId(truckJpaEntity.getSellerId()), TruckStatus.fromString(truckJpaEntity.getStatus()));
    }
}
