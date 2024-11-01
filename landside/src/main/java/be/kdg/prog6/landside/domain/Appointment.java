package be.kdg.prog6.landside.domain;

import be.kdg.prog6.landside.domain.Seller;
import be.kdg.prog6.landside.adapters.in.web.AppointmentController;
import be.kdg.prog6.landside.adapters.out.db.appointment.AppointmentJpaEntity;
import be.kdg.prog6.landside.ports.in.CreateAppointmentCommand;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class Appointment {

    public record AppointmentUUID(UUID uuid) {}
    private AppointmentUUID uuid;
    private Seller.SellerUUID sellerUUID;
    private String licensePlate;
    private RawMaterial rawMaterial;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public AppointmentController.AppointmentDTO toDto() { return new AppointmentController.AppointmentDTO(this); }

    public AppointmentJpaEntity toJpaEntity() { return new AppointmentJpaEntity(this); }

    public Appointment(CreateAppointmentCommand createAppointmentCommand) {
        this.uuid = new AppointmentUUID(UUID.randomUUID());
        this.sellerUUID = createAppointmentCommand.selleruuid();
        this.licensePlate = createAppointmentCommand.licensePlate();
        this.rawMaterial = createAppointmentCommand.rawMaterial();
        this.startTime = createAppointmentCommand.startTime();
        this.endTime = this.startTime.plusHours(1);
    }

    public Appointment(AppointmentJpaEntity appointmentJpaEntity) {
        this.uuid = new AppointmentUUID(UUID.randomUUID());
        this.sellerUUID = new Seller.SellerUUID(appointmentJpaEntity.getSellerUUID());
        this.licensePlate = appointmentJpaEntity.getLicensePlate();
        this.rawMaterial = appointmentJpaEntity.getRawMaterial();
        this.startTime = appointmentJpaEntity.getStartTime();
        this.endTime = this.startTime.plusHours(1);
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "uuid=" + uuid +
                ", selleruuid=" + sellerUUID +
                ", licensePlate='" + licensePlate + '\'' +
                ", rawMaterial=" + rawMaterial +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                '}';
    }
}
