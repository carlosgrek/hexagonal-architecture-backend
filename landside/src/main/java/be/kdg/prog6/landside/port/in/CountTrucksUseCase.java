package be.kdg.prog6.landside.port.in;

public interface CountTrucksUseCase {
    int getTrucksOnSite();

    int getTrucksAtWarehouse();

    int getTrucksAtWeightBridge();
}
