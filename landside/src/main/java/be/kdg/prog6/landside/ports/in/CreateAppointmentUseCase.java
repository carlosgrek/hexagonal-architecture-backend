package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.Appointment;

public interface CreateAppointmentUseCase {
    Appointment createAppointment(CreateAppointmentCommand createAppointmentCommand);

}
