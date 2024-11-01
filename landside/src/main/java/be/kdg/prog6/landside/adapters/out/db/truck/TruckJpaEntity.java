package be.kdg.prog6.landside.adapters.out.db.truck;

import be.kdg.prog6.landside.domain.RawMaterial;
import be.kdg.prog6.landside.domain.Truck;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(catalog = "landside", name = "trucks")
public class TruckJpaEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    private String licensePlate;
    private UUID sellerUUID;
    @Enumerated(EnumType.STRING)
    private RawMaterial rawMaterial;
    private double grossWeight;
    private double tareWeight;
    private double netWeight;

    public TruckJpaEntity(String licensePlate) {this.licensePlate = licensePlate;}

    public Truck toTruck() {return new Truck(this);}

    public TruckJpaEntity(Truck truck) {
        this.licensePlate = truck.getLicensePlate();
        this.sellerUUID = truck.getSellerUUID().uuid();
        this.rawMaterial = truck.getRawMaterial();
        this.grossWeight = truck.getGrossWeight();
        this.tareWeight = truck.getTareWeight();
        this.netWeight = truck.getNetWeight();
    }

    @Override
    public String toString() {
        return "TruckJpaEntity{" +
                "licensePlate='" + licensePlate + '\'' +
                ", sellerUUID=" + sellerUUID +
                ", grossWeight=" + grossWeight +
                ", tareWeight=" + tareWeight +
                ", netWeight=" + netWeight +
                '}';
    }
}
