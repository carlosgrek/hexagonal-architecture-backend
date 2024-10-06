package be.kdg.prog6.landside.adapters.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQTopology {

    public static final String APPOINTMENT_EVENTS_FAN_OUT = "appointment-events";
    public static final String APPOINTMENT_EVENTS_QUEUE = "appointment-queue";


    @Bean
    FanoutExchange appointmentEventsExchange() {
        return new FanoutExchange(APPOINTMENT_EVENTS_FAN_OUT);
    }

    @Bean
    Queue appointmentEventsQueue() {
        return new Queue(APPOINTMENT_EVENTS_QUEUE);
    }

    @Bean
    Binding eventsBinding(FanoutExchange exchange, Queue queue) {
        return BindingBuilder.bind(queue).to(exchange);
    }



}
