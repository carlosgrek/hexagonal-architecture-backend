package be.kdg.prog6.landside.port.in;

import be.kdg.prog6.landside.port.in.command.MakeAppointmentCommand;

@FunctionalInterface
public interface MakeAppointmentUseCase {
    void makeAppointment(MakeAppointmentCommand command);
}
