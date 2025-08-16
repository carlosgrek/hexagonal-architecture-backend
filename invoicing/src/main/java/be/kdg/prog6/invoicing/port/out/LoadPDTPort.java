package be.kdg.prog6.invoicing.port.out;

import be.kdg.prog6.invoicing.domain.PDT;

import java.time.LocalDateTime;

public interface LoadPDTPort {
    PDT loadPDTForUpdate(String licensePlate, LocalDateTime time);
}