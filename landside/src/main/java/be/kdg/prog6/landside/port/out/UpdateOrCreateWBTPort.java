package be.kdg.prog6.landside.port.out;

import be.kdg.prog6.landside.domain.WBT;

public interface UpdateOrCreateWBTPort {
    void createWBT(WBT wbt);
    void updateWBT(WBT wbt);
}
