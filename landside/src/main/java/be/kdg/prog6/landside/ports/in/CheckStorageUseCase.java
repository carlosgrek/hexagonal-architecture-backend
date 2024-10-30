package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.events.WarehouseActivityCreatedEvent;
import jakarta.transaction.Transactional;

public interface CheckStorageUseCase {

    @Transactional
    void checkStorage(WarehouseActivityCreatedEvent event);

}
