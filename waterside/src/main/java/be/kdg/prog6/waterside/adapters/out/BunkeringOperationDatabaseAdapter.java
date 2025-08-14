package be.kdg.prog6.waterside.adapters.out;

import be.kdg.prog6.waterside.adapters.out.jpa.operations.bunkering.BunkeringJpaRepo;
import be.kdg.prog6.waterside.port.out.BunkeringOperationsQueryPort;
import org.springframework.stereotype.Component;

import java.sql.Date;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class BunkeringOperationDatabaseAdapter implements BunkeringOperationsQueryPort {
    private final BunkeringJpaRepo bunkeringJpaRepo;

    public BunkeringOperationDatabaseAdapter(BunkeringJpaRepo bunkeringJpaRepo) {
        this.bunkeringJpaRepo = bunkeringJpaRepo;
    }


    @Override
    public Map<LocalDate, Long> getBunkeringOperationsCountByDateRange(LocalDate startDate, LocalDate endDate) {
        List<Object[]> result = bunkeringJpaRepo.findBunkeringOperationsCountByDateRange(startDate, endDate);

        Map<LocalDate, Long> bunkeringCountsByDate = new HashMap<>();
        for (Object[] row : result) {
            LocalDate date = ((Date) row[0]).toLocalDate();
            Long count = ((Number) row[1]).longValue();
            bunkeringCountsByDate.put(date, count);
        }

        return bunkeringCountsByDate;
    }
}
