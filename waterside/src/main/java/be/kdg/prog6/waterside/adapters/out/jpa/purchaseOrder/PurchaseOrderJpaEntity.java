package be.kdg.prog6.waterside.adapters.out.jpa.purchaseOrder;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table(catalog = "waterside", name = "purchase_order")
public class PurchaseOrderJpaEntity {
    @Id
    @Column(name = "purchase_order_number", columnDefinition = "varchar(36)", unique = true)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID purchaseOrderNumber;


    @Column(name = "purchase_date")
    private LocalDate purchaseDate;

    @Column(name = "buyer_id", columnDefinition = "varchar(36)", unique = true)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID buyerId;

    @Column(name = "fulfilled")
    private boolean fulfilled;

    @OneToMany(mappedBy = "purchaseOrder", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<PurchaseOrderLineJpaEntity> purchaseOrderLines;

    public PurchaseOrderJpaEntity() {
    }

    public PurchaseOrderJpaEntity(UUID purchaseOrderNumber) {
        this.purchaseOrderNumber = purchaseOrderNumber;
    }

    public PurchaseOrderJpaEntity(UUID purchaseOrderNumber, LocalDate purchaseDate, UUID buyerId, boolean fulfilled, List<PurchaseOrderLineJpaEntity> purchaseOrderLines) {
        this.purchaseOrderNumber = purchaseOrderNumber;
        this.purchaseDate = purchaseDate;
        this.buyerId = buyerId;
        this.fulfilled = fulfilled;
        this.purchaseOrderLines = purchaseOrderLines;
    }

    public UUID getPurchaseOrderNumber() {
        return purchaseOrderNumber;
    }

    public void setPurchaseOrderNumber(UUID purchaseOrderNumber) {
        this.purchaseOrderNumber = purchaseOrderNumber;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public UUID getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(UUID buyerId) {
        this.buyerId = buyerId;
    }

    public List<PurchaseOrderLineJpaEntity> getPurchaseOrderLines() {
        return purchaseOrderLines;
    }

    public void setPurchaseOrderLines(List<PurchaseOrderLineJpaEntity> purchaseOrderLines) {
        this.purchaseOrderLines = purchaseOrderLines;
    }

    public boolean isFulfilled() {
        return fulfilled;
    }

    public void setFulfilled(boolean fulfilled) {
        this.fulfilled = fulfilled;
    }
}