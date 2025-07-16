package be.kdg.prog6.landside.adapters.out.jpa.truck;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class LicensePlateEmbeddable {
    @Column(name = "truck_license_plate", unique = true)
    private String truckLicensePlate;

    public LicensePlateEmbeddable() {
    }

    public LicensePlateEmbeddable(String truckLicensePlate) {
        this.truckLicensePlate = truckLicensePlate;
    }

    public String getTruckLicensePlate() {
        return truckLicensePlate;
    }



    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LicensePlateEmbeddable)) return false;
        LicensePlateEmbeddable that = (LicensePlateEmbeddable) o;
        return truckLicensePlate.equals(that.truckLicensePlate);
    }

    @Override
    public int hashCode() {
        return truckLicensePlate.hashCode();
    }

    @Override
    public String toString() {
        return truckLicensePlate;
    }
}


