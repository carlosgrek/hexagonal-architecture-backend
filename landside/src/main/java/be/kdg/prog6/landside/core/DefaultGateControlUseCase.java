package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.ports.out.AppointmentLoadPort;
import org.springframework.stereotype.Service;

@Service
public class DefaultGateControlUseCase {

    private final AppointmentLoadPort appointmentLoadPort;

    public DefaultGateControlUseCase(AppointmentLoadPort appointmentLoadPort) {
        this.appointmentLoadPort = appointmentLoadPort;
    }

    public boolean recognizeTruck(String licensePlate) {
        return appointmentLoadPort.getAll().stream()
                .anyMatch(appointment -> appointment.getLicensePlate().equalsIgnoreCase(licensePlate));
    }

    public boolean openGate(String licensePlate) {
        if (recognizeTruck(licensePlate)) {
            System.out.println("Gate opened for truck with license plate: " + licensePlate);
            return true;
        } else {
            System.out.println("Entry denied for truck with license plate: " + licensePlate);
            return false;
        }
    }
}
