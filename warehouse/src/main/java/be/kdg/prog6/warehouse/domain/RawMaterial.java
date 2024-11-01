package be.kdg.prog6.warehouse.domain;

import lombok.Getter;

@Getter
public enum RawMaterial {
    GYPSUM(1, 13),
    IRON_ORE(5, 110),
    CEMENT(3, 95),
    PETCOKE(10, 210),
    SLAG(7, 160);

    private final int storagePricePerTonPerDay;
    private final int pricePerTon;

    RawMaterial(int storagePricePerTonPerDay, int pricePerTon) {
        this.storagePricePerTonPerDay = storagePricePerTonPerDay;
        this.pricePerTon = pricePerTon;
    }

}

