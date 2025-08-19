package be.kdg.prog6.waterside.adapters.out.jpa.purchaseOrder;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(catalog = "waterside", name = "purchase_order_line")
public class PurchaseOrderLineJpaEntity {
    @Id
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", columnDefinition = "varchar(36)", unique = true)
    private UUID id;

    @Column(name = "material_type", nullable = false)
    private String materialType;

    @Column(name = "amount_in_tons", nullable = false)
    private double amountInTons;

    @Column(name = "price_per_ton", nullable = false)
    private BigDecimal pricePerTon;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "purchase_order_number", nullable = false)
    private PurchaseOrderJpaEntity purchaseOrder;

    public PurchaseOrderLineJpaEntity() {
    }

    public PurchaseOrderLineJpaEntity(UUID id, String materialType, double amountInTons, BigDecimal pricePerTon, PurchaseOrderJpaEntity purchaseOrder) {
        this.id = id;
        this.materialType = materialType;
        this.amountInTons = amountInTons;
        this.pricePerTon = pricePerTon;
        this.purchaseOrder = purchaseOrder;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getMaterialType() {
        return materialType;
    }

    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }

    public double getAmountInTons() {
        return amountInTons;
    }

    public void setAmountInTons(double amountInTons) {
        this.amountInTons = amountInTons;
    }

    public BigDecimal getPricePerTon() {
        return pricePerTon;
    }

    public void setPricePerTon(BigDecimal pricePerTon) {
        this.pricePerTon = pricePerTon;
    }

    public PurchaseOrderJpaEntity getPurchaseOrder() {
        return purchaseOrder;
    }

    public void setPurchaseOrder(PurchaseOrderJpaEntity purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
    }
}
