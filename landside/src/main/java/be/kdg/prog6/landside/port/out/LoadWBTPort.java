package be.kdg.prog6.landside.port.out;

import be.kdg.prog6.landside.domain.WBT;

@FunctionalInterface
public interface LoadWBTPort {
    WBT loadWBT(String licensePlate);
}
