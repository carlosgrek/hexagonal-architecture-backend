package be.kdg.prog6.landside.adapters.out.jpa.warehouse;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RawMaterialJpaRepository extends JpaRepository<RawMaterialJpaEntity, String> {
    RawMaterialJpaEntity findByMaterialName(String materialName);
}
