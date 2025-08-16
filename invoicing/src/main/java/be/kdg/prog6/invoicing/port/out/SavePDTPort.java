package be.kdg.prog6.invoicing.port.out;

import be.kdg.prog6.invoicing.domain.PDT;

import java.time.LocalDateTime;
import java.util.UUID;

public interface SavePDTPort {
    PDT savePDT(PDT pdt);
}
