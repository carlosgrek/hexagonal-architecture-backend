package be.kdg.prog6.landside.ports.in;

public interface GateControlUseCase {

    boolean openGate(String licensePlate);

    String assignWeighingBridge(String licensePlate);

    String checkArrivalTime(String licensePlate);

}
