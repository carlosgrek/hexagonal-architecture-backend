package be.kdg.prog6.landside.port.in;

import be.kdg.prog6.landside.port.in.command.StartAppointmentCommand;

@FunctionalInterface
public interface RecognizeTruckUseCase {
    void recognizeTruckLicensePlate(StartAppointmentCommand startAppointmentCommand);
}
