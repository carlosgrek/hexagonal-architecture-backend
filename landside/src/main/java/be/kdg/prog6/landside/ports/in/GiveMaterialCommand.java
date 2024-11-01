package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.RawMaterial;

import java.util.UUID;

public record GiveMaterialCommand(UUID sellerUUID, String licensePlate, RawMaterial rawMaterial) {
}
