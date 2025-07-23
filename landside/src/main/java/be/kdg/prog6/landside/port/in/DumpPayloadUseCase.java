package be.kdg.prog6.landside.port.in;

import be.kdg.prog6.landside.port.in.command.DumpPayloadCommand;

public interface DumpPayloadUseCase {
    void dumpTruckPayload(DumpPayloadCommand command);
}
