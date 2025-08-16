package be.kdg.prog6.waterside.adapters.in;

import be.kdg.prog6.waterside.adapters.in.dto.ManageOperationDTO;
import be.kdg.prog6.waterside.domain.vessel.InspectionOperation;
import be.kdg.prog6.waterside.port.in.GetOutstandingInspectionsUseCase;
import be.kdg.prog6.waterside.port.in.ManageOperationsUseCase;
import be.kdg.prog6.waterside.port.in.command.UpdateOperationCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/operations")
public class OperationsController {
    private final GetOutstandingInspectionsUseCase useCase;
    private final ManageOperationsUseCase manageOperationsUseCase;
    private static final Logger log = LoggerFactory.getLogger(OperationsController.class);

    public OperationsController(GetOutstandingInspectionsUseCase useCase, ManageOperationsUseCase manageOperationsUseCase) {
        this.useCase = useCase;
        this.manageOperationsUseCase = manageOperationsUseCase;
    }

    @GetMapping("/inspection/outstanding")
    public ResponseEntity<String> getOutstandingInspections() {
        List<InspectionOperation> outstandingInspections = useCase.getOutstandingInspections();
        return ResponseEntity.ok(outstandingInspections.toString());
    }

    @PostMapping("/bunkering/update")
    public ResponseEntity<String> manageBunkering(@RequestBody ManageOperationDTO dto) {
       try {
            UpdateOperationCommand updateOperationCommand
                    = new UpdateOperationCommand(dto.getOrderNumber(), dto.isCompleted());
            manageOperationsUseCase.updateBunkerStatus(updateOperationCommand);
            return ResponseEntity.ok("Bunkering updated!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @PostMapping("/inspection/update")
    public ResponseEntity<String> manageInspection(@RequestBody ManageOperationDTO dto) {
        try {
            UpdateOperationCommand updateOperationCommand
                    = new UpdateOperationCommand(dto.getOrderNumber(), dto.isCompleted());
            manageOperationsUseCase.updateInspectionStatus(updateOperationCommand);
            return ResponseEntity.ok("Inspection updated!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}