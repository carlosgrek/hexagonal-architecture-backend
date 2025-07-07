package be.kdg.prog6.common.domain;

import java.util.UUID;

import static java.util.Objects.requireNonNull;

public record CustomerId(UUID customerId) {
    public CustomerId{
        requireNonNull(customerId);
    }
}
