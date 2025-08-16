package be.kdg.prog6.waterside.adapters.in;

import be.kdg.prog6.waterside.adapters.in.dto.InputShippingOrderDTO;
import be.kdg.prog6.waterside.domain.orders.OrderNumber;
import be.kdg.prog6.waterside.port.in.InputShippingOrderUseCase;
import be.kdg.prog6.waterside.port.in.MatchPOWithSOUseCase;
import be.kdg.prog6.waterside.port.in.command.InputShippingOrderCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shipping-orders")
public class ShippingOrderController {
    private static final Logger log = LoggerFactory.getLogger(ShippingOrderController.class);
    private final InputShippingOrderUseCase inputShippingOrderUseCase;
    private final MatchPOWithSOUseCase matchPOWithSOUseCase;

    public ShippingOrderController(InputShippingOrderUseCase inputShippingOrderUseCase, MatchPOWithSOUseCase matchPOWithSOUseCase) {
        this.inputShippingOrderUseCase = inputShippingOrderUseCase;
        this.matchPOWithSOUseCase = matchPOWithSOUseCase;
    }

    @PostMapping
    public ResponseEntity<String> inputShippingOrder(@RequestBody InputShippingOrderDTO dto) {
        log.info("Input shipping order request received {} {} {} {}", dto.getPurchaseOrderNumber(), dto.getVesselNumber(), dto.getEstimatedArrivalDate(), dto.getEstimatedDepartureDate());
        InputShippingOrderCommand command =
                new InputShippingOrderCommand(
                        dto.getPurchaseOrderNumber(),
                        dto.getVesselNumber(),
                        dto.getEstimatedArrivalDate(),
                        dto.getEstimatedDepartureDate()
                );
        inputShippingOrderUseCase.inputShippingOrder(command);
        return ResponseEntity.ok("Shipping order created");
    }

    @GetMapping("/{shippingOrderNumber}/match/{purchaseOrderNumber}")
    public ResponseEntity<String> matchPurchaseOrder(@PathVariable("shippingOrderNumber") OrderNumber shippingOrderNumber,
                                                     @PathVariable("purchaseOrderNumber") OrderNumber purchaseOrderNumber) {
        try {
            boolean isMatching = matchPOWithSOUseCase.isSOMatchingWithPO(purchaseOrderNumber, shippingOrderNumber);
            if (isMatching) {
                return ResponseEntity.ok("Purchase order matches shipping order!");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Purchase order does not match shipping order!");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
        }
    }
}