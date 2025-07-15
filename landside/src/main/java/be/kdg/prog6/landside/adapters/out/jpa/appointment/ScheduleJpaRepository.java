package be.kdg.prog6.landside.adapters.out.jpa.appointment;

import be.kdg.prog6.landside.adapters.out.jpa.truck.TruckJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface ScheduleJpaRepository extends JpaRepository<AppointmentJpaEntity, UUID> {
    List<AppointmentJpaEntity> findByScheduledTimeBetween(LocalDateTime start, LocalDateTime end);
    AppointmentJpaEntity findByTruckAndScheduledTime(TruckJpaEntity truck, LocalDateTime scheduledTime);
}


