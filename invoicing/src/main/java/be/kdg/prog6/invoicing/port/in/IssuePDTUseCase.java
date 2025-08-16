package be.kdg.prog6.invoicing.port.in;

import be.kdg.prog6.invoicing.port.in.command.CreatePDTCommand;
import be.kdg.prog6.invoicing.port.in.command.EnrichPDTCommand;

public interface IssuePDTUseCase {
    void createPDT(CreatePDTCommand command);
    void updatePDT(EnrichPDTCommand command);
}
