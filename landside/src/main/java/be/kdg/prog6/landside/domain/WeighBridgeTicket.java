package be.kdg.prog6.landside.domain;

import be.kdg.prog6.landside.adapters.out.db.weighbridge.WeighBridgeTicketJpaEntity;
import be.kdg.prog6.landside.ports.in.CreateEntryWeighBridgeTicketCommand;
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

    public WeighBridgeTicket(CreateEntryWeighBridgeTicketCommand createEntryWeighBridgeTicketCommand) {
        this.uuid = new WeighbridgeTicketUUID(UUID.randomUUID());
        this.licensePlate = createEntryWeighBridgeTicketCommand.licensePlate();
        this.grossWeight = createEntryWeighBridgeTicketCommand.grossWeight();
        this.tareWeight = createEntryWeighBridgeTicketCommand.tareWeight();
        this.netWeight = createEntryWeighBridgeTicketCommand.netWeight();
        this.entryWeightTime = createEntryWeighBridgeTicketCommand.entryWeightTime();
        this.exitGrossWeight = createEntryWeighBridgeTicketCommand.exitGrossWeight();
        this.exitTareWeight = createEntryWeighBridgeTicketCommand.exitTareWeight();
        this.exitNetWeight = createEntryWeighBridgeTicketCommand.exitNetWeight();
        this.exitWeightTime = createEntryWeighBridgeTicketCommand.exitWeightTime();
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