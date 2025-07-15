package be.kdg.prog6.landside.adapters.out.jpa.truck;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "truck", catalog = "landside")
public class TruckJpaEntity {
    @EmbeddedId
    private LicensePlateEmbeddable licensePlate;

    @Column(name = "seller_id", columnDefinition = "varchar(36)")
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID sellerId;

    @Column(name = "status")
    private String status;

    public TruckJpaEntity() {
    }

    public TruckJpaEntity(LicensePlateEmbeddable licensePlate, UUID sellerId) {
        this.licensePlate = licensePlate;
        this.sellerId = sellerId;
    }

    public TruckJpaEntity(LicensePlateEmbeddable licensePlate, UUID sellerId, String status) {
        this.licensePlate = licensePlate;
        this.sellerId = sellerId;
        this.status = status;
    }

    public LicensePlateEmbeddable getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(LicensePlateEmbeddable licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public void setSellerId(UUID sellerId) {
        this.sellerId = sellerId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TruckJpaEntity that = (TruckJpaEntity) o;
        return Objects.equals(licensePlate, that.licensePlate);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(licensePlate);
    }
}
