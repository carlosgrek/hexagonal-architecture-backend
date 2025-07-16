package be.kdg.prog6.landside.adapters.out.jpa.truck;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TruckJpaRepository extends JpaRepository<TruckJpaEntity, LicensePlateEmbeddable> {
    TruckJpaEntity findByLicensePlate(LicensePlateEmbeddable licensePlate);

    @Query("SELECT COUNT(t) FROM TruckJpaEntity t WHERE t.status != 'exited'")
    int countTrucksOnSite();

    @Query("SELECT COUNT(t) FROM TruckJpaEntity t WHERE t.status = 'weight_bridge'")
    int countTrucksOnWeightBridge();

    @Query("SELECT COUNT(t) FROM TruckJpaEntity t WHERE t.status = 'warehouse_dock'")
    int countTrucksOnWarehouseDock();
}

