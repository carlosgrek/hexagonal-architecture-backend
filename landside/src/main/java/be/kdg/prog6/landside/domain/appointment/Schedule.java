package be.kdg.prog6.landside.domain.appointment;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.common.exception.NotFoundException;
import be.kdg.prog6.common.exception.TimeSlotFullyBookedException;
import be.kdg.prog6.landside.domain.truck.LicensePlate;
import be.kdg.prog6.landside.domain.truck.Truck;
import be.kdg.prog6.landside.domain.truck.TruckStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class Schedule {
    private static final Logger LOG = LoggerFactory.getLogger(Schedule.class);
    private final LocalDate date;
    private List<Appointment> appointments;
    private final Map<LocalDate, Map<LocalTime, Integer>> appointmentCountPerDayAndHour = new HashMap<>();

    public Schedule(LocalDate date, List<Appointment> appointments) {
        this.appointments = appointments != null ? new ArrayList<>(appointments) : new ArrayList<>();
        this.date = date;
    }

    public Schedule(LocalDate date) {
        this.date = date;
        appointments = new ArrayList<>();
    }

    public void registerTruckAppointment(LocalDateTime time, LicensePlate licensePlate, CustomerId sellerId, RawMaterial rawMaterial) {
        LocalDateTime scheduledTime = time;
        LocalTime hourSlot = scheduledTime.toLocalTime().truncatedTo(ChronoUnit.HOURS);
        LocalDate appointmentDate = scheduledTime.toLocalDate();

        if (hasMaximumTrucksPerHour(appointmentDate, hourSlot)) {
            throw new TimeSlotFullyBookedException("Maximum appointments reached for this hour.");
        }

        Truck truck = new Truck(licensePlate, sellerId, TruckStatus.EXITED);

        boolean truckAlreadyScheduled = appointments.stream()
                .anyMatch(appointment ->
                        appointment.getTruck().getLicensePlate().equals(truck.getLicensePlate()) &&
                                appointment.getScheduledTime().equals(scheduledTime));

        if (truckAlreadyScheduled) {
            throw new IllegalStateException("The truck is already scheduled for this time.");
        }

        Appointment appointment = new Appointment(new AppointmentId(UUID.randomUUID()), truck, rawMaterial, scheduledTime, false);

        appointments.add(appointment);
        incrementAppointmentCount(appointmentDate, hourSlot);
        LOG.info("Appointment successfully added to the list");
    }

    public boolean hasMaximumTrucksPerHour(LocalDate newAppointmentDate, LocalTime newAppointmentHourSlot) {
        Map<LocalTime, Integer> hourMap = appointmentCountPerDayAndHour.get(newAppointmentDate);
        if (hourMap == null) {
            return false;
        }
        int appointmentCount = hourMap.getOrDefault(newAppointmentHourSlot, 0);
        int MAX_TRUCK_APPOINTMENTS_PER_HOUR = 40;
        return appointmentCount >= MAX_TRUCK_APPOINTMENTS_PER_HOUR;
    }

    public void incrementAppointmentCount(LocalDate appointmentDate, LocalTime hourSlot) {
        Map<LocalTime, Integer> hourMap = appointmentCountPerDayAndHour.computeIfAbsent(appointmentDate, k -> new HashMap<>());

        int currentCount = hourMap.getOrDefault(hourSlot, 0);
        hourMap.put(hourSlot, currentCount + 1);
    }

    public void startAppointmentForTruckAtTime(Truck truck, LocalDateTime scheduledTime) {
        LocalDateTime actualArrivalTime = LocalDateTime.now();

        Optional<Appointment> matchingAppointment = appointments.stream()
                .filter(appointment -> appointment.getTruck().getLicensePlate().equals(truck.getLicensePlate()) &&
                        appointment.getScheduledTime().equals(scheduledTime))
                .findFirst();

        if (matchingAppointment.isPresent()) {
            Appointment appointment = matchingAppointment.get();

            // check if the truck's arrival is within the 1-hour window AFTER the scheduled time
            if (!actualArrivalTime.isBefore(appointment.getScheduledTime()) &&
                    !actualArrivalTime.isAfter(appointment.getScheduledTime().plusHours(1))) {

                appointment.setActualArrivalTime(actualArrivalTime);

                LOG.info("Truck {} arrived at {}. Scheduled time was {}",
                        truck.getLicensePlate(), actualArrivalTime, scheduledTime);
            } else {
                LOG.warn("Truck {} arrived at {} but was declined. Scheduled time was {}, allowed window is 1 hour before or after.",
                        truck.getLicensePlate(), actualArrivalTime, scheduledTime);
                throw new IllegalStateException("Truck arrival outside the 1-hour timeframe. Appointment declined.");
            }
        } else {
            throw new NotFoundException("No matching appointment found for truck "
                    + truck.getLicensePlate() + " at the scheduled time: " + scheduledTime);
        }
    }

    public Optional<Appointment> findAppointmentByTruckAndScheduledTime(Truck truck, LocalDateTime scheduledTime) {
        return appointments.stream()
                .filter(appointment -> appointment.getTruck().getLicensePlate().equals(truck.getLicensePlate()) &&
                        appointment.getScheduledTime().equals(scheduledTime))
                .findFirst();
    }



    public LocalDate getDate() {
        return date;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }
}

