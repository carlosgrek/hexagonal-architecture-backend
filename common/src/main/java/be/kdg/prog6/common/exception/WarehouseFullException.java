package be.kdg.prog6.common.exception;

public class WarehouseFullException extends RuntimeException{
    public WarehouseFullException(String message) {
        super(message);
    }
}
