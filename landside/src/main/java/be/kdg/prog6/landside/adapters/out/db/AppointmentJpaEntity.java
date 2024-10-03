package be.kdg.prog6.landside.adapters.out.db;

import be.kdg.prog6.landside.domain.Appointment;
import be.kdg.prog6.landside.domain.RawMaterial;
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
@Table(catalog = "landside", name = "appointments")
public class AppointmentJpaEntity {

    @Id
    @JdbcTypeCode(Types.VARCHAR)
    private UUID uuid;
    private String seller;
    private String licensePlate;
    private RawMaterial rawMaterial;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public AppointmentJpaEntity(Appointment.AppointmentUUID uuid) {
        this.uuid = uuid.uuid();
    }

    public Appointment toAppointment() {
        return new Appointment(this);
    }

    public AppointmentJpaEntity(Appointment appointment) {
        this.uuid = appointment.getUuid().uuid();
        this.licensePlate = appointment.getLicensePlate();
        this.rawMaterial = appointment.getRawMaterial();
        this.startTime = appointment.getStartTime();
        this.endTime = appointment.getEndTime();
        this.seller = appointment.getSeller();
    }

    @Override
    public String toString() {
        return "AppointmentJpaEntity{" +
                "uuid=" + uuid +
                ", seller='" + seller + '\'' +
                ", licensePlate='" + licensePlate + '\'' +
                ", rawMaterial=" + rawMaterial +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                '}';
    }
}
