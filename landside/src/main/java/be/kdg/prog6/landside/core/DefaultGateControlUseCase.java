package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.Appointment;
import be.kdg.prog6.landside.ports.in.GateControlUseCase;
import be.kdg.prog6.landside.ports.out.AppointmentLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class DefaultGateControlUseCase implements GateControlUseCase {

    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultGateControlUseCase.class);

    private final AppointmentLoadPort appointmentLoadPort;
    private final Random random = new Random();

    public DefaultGateControlUseCase(AppointmentLoadPort appointmentLoadPort) {
        this.appointmentLoadPort = appointmentLoadPort;
    }

    @Override
    public boolean openGate(String licensePlate) {
        LocalDateTime now = LocalDateTime.now();
        List<Appointment> appointments = appointmentLoadPort.getAll();

        Appointment matchingAppointment = appointments.stream()
                .filter(appointment -> appointment.getLicensePlate().equalsIgnoreCase(licensePlate))
                .findFirst()
                .orElse(null);

        if (matchingAppointment == null) {
            LOGGER.warn("Entry denied for unrecognized truck with license plate: {}", licensePlate);
            return false;
        }

        LocalDateTime scheduledStartTime = matchingAppointment.getStartTime();
        LocalDateTime windowEndTime = scheduledStartTime.plusHours(1);

        if (now.isBefore(scheduledStartTime)) {
            LOGGER.info("Truck with license plate {} must wait until {}", licensePlate, scheduledStartTime);
            return false;
        }

        if (now.isAfter(windowEndTime)) {
            LOGGER.info("Truck with license plate {} arrived late.", licensePlate);
            return true;
        }

        LOGGER.info("Gate opened for truck with license plate: {}", licensePlate);
        return true;
    }

    @Override
    public String checkArrivalTime(String licensePlate) {
        LocalDateTime now = LocalDateTime.now();
        Appointment appointment = appointmentLoadPort.getAppointmentByLicensePlate(licensePlate);

        if (appointment == null) {
            return "No appointment found for license plate: " + licensePlate;
        }

        LocalDateTime scheduledTime = appointment.getStartTime();
        LocalDateTime lateThresholdTime = scheduledTime.plusHours(1);

        if (now.isBefore(scheduledTime)) {
            return "Truck with license plate " + licensePlate + " has not yet arrived.";
        } else if (now.isAfter(lateThresholdTime)) {
            long lateByMinutes = java.time.Duration.between(lateThresholdTime, now).toMinutes();
            return "Truck with license plate " + licensePlate + " arrived " + lateByMinutes + " minutes late.";
        } else {
            return "Truck with license plate " + licensePlate + " arrived on time.";
        }
    }

    @Override
    public String assignWeighingBridge(String licensePlate) {
        int bridgeNumber = random.nextInt(10) + 1;
        System.out.println("Weighing bridge number " + bridgeNumber + " assigned to truck with license plate: " + licensePlate);
        return "Weighing bridge number " + bridgeNumber;
    }
}
