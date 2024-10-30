package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.Appointment;

import java.util.List;

public interface AppointmentLoadPort {

    List<Appointment> getAll();

    Appointment getAppointmentByLicensePlate(String licensePlate);

}
