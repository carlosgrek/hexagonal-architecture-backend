package be.kdg.prog6.warehouse.adapters.out.rabbitmq;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQWarehouseConfig {
    private static final String WAREHOUSE_EXCHANGE = "warehouse_events";
    private static final String WAREHOUSE_ACTIVITY_CREATED_QUEUE = "warehouse_activity_created";

    @Bean
    TopicExchange warehouseEventsExchange() {
        return new TopicExchange(WAREHOUSE_EXCHANGE);
    }

    @Bean
    Queue warehouseActivityCreatedQueue() {
        return new Queue(WAREHOUSE_ACTIVITY_CREATED_QUEUE, false);
    }

    @Bean
    Binding bindingWarehouseActivityCreatedQueue(Queue warehouseActivityCreatedQueue, TopicExchange warehouseEventsExchange) {
        return BindingBuilder
                .bind(warehouseActivityCreatedQueue)
                .to(warehouseEventsExchange)
                .with("warehouse.#.activity.created");
    }

    @Bean(name = "warehouseRabbitTemplate")
    RabbitTemplate rabbitTemplate(final ConnectionFactory connectionFactory) {
        final var rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(producerJackson2MessageConverter());
        return rabbitTemplate;
    }

    @Bean(name = "warehouseProducerJackson2MessageConverter")
    Jackson2JsonMessageConverter producerJackson2MessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
