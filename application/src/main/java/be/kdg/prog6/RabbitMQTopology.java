package be.kdg.prog6;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;

public class RabbitMQTopology {

    @Bean
    Queue activityCreatedQueue() {
        return new Queue("activityCreated", false);
    }

    @Bean
    TopicExchange topicExchange() {
        return new TopicExchange("topicExchange");
    }

    @Bean
    Binding bindingActivityCreatedQueue(Queue activityCreatedQueue, TopicExchange topicExchange) {
        return BindingBuilder
                .bind(activityCreatedQueue)
                .to(topicExchange)
                .with("");
    }
}

