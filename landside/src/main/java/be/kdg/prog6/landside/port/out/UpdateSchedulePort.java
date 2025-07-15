package be.kdg.prog6.landside.port.out;

import be.kdg.prog6.landside.domain.appointment.Appointment;
import be.kdg.prog6.landside.domain.appointment.Schedule;


public interface UpdateSchedulePort {
    void updateSchedule(Schedule schedule);
    void updateArrivalTime(Appointment appointment);
}
