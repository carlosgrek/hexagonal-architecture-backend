package be.kdg.prog6.landside.events;

import java.time.LocalDate;
import java.util.UUID;

public record AgendaActivityCreated(UUID sellerUUID, LocalDate date) {
}
