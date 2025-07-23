package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.port.in.CountTrucksUseCase;
import be.kdg.prog6.landside.port.out.CountTrucksQueryPort;
import org.springframework.stereotype.Service;

@Service
public class CountTrucksUseCaseImpl implements CountTrucksUseCase {
    private final CountTrucksQueryPort countTrucksPort;

    public CountTrucksUseCaseImpl(CountTrucksQueryPort countTrucksPort) {
        this.countTrucksPort = countTrucksPort;
    }

    @Override
    public int getTrucksOnSite() {
        return countTrucksPort.countTrucks();
    }

    @Override
    public int getTrucksAtWarehouse() {
        return countTrucksPort.countTrucksAtWarehouse();
    }

    @Override
    public int getTrucksAtWeightBridge() {
        return countTrucksPort.countTrucksAtWeightBridge();
    }
}
