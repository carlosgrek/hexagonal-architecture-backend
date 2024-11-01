package be.kdg.prog6.landside.domain;

import be.kdg.prog6.landside.adapters.in.web.TruckDTO;
import be.kdg.prog6.landside.adapters.out.db.truck.TruckJpaEntity;
import be.kdg.prog6.landside.ports.in.CreateTruckCommand;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Truck {

    private String licensePlate;
    private Seller.SellerUUID sellerUUID;
    private RawMaterial rawMaterial;
    private double grossWeight;
    private double tareWeight;
    private double netWeight;

    public TruckDTO toDto() {return new TruckDTO(this);}

    public TruckJpaEntity toJpaEntity() {return new TruckJpaEntity(this);}

    public Truck (CreateTruckCommand createTruckCommand) {
        this.licensePlate = createTruckCommand.licensePlate();
        this.sellerUUID = createTruckCommand.selleruuid();
        this.rawMaterial = createTruckCommand.rawMaterial();
        this.grossWeight = Math.max(0, createTruckCommand.grossWeight());
        this.tareWeight = Math.max(0, createTruckCommand.tareWeight());
        this.netWeight = Math.max(0, calculateNetWeight(this.grossWeight));
    }

    public Truck (TruckJpaEntity truckJpaEntity) {
        this.sellerUUID = new Seller.SellerUUID(truckJpaEntity.getSellerUUID());
        this.licensePlate = truckJpaEntity.getLicensePlate();
        this.rawMaterial = truckJpaEntity.getRawMaterial();
        this.grossWeight = truckJpaEntity.getGrossWeight();
        this.tareWeight = truckJpaEntity.getTareWeight();
        this.netWeight = truckJpaEntity.getNetWeight();
    }

    public double calculateNetWeight(double grossWeight) {
        return grossWeight - this.tareWeight;
    }

    public void updateGrossWeight(double deliveredNetWeight) {
        this.grossWeight = Math.max(0, this.grossWeight - deliveredNetWeight);
    }

    @Override
    public String toString() {
        return "Truck{" +
                "licensePlate='" + licensePlate + '\'' +
                ", sellerUUID=" + sellerUUID +
                ", rawMaterial=" + rawMaterial +
                ", grossWeight=" + grossWeight +
                ", tareWeight=" + tareWeight +
                ", netWeight=" + netWeight +
                '}';
    }
}