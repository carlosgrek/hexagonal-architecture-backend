package be.kdg.prog6.landside.adapters.out.rabbitmq;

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
public class RabbitMQLandsideConfig {
    private static final String LANDSIDE_EXCHANGE = "landside_events";
    private static final String PAYLOAD_DUMPED_QUEUE = "payload_dumped_queue";
    private static final String MATERIAL_WEIGHTED_QUEUE = "material_weighted_queue";

    @Bean
    Queue payloadDumpedQueue() {
        return new Queue(PAYLOAD_DUMPED_QUEUE, false);
    }

    @Bean
    Queue materialWeightedQueue() {
        return new Queue(MATERIAL_WEIGHTED_QUEUE, false);
    }


    @Bean
    TopicExchange landsideEventsExchange() {
        return new TopicExchange(LANDSIDE_EXCHANGE);
    }

    @Bean
    Binding bindingMaterialWeightedQueue(Queue materialWeightedQueue, TopicExchange landsideEventsExchange) {
        return BindingBuilder.bind(materialWeightedQueue)
                .to(landsideEventsExchange)
                .with("truck.#.material.weight.#");
    }

    @Bean
    Binding bindingPayloadDumpedQueueQueue(Queue payloadDumpedQueue, TopicExchange landsideEventsExchange) {
        return BindingBuilder.bind(payloadDumpedQueue)
                .to(landsideEventsExchange)
                .with("warehouse.#.dock.#.materials.dumped");
    }

    @Bean(name = "landsideRabbitTemplate")
    RabbitTemplate rabbitTemplate(final ConnectionFactory connectionFactory) {
        final var rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(producerJackson2MessageConverter());
        return rabbitTemplate;
    }

    @Bean(name = "landsideProducerJackson2MessageConverter")
    Jackson2JsonMessageConverter producerJackson2MessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
