package be.kdg.prog6.landside.adapters.out.db.appointment;

import be.kdg.prog6.landside.domain.Appointment;
import be.kdg.prog6.landside.ports.out.AppointmentLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AppointmentLoadDBAdapter implements AppointmentLoadPort {

    private static final Logger LOGGER = LoggerFactory.getLogger(AppointmentLoadDBAdapter.class);
    private final AppointmentRepository appointmentRepository;

    public AppointmentLoadDBAdapter(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public List<Appointment> getAll() {
        var appointments = appointmentRepository.findAll().stream().map(AppointmentJpaEntity::toAppointment).toList();
        LOGGER.debug("Loaded {} appointments from the database.", appointments.size());
        return appointments;
    }

    @Override
    public Appointment getAppointmentByLicensePlate(String licensePlate) {
        var appointmentJpaEntity = appointmentRepository.findByLicensePlate(licensePlate);
        if (appointmentJpaEntity != null) {
            LOGGER.debug("Found appointment for license plate: {}", licensePlate);
            return appointmentJpaEntity.toAppointment();
        }
        LOGGER.warn("No appointment found for license plate: {}", licensePlate);
        return null;
    }

}
