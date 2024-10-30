package be.kdg.prog6.warehouse.adapters.config;


import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQModuleTopology {

    public static final String WAREHOUSE_EVENTS_QUEUE = "warehouse-events-queue";

    @Bean
    Queue warehouseEventsQueue() {return new Queue(WAREHOUSE_EVENTS_QUEUE);}

}
