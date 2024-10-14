package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.Appointment;
import be.kdg.prog6.landside.ports.in.GateControlUseCase;
import be.kdg.prog6.landside.ports.out.AppointmentLoadPort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class DefaultGateControlUseCase implements GateControlUseCase {

    private final AppointmentLoadPort appointmentLoadPort;
    private final Random random = new Random();

    public DefaultGateControlUseCase(AppointmentLoadPort appointmentLoadPort) {
        this.appointmentLoadPort = appointmentLoadPort;
    }

    @Override
    public boolean openGate(String licensePlate) {
        LocalDateTime now = LocalDateTime.now();
        List<Appointment> appointments = appointmentLoadPort.getAll();

        boolean isTruckRecognized = appointments.stream()
                .anyMatch(appointment -> appointment.getLicensePlate().equalsIgnoreCase(licensePlate) &&
                        appointment.getStartTime().isBefore(now) &&
                        appointment.getStartTime().plusHours(1).isAfter(now));

        if (isTruckRecognized) {
            System.out.println("Gate opened for truck with license plate: " + licensePlate);
            return true;
        } else {
            System.out.println("Entry denied for truck with license plate: " + licensePlate);
            return false;
        }
    }

    @Override
    public String assignWeighingBridge(String licensePlate) {
        int bridgeNumber = random.nextInt(10) + 1;
        System.out.println("Weighing bridge number " + bridgeNumber + " assigned to truck with license plate: " + licensePlate);
        return "Weighing bridge number " + bridgeNumber;
    }
}
