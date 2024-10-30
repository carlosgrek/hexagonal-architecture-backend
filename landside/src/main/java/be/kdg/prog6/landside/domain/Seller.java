package be.kdg.prog6.landside.domain;

import java.util.UUID;

public class Seller {

    private String name;

    private SellerUUID uuid;

    public record SellerUUID(UUID uuid) { }

}
