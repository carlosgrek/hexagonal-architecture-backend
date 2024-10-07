package be.kdg.prog6.landside.domain;

import lombok.Getter;

import java.util.UUID;

@Getter
public record Seller(UUID sellerId, String name) {
}
