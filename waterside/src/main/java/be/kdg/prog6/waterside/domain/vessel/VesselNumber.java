package be.kdg.prog6.waterside.domain.vessel;

public record VesselNumber(int number) {
    public VesselNumber {
        if (number < 0) {
            throw new IllegalArgumentException("Vessel number must be positive!");
        }
    }
}