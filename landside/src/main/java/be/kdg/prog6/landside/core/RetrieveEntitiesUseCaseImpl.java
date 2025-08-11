package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.domain.appointment.Appointment;
import be.kdg.prog6.landside.domain.appointment.AppointmentId;
import be.kdg.prog6.landside.domain.truck.Truck;
import be.kdg.prog6.landside.port.in.RetrieveEntitiesUseCase;
import be.kdg.prog6.landside.port.out.LoadSchedulePort;
import be.kdg.prog6.landside.port.out.LoadTruckPort;
import be.kdg.prog6.landside.port.out.LoadWarehousePort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RetrieveEntitiesUseCaseImpl implements RetrieveEntitiesUseCase {
    private final LoadWarehousePort loadWarehousePort;
    private final LoadTruckPort loadTruckPort;
    private final LoadSchedulePort loadSchedulePort;

    public RetrieveEntitiesUseCaseImpl(LoadWarehousePort loadWarehousePort, LoadTruckPort loadTruckPort, LoadSchedulePort loadSchedulePort) {
        this.loadWarehousePort = loadWarehousePort;
        this.loadTruckPort = loadTruckPort;
        this.loadSchedulePort = loadSchedulePort;
    }

    @Override
    public List<Warehouse> getAllWarehouses() {
        return loadWarehousePort.getAllWarehouses();
    }

    @Override
    public Warehouse getWarehouseById(int id) {
        return loadWarehousePort.loadWarehouseByNumber(id);
    }

    @Override
    @Transactional
    public List<Appointment> getAllAppointments() {
        return loadSchedulePort.getAllAppointments();
    }

    @Override
    public List<Truck> getAllTrucks() {
        return loadTruckPort.getAllTrucks();
    }

    @Override
    @Transactional
    public Appointment getAppointmentById(AppointmentId id) {
        return loadSchedulePort.getAppointmentById(id);
    }
}
