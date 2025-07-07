package be.kdg.prog6.landside.adapters.out.jpa.warehouse;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "raw_material", catalog = "landside")
public class RawMaterialJpaEntity {

    @Id
    @Column(name = "raw_material_name", unique = true)
    private String materialName;

    public RawMaterialJpaEntity(){}

    public RawMaterialJpaEntity(String materialName) {
        this.materialName = materialName;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }
}
