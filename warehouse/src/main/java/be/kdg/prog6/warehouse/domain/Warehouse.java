package be.kdg.prog6.warehouse.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Warehouse {
    private RawMaterial rawMaterial;
    private double currentCapacity;
    private double maxCapacity;

    public Warehouse(RawMaterial rawMaterial, double maxCapacity) {
        this.rawMaterial = rawMaterial;
        this.maxCapacity = maxCapacity;
        this.currentCapacity = 0;
    }

    public boolean canAccept(double incomingAmount) {
        return (this.currentCapacity + incomingAmount) <= maxCapacity * 1.10;
    }

    public boolean isOver80Percent() {
        return (this.currentCapacity / maxCapacity) >= 0.80;
    }

    public void addStock(double amount) {
        this.currentCapacity += amount;
    }

    public void removeStock(double amount) {
        this.currentCapacity -= amount;
    }
}
