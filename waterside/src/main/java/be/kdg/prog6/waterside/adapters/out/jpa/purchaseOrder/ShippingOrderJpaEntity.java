package be.kdg.prog6.waterside.adapters.out.jpa.purchaseOrder;

import be.kdg.prog6.waterside.adapters.out.jpa.operations.bunkering.BunkeringOperationJpaEntity;
import be.kdg.prog6.waterside.adapters.out.jpa.operations.inspection.InspectionOperationJpaEntity;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(catalog = "waterside", name = "shipping_order")
public class ShippingOrderJpaEntity {
    @Id
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "purchase_order_number", columnDefinition = "varchar(36)", unique = true)
    private UUID purchaseOrderNumber;

    @Column(name = "vessel_number", unique = true)
    private int vesselNumber;

    @Column(name = "estimated_arrival_date")
    private LocalDate estimatedArrivalDate;

    @Column(name = "estimated_departure_date")
    private LocalDate estimatedDepartureDate;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "inspection_operation_id")
    private InspectionOperationJpaEntity inspectionOperation;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "bunkering_operation_id")
    private BunkeringOperationJpaEntity bunkeringOperation;

    public ShippingOrderJpaEntity() {
    }

    public ShippingOrderJpaEntity(UUID purchaseOrderNumber, int vesselNumber, LocalDate estimatedArrivalDate, LocalDate estimatedDepartureDate, InspectionOperationJpaEntity inspectionOperation) {
        this.purchaseOrderNumber = purchaseOrderNumber;
        this.vesselNumber = vesselNumber;
        this.estimatedArrivalDate = estimatedArrivalDate;
        this.estimatedDepartureDate = estimatedDepartureDate;
        this.inspectionOperation = inspectionOperation;
    }

    public ShippingOrderJpaEntity(UUID purchaseOrderNumber, int vesselNumber, LocalDate estimatedArrivalDate, LocalDate estimatedDepartureDate, InspectionOperationJpaEntity inspectionOperation, BunkeringOperationJpaEntity bunkeringOperation) {
        this.purchaseOrderNumber = purchaseOrderNumber;
        this.vesselNumber = vesselNumber;
        this.estimatedArrivalDate = estimatedArrivalDate;
        this.estimatedDepartureDate = estimatedDepartureDate;
        this.inspectionOperation = inspectionOperation;
        this.bunkeringOperation = bunkeringOperation;
    }

    public UUID getPurchaseOrderNumber() {
        return purchaseOrderNumber;
    }

    public void setPurchaseOrderNumber(UUID purchaseOrderNumber) {
        this.purchaseOrderNumber = purchaseOrderNumber;
    }

    public int getVesselNumber() {
        return vesselNumber;
    }

    public void setVesselNumber(int vesselNumber) {
        this.vesselNumber = vesselNumber;
    }

    public LocalDate getEstimatedArrivalDate() {
        return estimatedArrivalDate;
    }

    public void setEstimatedArrivalDate(LocalDate estimatedArrivalDate) {
        this.estimatedArrivalDate = estimatedArrivalDate;
    }

    public LocalDate getEstimatedDepartureDate() {
        return estimatedDepartureDate;
    }

    public void setEstimatedDepartureDate(LocalDate estimatedDepartureDate) {
        this.estimatedDepartureDate = estimatedDepartureDate;
    }

    public InspectionOperationJpaEntity getInspectionOperation() {
        return inspectionOperation;
    }

    public void setInspectionOperation(InspectionOperationJpaEntity inspectionOperation) {
        this.inspectionOperation = inspectionOperation;
    }

    public BunkeringOperationJpaEntity getBunkeringOperation() {
        return bunkeringOperation;
    }

    public void setBunkeringOperation(BunkeringOperationJpaEntity bunkeringOperation) {
        this.bunkeringOperation = bunkeringOperation;
    }

    @Override
    public String toString() {
        return "ShippingOrderJpaEntity{" +
                "purchaseOrderNumber=" + purchaseOrderNumber +
                ", vesselNumber=" + vesselNumber +
                ", estimatedArrivalDate=" + estimatedArrivalDate +
                ", estimatedDepartureDate=" + estimatedDepartureDate +
                ", inspectionOperation=" + inspectionOperation +
                ", bunkeringOperation=" + bunkeringOperation +
                '}';
    }
}