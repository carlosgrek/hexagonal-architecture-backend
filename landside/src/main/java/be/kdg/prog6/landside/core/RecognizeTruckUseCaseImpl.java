package be.kdg.prog6.landside.core;

import be.kdg.prog6.common.exception.NotFoundException;
import be.kdg.prog6.landside.domain.appointment.Appointment;
import be.kdg.prog6.landside.domain.appointment.Schedule;
import be.kdg.prog6.landside.domain.truck.LicensePlate;
import be.kdg.prog6.landside.domain.truck.Truck;
import be.kdg.prog6.landside.domain.truck.TruckStatus;
import be.kdg.prog6.landside.port.in.RecognizeTruckUseCase;
import be.kdg.prog6.landside.port.in.command.StartAppointmentCommand;
import be.kdg.prog6.landside.port.out.LoadSchedulePort;
import be.kdg.prog6.landside.port.out.LoadTruckPort;
import be.kdg.prog6.landside.port.out.UpdateSchedulePort;
import be.kdg.prog6.landside.port.out.UpdateTruckStatusPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class RecognizeTruckUseCaseImpl implements RecognizeTruckUseCase {
    private final LoadSchedulePort loadSchedulePort;
    private final LoadTruckPort loadTruckPort;
    private final UpdateSchedulePort updateSchedulePort;
    private final UpdateTruckStatusPort updateTruckStatusPort;

    public RecognizeTruckUseCaseImpl(LoadSchedulePort loadSchedulePort, LoadTruckPort loadTruckPort, UpdateSchedulePort updateSchedulePort, UpdateTruckStatusPort updateTruckStatusPort) {
        this.loadSchedulePort = loadSchedulePort;
        this.loadTruckPort = loadTruckPort;
        this.updateSchedulePort = updateSchedulePort;
        this.updateTruckStatusPort = updateTruckStatusPort;
    }

    @Override
    @Transactional
    public void recognizeTruckLicensePlate(StartAppointmentCommand startAppointmentCommand) {
        LocalDate plannedAppointmentDate = startAppointmentCommand.scheduledTime().toLocalDate();
        Schedule schedule = loadSchedulePort.getScheduleOfTheDay(plannedAppointmentDate);

        Optional<Truck> optionalTruck = loadTruckPort.getTruckByLicensePlate(new LicensePlate(startAppointmentCommand.arrivedTruck().getLicensePlate().licensePlate()));

        if (optionalTruck.isPresent()) {
            Truck truck = optionalTruck.get();
            truck.setStatus(TruckStatus.WEIGHT_BRIDGE);
            updateTruckStatusPort.updateTruckStatus(truck);
        } else {
            throw new NotFoundException("Truck not found with license " + startAppointmentCommand.arrivedTruck().getLicensePlate());
        }

        schedule.startAppointmentForTruckAtTime(startAppointmentCommand.arrivedTruck(), startAppointmentCommand.scheduledTime());

        Optional<Appointment> updatedAppointment = schedule.findAppointmentByTruckAndScheduledTime(
                startAppointmentCommand.arrivedTruck(), startAppointmentCommand.scheduledTime());

        if (updatedAppointment.isPresent()) {
            updateSchedulePort.updateArrivalTime(updatedAppointment.get());
        } else {
            throw new NotFoundException("Appointment not found for truck with license plate: " + startAppointmentCommand.arrivedTruck().getLicensePlate());
        }
    }

}
