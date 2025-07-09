package be.kdg.prog6.landside.adapters.in.mapper;

import be.kdg.prog6.landside.adapters.in.dto.react.AppointmentDTO;
import be.kdg.prog6.landside.domain.appointment.Appointment;
import org.springframework.stereotype.Component;

@Component
public class AppointmentMapper implements EntityMapper<Appointment, AppointmentDTO> {

    public AppointmentDTO toDTO(Appointment appointment) {
        return new AppointmentDTO(
                appointment.getAppointmentId(),
                appointment.getScheduledTime(),
                appointment.getActualArrivalTime(),
                appointment.getRawMaterial(),
                appointment.getTruck().getLicensePlate()
        );
    }
}
