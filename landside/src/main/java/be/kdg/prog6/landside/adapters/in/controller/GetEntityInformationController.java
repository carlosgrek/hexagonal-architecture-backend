package be.kdg.prog6.landside.adapters.in.controller;

import be.kdg.prog6.landside.adapters.in.dto.react.AppointmentDTO;
import be.kdg.prog6.landside.adapters.in.dto.react.TruckDTO;
import be.kdg.prog6.landside.adapters.in.dto.react.WarehouseDTO;
import be.kdg.prog6.landside.adapters.in.mapper.AppointmentMapper;
import be.kdg.prog6.landside.adapters.in.mapper.TruckMapper;
import be.kdg.prog6.landside.adapters.in.mapper.WarehouseMapper;
import be.kdg.prog6.landside.domain.appointment.AppointmentId;
import be.kdg.prog6.landside.port.in.RetrieveEntitiesUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping
public class GetEntityInformationController {
    private final RetrieveEntitiesUseCase retrieveEntitiesUseCase;
    private final WarehouseMapper warehouseMapper;
    private final AppointmentMapper appointmentMapper;
    private final TruckMapper truckMapper;

    public GetEntityInformationController(
            RetrieveEntitiesUseCase retrieveEntitiesUseCase,
            WarehouseMapper warehouseMapper,
            AppointmentMapper appointmentMapper,
            TruckMapper truckMapper) {
        this.retrieveEntitiesUseCase = retrieveEntitiesUseCase;
        this.warehouseMapper = warehouseMapper;
        this.appointmentMapper = appointmentMapper;
        this.truckMapper = truckMapper;
    }

    @GetMapping("/warehouses")
    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<List<WarehouseDTO>> getWarehouseInformation() {
        List<WarehouseDTO> warehouseDTOList = retrieveEntitiesUseCase.getAllWarehouses().stream()
                .map(warehouseMapper::toDTO)
                .toList();
        return ResponseEntity.ok(warehouseDTOList);
    }

    @GetMapping("/warehouses/{id}")
    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<WarehouseDTO> getWarehouseInformationById(@PathVariable int id) {
        var warehouse = retrieveEntitiesUseCase.getWarehouseById(id);
        return warehouse == null ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(warehouseMapper.toDTO(warehouse));
    }

    @GetMapping("/appointments")
    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<List<AppointmentDTO>> getAppointmentInformation() {
        List<AppointmentDTO> appointmentDTOList = retrieveEntitiesUseCase.getAllAppointments().stream()
                .map(appointmentMapper::toDTO)
                .toList();
        return ResponseEntity.ok(appointmentDTOList);
    }

    @GetMapping("/appointments/{id}")
    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<AppointmentDTO> getAppointmentInformationById(@PathVariable UUID id) {
        var appointment = retrieveEntitiesUseCase.getAppointmentById(new AppointmentId(id));
        return appointment == null ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(appointmentMapper.toDTO(appointment));
    }

    @GetMapping("/trucks")
    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<List<TruckDTO>> getTruckInformation() {
        List<TruckDTO> truckDTOList = retrieveEntitiesUseCase.getAllTrucks().stream()
                .map(truckMapper::toDTO)
                .toList();
        return ResponseEntity.ok(truckDTOList);
    }
}