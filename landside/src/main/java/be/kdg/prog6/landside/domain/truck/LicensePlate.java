package be.kdg.prog6.landside.domain.truck;

import static java.util.Objects.requireNonNull;

public record LicensePlate(String licensePlate) {
    public LicensePlate {
        requireNonNull(licensePlate);
    }

    @Override
    public String toString() {
        return licensePlate;
    }
}
