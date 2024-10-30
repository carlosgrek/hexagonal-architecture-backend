package be.kdg.prog6.landside.adapters.out.db.appointment;

import be.kdg.prog6.landside.domain.Appointment;
import be.kdg.prog6.landside.ports.out.AppointmentCreatedPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository
public class AppointmentCreatedDBAdapter implements AppointmentCreatedPort {

    private static final Logger LOGGER = LoggerFactory.getLogger(AppointmentCreatedDBAdapter.class);
    private final AppointmentRepository appointmentRepository;

    public AppointmentCreatedDBAdapter(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public void appointmentCreated(Appointment appointment) {
        AppointmentJpaEntity appointmentJpaEntity = new AppointmentJpaEntity(appointment);
        LOGGER.debug(
                "Saving Appointment {} for {} to the database.",
                appointment.getUuid(), appointment.getSellerUUID()
        );
        appointmentRepository.save(appointmentJpaEntity);
    }
}
