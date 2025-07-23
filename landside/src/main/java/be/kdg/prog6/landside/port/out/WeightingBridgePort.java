package be.kdg.prog6.landside.port.out;

public interface WeightingBridgePort {
    double getRandomStartingWeight();
    double getRandomEndingWeight(double startingWeight);
}
