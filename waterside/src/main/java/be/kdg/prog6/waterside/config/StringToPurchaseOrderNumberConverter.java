package be.kdg.prog6.waterside.config;

import be.kdg.prog6.waterside.domain.orders.OrderNumber;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class StringToPurchaseOrderNumberConverter implements Converter<String, OrderNumber> {

    @Override
    public OrderNumber convert(String source) {
        return new OrderNumber(UUID.fromString(source));
    }
}
