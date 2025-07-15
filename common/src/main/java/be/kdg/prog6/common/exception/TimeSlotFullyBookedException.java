package be.kdg.prog6.common.exception;

public class TimeSlotFullyBookedException extends RuntimeException {
    public TimeSlotFullyBookedException(String message) {
        super(message);
    }

    public TimeSlotFullyBookedException(String message, Throwable cause) {
        super(message, cause);
    }
}