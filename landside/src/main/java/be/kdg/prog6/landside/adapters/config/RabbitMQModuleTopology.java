package be.kdg.prog6.landside.adapters.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQModuleTopology {

    public static final String APPOINTMENT_EVENTS_FAN_OUT = "appointment-events";
    public static final String WAREHOUSE_EVENTS_FAN_OUT = "warehouse-events";
    public static final String WAREHOUSE_EVENTS_QUEUE = "warehouse-events-queue";


    @Bean
    FanoutExchange appointmentEventsExchange() {return new FanoutExchange(APPOINTMENT_EVENTS_FAN_OUT);}

    @Bean
    FanoutExchange warehouseEventsExchange() {return new FanoutExchange(WAREHOUSE_EVENTS_FAN_OUT);}

    @Bean
    Queue warehouseEventsQueue() {return new Queue(WAREHOUSE_EVENTS_QUEUE);}

    @Bean
    Binding eventsBinding(FanoutExchange warehouseEventsExchange, Queue warehouseEventsQueue) {
        return BindingBuilder.bind(warehouseEventsQueue).to(warehouseEventsExchange);
    }
}
