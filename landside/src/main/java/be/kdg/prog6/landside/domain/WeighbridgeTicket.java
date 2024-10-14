package be.kdg.prog6.landside.domain;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class WeighbridgeTicket {
    private final String licensePlate;
    private final double grossWeight;
    private final double tareWeight;
    private final double netWeight;
    private final LocalDateTime timestamp;

    public WeighbridgeTicket(String licensePlate, double grossWeight, double tareWeight) {
        this.licensePlate = licensePlate;
        this.grossWeight = grossWeight;
        this.tareWeight = tareWeight;
        this.netWeight = grossWeight - tareWeight;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "WeighbridgeTicket{" +
                "licensePlate='" + licensePlate + '\'' +
                ", grossWeight=" + grossWeight +
                ", tareWeight=" + tareWeight +
                ", netWeight=" + netWeight +
                ", timestamp=" + timestamp +
                '}';
    }
}