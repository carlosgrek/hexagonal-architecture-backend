package be.kdg.prog6.waterside.adapters.in;

import be.kdg.prog6.waterside.adapters.in.dto.PurchaseOrderDetailsDTO;
import be.kdg.prog6.waterside.adapters.in.mapper.PurchaseOrderMapper;
import be.kdg.prog6.waterside.port.in.GetPurchaseOrdersUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/get-purchase-orders")
public class GetPurchaseOrdersController {
    private final GetPurchaseOrdersUseCase getPurchaseOrdersUseCase;
    private final PurchaseOrderMapper purchaseOrderMapper;

    public GetPurchaseOrdersController(GetPurchaseOrdersUseCase getPurchaseOrdersUseCase, PurchaseOrderMapper purchaseOrderMapper) {
        this.getPurchaseOrdersUseCase = getPurchaseOrdersUseCase;
        this.purchaseOrderMapper = purchaseOrderMapper;
    }

    @GetMapping("/fulfilled")
    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<List<PurchaseOrderDetailsDTO>> getFulfilledOrders() {
        List<PurchaseOrderDetailsDTO> result = getPurchaseOrdersUseCase.getFulfilledOrders()
                .stream().map(purchaseOrderMapper::toDTO)
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/unfulfilled")
    @PreAuthorize("hasAuthority('user')")
    public ResponseEntity<List<PurchaseOrderDetailsDTO>> getUnfulfilledOrders() {
        List<PurchaseOrderDetailsDTO> result = getPurchaseOrdersUseCase.getUnfulfilledOrders()
                .stream().map(purchaseOrderMapper::toDTO)
                .toList();
        return ResponseEntity.ok(result);
    }
}