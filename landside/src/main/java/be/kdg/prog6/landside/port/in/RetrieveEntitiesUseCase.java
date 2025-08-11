package be.kdg.prog6.landside.port.in;

import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.domain.appointment.Appointment;
import be.kdg.prog6.landside.domain.appointment.AppointmentId;
import be.kdg.prog6.landside.domain.truck.Truck;

import java.util.List;

public interface RetrieveEntitiesUseCase {
    List<Warehouse> getAllWarehouses();
    Warehouse getWarehouseById(int id);
    List<Appointment> getAllAppointments();
    List<Truck> getAllTrucks();
    Appointment getAppointmentById(AppointmentId id);
}
