package be.kdg.prog6.landside.port.out;

import be.kdg.prog6.landside.domain.appointment.Appointment;
import be.kdg.prog6.landside.domain.appointment.AppointmentId;
import be.kdg.prog6.landside.domain.appointment.Schedule;
import be.kdg.prog6.landside.domain.truck.Truck;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface LoadSchedulePort {
    Schedule loadOrCreateScheduleForDay(LocalDate date);
    Appointment getAppointmentByTruckAndTime(Truck truck, LocalDateTime scheduledTime);
    Schedule getScheduleOfTheDay(LocalDate date);
    List<Appointment> getAllAppointments();
    Appointment getAppointmentById(AppointmentId id);
}
