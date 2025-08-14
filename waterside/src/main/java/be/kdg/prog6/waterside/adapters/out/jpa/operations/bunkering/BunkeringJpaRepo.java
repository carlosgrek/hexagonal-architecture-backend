package be.kdg.prog6.waterside.adapters.out.jpa.operations.bunkering;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface BunkeringJpaRepo extends JpaRepository<BunkeringOperationJpaEntity, UUID> {
    @Query(value = "SELECT planned_date, COUNT(*) AS operation_count " +
            "FROM bunkering_operation " +
            "WHERE planned_date BETWEEN :startDate AND :endDate " +
            "GROUP BY planned_date", nativeQuery = true)
    List<Object[]> findBunkeringOperationsCountByDateRange(@Param("startDate") LocalDate startDate,
                                                           @Param("endDate") LocalDate endDate);
}
