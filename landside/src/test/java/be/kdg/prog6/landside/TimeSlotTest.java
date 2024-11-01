package be.kdg.prog6.landside;

import be.kdg.prog6.landside.domain.TimeSlot;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TimeSlotTest {
    private TimeSlot timeSlot;

    @BeforeEach
    void setUp() {
        LocalDateTime startTime = LocalDateTime.of(2024, 11, 12, 12, 0);
        timeSlot = new TimeSlot(startTime);
    }

    @Test
    void testAddAppointmentWithinLimit() {
        for (int i = 0; i < 39; i++) {
            timeSlot.addAppointment(UUID.randomUUID());
        }
        assertEquals(39, timeSlot.getAppointments().size());
        assertTrue(timeSlot.canAddAppointment());
    }

    @Test
    void testAddAppointmentExceedLimit() {
        for (int i = 0; i < 40; i++) {
            timeSlot.addAppointment(UUID.randomUUID());
        }
        assertThrows(IllegalStateException.class, () -> timeSlot.addAppointment(UUID.randomUUID()));
    }
}
