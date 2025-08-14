package be.kdg.prog6.waterside.port.out;

import java.time.LocalDate;
import java.util.Map;

public interface BunkeringOperationsQueryPort {
    Map<LocalDate, Long> getBunkeringOperationsCountByDateRange(LocalDate startDate, LocalDate endDate);
}
