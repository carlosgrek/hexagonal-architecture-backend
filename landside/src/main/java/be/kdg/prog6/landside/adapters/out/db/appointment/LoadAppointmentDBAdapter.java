package be.kdg.prog6.landside.adapters.out.db.appointment;

import be.kdg.prog6.landside.domain.Appointment;
import be.kdg.prog6.landside.ports.out.AppointmentLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LoadAppointmentDBAdapter implements AppointmentLoadPort {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoadAppointmentDBAdapter.class);
    private final AppointmentRepository appointmentRepository;

    public LoadAppointmentDBAdapter(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public List<Appointment> getAll() {
        var appointments = appointmentRepository.findAll().stream().map(AppointmentJpaEntity::toAppointment).toList();
        LOGGER.debug("Loaded {} appointments from the database.", appointments.size());
        return appointments;
    }
}
