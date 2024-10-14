package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.domain.WeighbridgeTicket;
import be.kdg.prog6.landside.ports.in.WeighBridgeUseCase;
import org.springframework.stereotype.Service;

@Service
public class DefaultWeighbridgeUseCase implements WeighBridgeUseCase {

    private final WeightBridgeLoadPort weightBridgeLoadPort;

    public WeighbridgeTicket weighTruck(Truck truck, double grossWeight) {
        return new WeighbridgeTicket(truck.getLicensePlate(), grossWeight, truck.getTareWeight());
    }
}