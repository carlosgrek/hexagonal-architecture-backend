package be.kdg.prog6.landside.ports.in;

public record CreateTruckCommand(
        String licensePlate,
        double grossWeight,
        double tareWeight,
        double netWeight) {
}
