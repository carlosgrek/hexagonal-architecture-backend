package be.kdg.prog6.landside.adapters.out.db.truck;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TruckRepository extends JpaRepository<TruckJpaEntity, String> {

}
