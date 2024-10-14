package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.WeighbridgeTicket;

import java.util.List;

public interface WeighBridgeLoadPort {

    List<WeighbridgeTicket> getAll();
}
