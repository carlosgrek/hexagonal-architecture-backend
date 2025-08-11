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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
public class GetEntityInformationController {
    private final RetrieveEntitiesUseCase retrieveEntitiesUseCase;
    private final WarehouseMapper warehouseMapper;
    private final AppointmentMapper appointmentMapper;
    private final TruckMapper truckMapper;

    public GetEntityInformationController(RetrieveEntitiesUseCase retrieveEntitiesUseCase, WarehouseMapper warehouseMapper, AppointmentMapper appointmentMapper, TruckMapper truckMapper) {
        this.retrieveEntitiesUseCase = retrieveEntitiesUseCase;
        this.warehouseMapper = warehouseMapper;
        this.appointmentMapper = appointmentMapper;
        this.truckMapper = truckMapper;
    }

    @GetMapping
    @RequestMapping("/warehouses")
//    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<List<WarehouseDTO>> getWarehouseInformation() {
        List<WarehouseDTO> warehouseDTOList = retrieveEntitiesUseCase.getAllWarehouses().stream()
                .map(warehouseMapper::toDTO)
                .toList();
        if (warehouseDTOList.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(warehouseDTOList);
        }
    }

    @GetMapping
    @RequestMapping("/warehouses/{id}")
//    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<WarehouseDTO> getWarehouseInformationById(@PathVariable("id") int id) {
        WarehouseDTO warehouseDTO = warehouseMapper.toDTO(retrieveEntitiesUseCase.getWarehouseById(id));
        if (warehouseDTO == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(warehouseDTO);
        }
    }

    @GetMapping
    @RequestMapping("/appointments")
//    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<List<AppointmentDTO>> getAppointmentInformation() {
        List<AppointmentDTO> appointmentDTOList = retrieveEntitiesUseCase.getAllAppointments().stream()
                .map(appointmentMapper::toDTO)
                .toList();
        if (appointmentDTOList.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(appointmentDTOList);
        }
    }

    @GetMapping
    @RequestMapping("/appointments/{id}")
//    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<AppointmentDTO> getAppointmentInformationById(@PathVariable("id") UUID id) {
        AppointmentDTO appointmentDTO = appointmentMapper.toDTO(retrieveEntitiesUseCase.getAppointmentById(new AppointmentId(id)));
        if (appointmentDTO == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(appointmentDTO);
        }
    }

    @GetMapping
    @RequestMapping("/trucks")
//    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<List<TruckDTO>> getTruckInformation() {
        List<TruckDTO> truckDTOList = retrieveEntitiesUseCase.getAllTrucks().stream()
                .map(truckMapper::toDTO)
                .toList();
        if (truckDTOList.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(truckDTOList);
        }
    }

}
