package be.kdg.prog6.landside.domain.truck;

import be.kdg.prog6.common.domain.CustomerId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

public class Truck {
    private LicensePlate licensePlate;
    private CustomerId sellerId;
    private TruckStatus status;
    private static final Logger LOG = LoggerFactory.getLogger(Truck.class);

    public Truck() {
    }

    public Truck(LicensePlate licensePlate, CustomerId sellerId, TruckStatus status) {
        this.licensePlate = licensePlate;
        this.sellerId = sellerId;
        this.status = status;
    }

    public Truck(LicensePlate licensePlate) {
        this.licensePlate = licensePlate;
    }

    public LicensePlate getLicensePlate() {
        return licensePlate;
    }

    public CustomerId getSellerId() {
        return sellerId;
    }

    public void setSellerId(CustomerId sellerId) {
        this.sellerId = sellerId;
    }

    public TruckStatus getStatus() {
        return status;
    }

    public void setStatus(TruckStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Truck truck = (Truck) o;
        return Objects.equals(licensePlate, truck.licensePlate);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(licensePlate);
    }
}
