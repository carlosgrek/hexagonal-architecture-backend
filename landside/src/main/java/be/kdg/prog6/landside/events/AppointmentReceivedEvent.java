package be.kdg.prog6.landside.events;

import be.kdg.prog6.landside.domain.Appointment;

public record AppointmentReceivedEvent(Appointment appointment) {
}
