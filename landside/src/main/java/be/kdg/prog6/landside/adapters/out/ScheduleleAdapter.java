package be.kdg.prog6.landside.adapters.out;

import be.kdg.prog6.common.domain.CustomerId;
import be.kdg.prog6.common.domain.RawMaterial;
import be.kdg.prog6.common.exception.NotFoundException;
import be.kdg.prog6.landside.adapters.out.jpa.appointment.AppointmentJpaEntity;
import be.kdg.prog6.landside.adapters.out.jpa.appointment.ScheduleJpaRepository;
import be.kdg.prog6.landside.adapters.out.jpa.truck.LicensePlateEmbeddable;
import be.kdg.prog6.landside.adapters.out.jpa.truck.TruckJpaEntity;
import be.kdg.prog6.landside.adapters.out.jpa.warehouse.RawMaterialJpaEntity;
import be.kdg.prog6.landside.adapters.out.jpa.warehouse.RawMaterialJpaRepository;
import be.kdg.prog6.landside.domain.appointment.Appointment;
import be.kdg.prog6.landside.domain.appointment.AppointmentId;
import be.kdg.prog6.landside.domain.appointment.Schedule;
import be.kdg.prog6.landside.domain.truck.LicensePlate;
import be.kdg.prog6.landside.domain.truck.Truck;
import be.kdg.prog6.landside.domain.truck.TruckStatus;
import be.kdg.prog6.landside.port.out.LoadSchedulePort;
import be.kdg.prog6.landside.port.out.UpdateSchedulePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
@Component
public class ScheduleleAdapter implements LoadSchedulePort, UpdateSchedulePort{
    private final Logger logger = LoggerFactory.getLogger(ScheduleleAdapter.class);
    private final ScheduleJpaRepository scheduleJpaRepository;
    private final RawMaterialJpaRepository rawMaterialJpaRepository;

    public ScheduleleAdapter(ScheduleJpaRepository scheduleJpaRepository, RawMaterialJpaRepository rawMaterialJpaRepository) {
        this.scheduleJpaRepository = scheduleJpaRepository;
        this.rawMaterialJpaRepository = rawMaterialJpaRepository;
    }

    @Override
    public Schedule loadOrCreateScheduleForDay(LocalDate date) {
        Schedule foundSchedule = getScheduleOfTheDay(date);
        if (foundSchedule.getAppointments().isEmpty()) {
            logger.info("No existing schedule found for date {}. Creating a new schedule.", date);
            return new Schedule(date);
        }

        return foundSchedule;
    }

    @Override
    public Appointment getAppointmentByTruckAndTime(Truck truck, LocalDateTime scheduledTime) {
        TruckJpaEntity truckJpaEntity = toTruckJpaEntity(truck);

        AppointmentJpaEntity appointmentJpaEntity = scheduleJpaRepository.findByTruckAndScheduledTime(
                truckJpaEntity, scheduledTime);

        if (appointmentJpaEntity == null) {
            throw new NotFoundException("No appointment found for the truck at the given time.");
        }

        return toAppointment(appointmentJpaEntity);
    }

    @Override
    public Schedule getScheduleOfTheDay(LocalDate date) {
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(23, 59, 59);

        List<AppointmentJpaEntity> appointmentJpaEntities = scheduleJpaRepository.findByScheduledTimeBetween(startOfDay, endOfDay);

        List<Appointment> appointments = appointmentJpaEntities.stream()
                .map(this::toAppointment)
                .toList();

        return new Schedule(date, appointments);
    }

    @Override
    public List<Appointment> getAllAppointments() {
        return scheduleJpaRepository.findAll().stream()
                .map(this::toAppointment)
                .toList();
    }

    @Override
    public Appointment getAppointmentById(AppointmentId id) {
        logger.info("Retrieving appointment with id: {}", id.appointmentId());
        AppointmentJpaEntity appointmentJpaEntity = scheduleJpaRepository.findById(id.appointmentId())
                .orElseThrow(() -> new NotFoundException("Appointment not found in the database"));
        System.out.println("appointmentJpaEntity = " + appointmentJpaEntity);
        return scheduleJpaRepository.findById(id.appointmentId())
                .map(this::toAppointment)
                .orElseThrow(() -> new NotFoundException("Appointment not found in the database"));
    }

    @Override
    public void updateSchedule(Schedule schedule) {
        LocalDateTime startOfDay = schedule.getDate().atStartOfDay();
        LocalDateTime endOfDay = schedule.getDate().atTime(23, 59, 59);

        List<AppointmentJpaEntity> existingAppointments = scheduleJpaRepository.findByScheduledTimeBetween(startOfDay, endOfDay);

        List<AppointmentJpaEntity> newAppointments = schedule.getAppointments().stream()
                .map(this::toAppointmentJpaEntity)
                .toList();

        List<AppointmentJpaEntity> appointmentsToSave = newAppointments.stream()
                .filter(newAppointment -> !appointmentConflictsWithExisting(newAppointment, existingAppointments))
                .toList();

        if (!appointmentsToSave.isEmpty()) {
            scheduleJpaRepository.saveAll(appointmentsToSave);
            logger.info("New appointments saved to the database: {}", appointmentsToSave.size());
        } else {
            logger.info("No new appointments to save.");
        }
    }

    @Override
    public void updateArrivalTime(Appointment appointment) {
        AppointmentJpaEntity appointmentJpaEntity = scheduleJpaRepository.findByTruckAndScheduledTime(
                toTruckJpaEntity(appointment.getTruck()), appointment.getScheduledTime());

        if (appointmentJpaEntity != null) {
            appointmentJpaEntity.setArrivedTime(appointment.getActualArrivalTime());
            scheduleJpaRepository.save(appointmentJpaEntity);

            logger.info("Updated arrival time for truck {} at {}",
                    appointment.getTruck().getLicensePlate(), appointment.getActualArrivalTime());
        } else {
            throw new NotFoundException("Appointment not found in the database");
        }
    }

    private boolean appointmentConflictsWithExisting(AppointmentJpaEntity newAppointment, List<AppointmentJpaEntity> existingAppointments) {
        for (AppointmentJpaEntity existingAppointment : existingAppointments) {
            logger.info("Existing appointment for truck: {} between {} and {}",
                    existingAppointment.getTruck().getLicensePlate().getTruckLicensePlate(),
                    existingAppointment.getScheduledTime(),
                    existingAppointment.getArrivedTime());

            if (existingAppointment.getTruck().getLicensePlate().getTruckLicensePlate().equals(newAppointment.getTruck().getLicensePlate().getTruckLicensePlate()) &&
                    isTimeWindowOverlapping(existingAppointment, newAppointment)) {
                logger.info("Conflict detected: truck {} has overlapping appointment between {} and {}",
                        newAppointment.getTruck().getLicensePlate().getTruckLicensePlate(),
                        newAppointment.getScheduledTime(),
                        newAppointment.getArrivedTime());
                return true;
            }
        }

        logger.info("No conflict detected for truck: {} between {} and {}",
                newAppointment.getTruck().getLicensePlate().getTruckLicensePlate(),
                newAppointment.getScheduledTime(),
                newAppointment.getArrivedTime());
        return false;
    }

    private boolean isTimeWindowOverlapping(AppointmentJpaEntity existingAppointment, AppointmentJpaEntity newAppointment) {
        return existingAppointment.getScheduledTime().equals(newAppointment.getScheduledTime());
    }

    public Appointment toAppointment(AppointmentJpaEntity appointmentJpaEntity) {
        Truck truck = toTruck(appointmentJpaEntity.getTruck());
        RawMaterial rawMaterial = toRawMaterial(appointmentJpaEntity.getRawMaterial());

        LocalDateTime scheduledTime = appointmentJpaEntity.getScheduledTime();
        boolean isCompleted = appointmentJpaEntity.isCompleted();

        Appointment appointment = new Appointment(
                new AppointmentId(appointmentJpaEntity.getAppointmentId()),
                truck,
                rawMaterial,
                scheduledTime,
                isCompleted
        );

        if (appointmentJpaEntity.getArrivedTime() != null) {
            appointment.setActualArrivalTime(appointmentJpaEntity.getArrivedTime());
        }

        return appointment;
    }


    public Truck toTruck(TruckJpaEntity truckJpaEntity) {
        final LicensePlate licensePlate = new LicensePlate(truckJpaEntity.getLicensePlate().getTruckLicensePlate());
        return new Truck(licensePlate, new CustomerId(truckJpaEntity.getSellerId()), TruckStatus.fromString(truckJpaEntity.getStatus()));
    }

    public RawMaterial toRawMaterial(RawMaterialJpaEntity rawMaterialJpaEntity) {
        return new RawMaterial(rawMaterialJpaEntity.getMaterialName());
    }

    public TruckJpaEntity toTruckJpaEntity(Truck truck) {
        LicensePlateEmbeddable licensePlateEmbeddable = new LicensePlateEmbeddable(truck.getLicensePlate().licensePlate());
        return new TruckJpaEntity(licensePlateEmbeddable, truck.getSellerId().customerId());
    }

    public AppointmentJpaEntity toAppointmentJpaEntity(Appointment appointment) {
        TruckJpaEntity truckJpaEntity = toTruckJpaEntity(appointment.getTruck());
        RawMaterialJpaEntity rawMaterialJpaEntity = rawMaterialJpaRepository.findByMaterialName(appointment.getRawMaterial().getName());

        AppointmentJpaEntity appointmentJpaEntity = new AppointmentJpaEntity();
        appointmentJpaEntity.setAppointmentId(appointment.getAppointmentId().appointmentId());
        appointmentJpaEntity.setTruck(truckJpaEntity);
        appointmentJpaEntity.setRawMaterial(rawMaterialJpaEntity);

        appointmentJpaEntity.setScheduledTime(appointment.getScheduledTime());

        if (appointment.getActualArrivalTime() != null) {
            appointmentJpaEntity.setArrivedTime(appointment.getActualArrivalTime());
        }

        appointmentJpaEntity.setCompleted(appointment.isCompleted());

        return appointmentJpaEntity;
    }
}
