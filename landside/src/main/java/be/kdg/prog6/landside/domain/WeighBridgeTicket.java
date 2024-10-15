package be.kdg.prog6.landside.domain;

import be.kdg.prog6.landside.adapters.out.db.weighbridge.WeighBridgeTicketJpaEntity;
import be.kdg.prog6.landside.ports.in.CreateWeighBridgeTicketCommand;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
public class WeighBridgeTicket {

    public record WeighbridgeTicketUUID(UUID uuid) {}
    private WeighbridgeTicketUUID uuid;
    private String licensePlate;
    private double grossWeight;
    private double tareWeight;
    private double netWeight;
    private LocalDateTime timestamp;

    public WeighBridgeTicketJpaEntity toJpaEntity() {return new WeighBridgeTicketJpaEntity(this);}

    public WeighBridgeTicket(CreateWeighBridgeTicketCommand createWeighBridgeTicketCommand) {
        this.uuid = new WeighbridgeTicketUUID(UUID.randomUUID());
        this.licensePlate = createWeighBridgeTicketCommand.licensePlate();
        this.grossWeight = createWeighBridgeTicketCommand.grossWeight();
        this.tareWeight = createWeighBridgeTicketCommand.tareWeight();
        this.netWeight = this.grossWeight - this.tareWeight;
        this.timestamp = createWeighBridgeTicketCommand.timestamp();
    }

    public WeighBridgeTicket(WeighBridgeTicketJpaEntity weighBridgeTicketJpaEntity) {
        this.uuid = new WeighbridgeTicketUUID(UUID.randomUUID());
        this.licensePlate = weighBridgeTicketJpaEntity.getLicensePlate();
        this.grossWeight = weighBridgeTicketJpaEntity.getGrossWeight();
        this.tareWeight = weighBridgeTicketJpaEntity.getTareWeight();
        this.netWeight = this.grossWeight - this.tareWeight;
        this.timestamp = weighBridgeTicketJpaEntity.getTimestamp();
    }

    @Override
    public String toString() {
        return "WeighbridgeTicket{" +
                "licensePlate='" + licensePlate + '\'' +
                ", grossWeight=" + grossWeight +
                ", tareWeight=" + tareWeight +
                ", netWeight=" + netWeight +
                ", timestamp=" + timestamp +
                '}';
    }
}