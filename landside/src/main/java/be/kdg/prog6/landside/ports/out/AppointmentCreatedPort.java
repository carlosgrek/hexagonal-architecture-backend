package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.Appointment;

public interface AppointmentCreatedPort {

    void appointmentCreated(Appointment appointment);

}
