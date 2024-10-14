package be.kdg.prog6.landside.domain;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
public class DailySchedule {
    private final List<TimeSlot> timeSlots;

    public DailySchedule(LocalDateTime startOfDay) {
        this.timeSlots = new ArrayList<>();
        createTimeSlotsForDay(startOfDay);
    }

    private void createTimeSlotsForDay(LocalDateTime startOfDay) {
        LocalDateTime current = startOfDay.withHour(0).withMinute(0).withSecond(0).withNano(0);
        for (int i = 0; i < 24; i++) {
            timeSlots.add(new TimeSlot(current));
            current = current.plusHours(1);
        }
    }

    public TimeSlot getTimeSlot(LocalDateTime time) {
        return timeSlots.stream()
                .filter(slot -> slot.getStartTime().isEqual(time.withMinute(0).withSecond(0).withNano(0)))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No time slot available for the given time."));
    }

    public List<TimeSlot> getTimeSlots() {
        return timeSlots;
    }
}
