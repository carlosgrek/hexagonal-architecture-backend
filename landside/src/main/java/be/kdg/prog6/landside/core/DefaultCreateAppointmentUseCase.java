package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.Appointment;
import be.kdg.prog6.landside.domain.Seller;
import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.ports.in.CreateAppointmentCommand;
import be.kdg.prog6.landside.ports.in.CreateAppointmentUseCase;
import be.kdg.prog6.landside.ports.out.AppointmentCreatedPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DefaultCreateAppointmentUseCase implements CreateAppointmentUseCase {

    private final List<AppointmentCreatedPort> appointmentCreatedPorts;

    public DefaultCreateAppointmentUseCase(List<AppointmentCreatedPort> appointmentCreatedPorts) {
        this.appointmentCreatedPorts = appointmentCreatedPorts;
    }

    @Transactional
    @Override
    public Appointment createAppointment(CreateAppointmentCommand createAppointmentCommand) {
        Appointment appointment = new Appointment(createAppointmentCommand);

        this.appointmentCreatedPorts.forEach(port -> {
            port.appointmentCreated(appointment);
        });

        return appointment;

        // TODO: Validate storage availability logic
    }
}
