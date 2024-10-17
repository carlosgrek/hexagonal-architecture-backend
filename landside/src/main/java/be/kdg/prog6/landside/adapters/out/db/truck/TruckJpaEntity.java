package be.kdg.prog6.landside.adapters.out.db.truck;

import be.kdg.prog6.landside.domain.Truck;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(catalog = "landside", name = "trucks")
public class TruckJpaEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    private String licensePlate;
    private double grossWeight;
    private double tareWeight;
    private double netWeight;

    public TruckJpaEntity(Truck.LicensePlate licensePlate) {this.licensePlate = licensePlate.value();}

    public Truck toTruck() {return new Truck(this);}

    public TruckJpaEntity(Truck truck) {
        this.licensePlate = truck.getLicensePlate().value();
        this.grossWeight = truck.getGrossWeight();
        this.tareWeight = truck.getTareWeight();
        this.netWeight = truck.getNetWeight();
    }

    @Override
    public String toString() {
        return "TruckJpaEntity{" +
                "licensePlate='" + licensePlate + '\'' +
                ", grossWeight=" + grossWeight +
                ", tareWeight=" + tareWeight +
                ", netWeight=" + netWeight +
                '}';
    }
}
