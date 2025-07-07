package be.kdg.prog6.landside.adapters.in.controller;

import be.kdg.prog6.landside.port.in.CountTrucksUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/count-trucks")
public class CountTrucksController {
    private final CountTrucksUseCase countTrucksUseCase;

    public CountTrucksController(CountTrucksUseCase countTrucksUseCase) {
        this.countTrucksUseCase = countTrucksUseCase;
    }

    @GetMapping("/on-site")
//    @PreAuthorize("hasAuthority('admin')")
    public ResponseEntity<String> countTrucksOnSite() {
        int count = countTrucksUseCase.getTrucksOnSite();
        return ResponseEntity.ok("There are " + count + "trucks on site");
    }

    @GetMapping("/at-warehouse")
//    @PreAuthorize("hasAuthority('admin')")
    public ResponseEntity<String> countTrucksAtWarehouse() {
        int count = countTrucksUseCase.getTrucksAtWarehouse();
        return ResponseEntity.ok("There are " + count + "trucks at the warehouse");
    }

    @GetMapping("/at-weight-bridge")
//    @PreAuthorize("hasAuthority('admin')")
    public ResponseEntity<String> countTrucksAtWeightBridge() {
        int count = countTrucksUseCase.getTrucksAtWeightBridge();
        return ResponseEntity.ok("There are " + count + "trucks at the weight bridge");
    }
}
