package be.kdg.prog6.waterside.adapters.in;

import be.kdg.prog6.waterside.adapters.in.dto.PurchaseOrderDTO;
import be.kdg.prog6.waterside.port.in.IssuePurchaseOrderUseCase;
import be.kdg.prog6.waterside.port.in.command.IssuePurchaseOrderCommand;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/issue-purchase-order")
public class IssuePurchaseOrderController {
    private final IssuePurchaseOrderUseCase issuePurchaseOrderUseCase;

    public IssuePurchaseOrderController(IssuePurchaseOrderUseCase issuePurchaseOrderUseCase) {
        this.issuePurchaseOrderUseCase = issuePurchaseOrderUseCase;
    }

    @PostMapping
    public ResponseEntity<String> issuePurchaseOrder(@RequestBody PurchaseOrderDTO purchaseOrderDTO) {
        try {
            IssuePurchaseOrderCommand issuePurchaseOrderCommand = new IssuePurchaseOrderCommand(
                    purchaseOrderDTO.getPurchaseDate(),
                    purchaseOrderDTO.getBuyerId(),
                    purchaseOrderDTO.getPurchaseOrderLines(),
                    false
            );
            issuePurchaseOrderUseCase.issuePurchaseOrder(issuePurchaseOrderCommand);
            return ResponseEntity.ok("Purchase order issued");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to issue purchase order due to: " + e.getMessage());
        }
    }

}
