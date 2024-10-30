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
    private LocalDateTime entryWeightTime;
    private double exitGrossWeight;
    private double exitTareWeight;
    private double exitNetWeight;
    private LocalDateTime exitWeightTime;


    public WeighBridgeTicketJpaEntity toJpaEntity() {return new WeighBridgeTicketJpaEntity(this);}

    public WeighBridgeTicket(CreateWeighBridgeTicketCommand createWeighBridgeTicketCommand) {
        this.uuid = new WeighbridgeTicketUUID(UUID.randomUUID());
        this.licensePlate = createWeighBridgeTicketCommand.licensePlate();
        this.grossWeight = createWeighBridgeTicketCommand.grossWeight();
        this.tareWeight = createWeighBridgeTicketCommand.tareWeight();
        this.netWeight = createWeighBridgeTicketCommand.netWeight();
        this.entryWeightTime = createWeighBridgeTicketCommand.entryWeightTime();
        this.exitGrossWeight = createWeighBridgeTicketCommand.exitGrossWeight();
        this.exitTareWeight = createWeighBridgeTicketCommand.exitTareWeight();
        this.exitNetWeight = createWeighBridgeTicketCommand.exitNetWeight();
        this.exitWeightTime = createWeighBridgeTicketCommand.exitWeightTime();
    }


    public WeighBridgeTicket(WeighBridgeTicketJpaEntity weighBridgeTicketJpaEntity) {
        this.uuid = new WeighbridgeTicketUUID(UUID.randomUUID());
        this.licensePlate = weighBridgeTicketJpaEntity.getLicensePlate();
        this.grossWeight = weighBridgeTicketJpaEntity.getGrossWeight();
        this.tareWeight = weighBridgeTicketJpaEntity.getTareWeight();
        this.netWeight = this.grossWeight - this.tareWeight;
        this.entryWeightTime = weighBridgeTicketJpaEntity.getEntryWeightTime();
        this.exitGrossWeight = weighBridgeTicketJpaEntity.getExitGrossWeight();
        this.exitTareWeight = weighBridgeTicketJpaEntity.getExitTareWeight();
        this.exitNetWeight = calculateExitNetWeight();
        this.exitWeightTime = weighBridgeTicketJpaEntity.getExitWeighTime();
    }

    public double calculateExitNetWeight() {
        return exitGrossWeight - exitTareWeight;
    }

    @Override
    public String toString() {
        return "WeighBridgeTicket{" +
                "uuid=" + uuid +
                ", licensePlate='" + licensePlate + '\'' +
                ", grossWeight=" + grossWeight +
                ", tareWeight=" + tareWeight +
                ", netWeight=" + netWeight +
                ", entryWeightTime=" + entryWeightTime +
                ", exitGrossWeight=" + exitGrossWeight +
                ", exitTareWeight=" + exitTareWeight +
                ", exitNetWeight=" + exitNetWeight +
                ", exitWeightTime=" + exitWeightTime +
                '}';
    }
}