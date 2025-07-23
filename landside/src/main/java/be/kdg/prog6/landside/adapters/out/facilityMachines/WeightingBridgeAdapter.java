package be.kdg.prog6.landside.adapters.out.facilityMachines;

import be.kdg.prog6.landside.port.out.WeightingBridgePort;
import org.springframework.stereotype.Component;

import java.util.Random;
@Component
public class WeightingBridgeAdapter implements WeightingBridgePort {
    private static final Random random = new Random();

    public WeightingBridgeAdapter() {}

    @Override
    public double getRandomStartingWeight() {
        double startingWeight = 0.25 + (25 - 0.25) * random.nextDouble();
        return Math.round(startingWeight * 100.0) / 100.0;
    }

    @Override
    public double getRandomEndingWeight(double startingWeight) {
        double endingWeight = 0.25 + (startingWeight - 0.25) * random.nextDouble();
        return Math.round(endingWeight * 100.0) / 100.0;
    }
}