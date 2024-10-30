package be.kdg.prog6.landside.adapters.out.db.weighbridge;

import be.kdg.prog6.landside.domain.WeighBridgeTicket;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(catalog = "landside", name = "weighbridgetickets")
public class WeighBridgeTicketJpaEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    private UUID uuid;
    private String licensePlate;
    private double grossWeight;
    private double tareWeight;
    private double netWeight;
    private LocalDateTime entryWeightTime;
    private double exitGrossWeight;
    private double exitTareWeight;
    private double exitNetWeight;
    private LocalDateTime exitWeighTime;

    public WeighBridgeTicketJpaEntity(WeighBridgeTicket.WeighbridgeTicketUUID uuid) {
        this.uuid = uuid.uuid();
    }

    public WeighBridgeTicket toWeighbridgeTicket() {
        return new WeighBridgeTicket(this);
    }

    public WeighBridgeTicketJpaEntity(WeighBridgeTicket weighbridgeTicket) {
        this.uuid = weighbridgeTicket.getUuid().uuid();
        this.licensePlate = weighbridgeTicket.getLicensePlate();
        this.grossWeight = weighbridgeTicket.getGrossWeight();
        this.tareWeight = weighbridgeTicket.getTareWeight();
        this.netWeight = weighbridgeTicket.getNetWeight();
        this.entryWeightTime = weighbridgeTicket.getEntryWeightTime();
        this.exitGrossWeight = weighbridgeTicket.getExitGrossWeight();
        this.exitTareWeight = weighbridgeTicket.getExitTareWeight();
        this.exitNetWeight = weighbridgeTicket.getExitNetWeight();
        this.exitWeighTime = weighbridgeTicket.getExitWeightTime();
    }

    @Override
    public String toString() {
        return "WeighBridgeTicketJpaEntity{" +
                "uuid=" + uuid +
                ", licensePlate='" + licensePlate + '\'' +
                ", grossWeight=" + grossWeight +
                ", tareWeight=" + tareWeight +
                ", netWeight=" + netWeight +
                ", entryWeightTime=" + entryWeightTime +
                ", exitGrossWeight=" + exitGrossWeight +
                ", exitTareWeight=" + exitTareWeight +
                ", exitNetWeight=" + exitNetWeight +
                ", exitWeighTime=" + exitWeighTime +
                '}';
    }
}
