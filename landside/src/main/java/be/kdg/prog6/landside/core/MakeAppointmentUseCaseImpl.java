package be.kdg.prog6.landside.core;

import be.kdg.prog6.common.exception.WarehouseFullException;
import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.domain.appointment.Schedule;
import be.kdg.prog6.landside.port.in.MakeAppointmentUseCase;
import be.kdg.prog6.landside.port.in.command.MakeAppointmentCommand;
import be.kdg.prog6.landside.port.out.LoadSchedulePort;
import be.kdg.prog6.landside.port.out.LoadWarehousePort;
import be.kdg.prog6.landside.port.out.UpdateSchedulePort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class MakeAppointmentUseCaseImpl implements MakeAppointmentUseCase {
    private final LoadSchedulePort loadSchedulePort;
    private final UpdateSchedulePort updateSchedulePort;
    private final LoadWarehousePort loadWarehousePort;

    public MakeAppointmentUseCaseImpl(LoadSchedulePort loadSchedulePort, UpdateSchedulePort updateSchedulePort, LoadWarehousePort loadWarehousePort) {
        this.loadSchedulePort = loadSchedulePort;
        this.updateSchedulePort = updateSchedulePort;
        this.loadWarehousePort = loadWarehousePort;
    }

    @Override
    @Transactional
    public void makeAppointment(MakeAppointmentCommand command) {
        LocalDate date = command.dateTime().toLocalDate();
        Warehouse warehouse = loadWarehousePort.loadWarehouseByCustomerAndMaterial(command.sellerId(), command.rawMaterial());
        Schedule schedule = loadSchedulePort.loadOrCreateScheduleForDay(date);

        if (!warehouse.isAboveMaxCapacity()) {
            schedule.registerTruckAppointment(
                    command.dateTime(),
                    command.truckLicensePlate(),
                    command.sellerId(),
                    command.rawMaterial());
        } else {
            throw new WarehouseFullException("The warehouse capacity is at its maximum. Cannot book an appointment");
        }

        updateSchedulePort.updateSchedule(schedule);
    }
}
