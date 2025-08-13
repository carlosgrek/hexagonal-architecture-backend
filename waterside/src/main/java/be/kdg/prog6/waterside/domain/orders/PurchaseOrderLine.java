package be.kdg.prog6.waterside.domain.orders;

import be.kdg.prog6.common.domain.RawMaterial;

import java.math.BigDecimal;

public record PurchaseOrderLine(RawMaterial rawMaterial, double quantity, BigDecimal pricePerTon) {
}
