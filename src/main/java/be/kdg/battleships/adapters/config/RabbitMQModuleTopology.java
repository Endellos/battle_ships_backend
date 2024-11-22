package be.kdg.battleships.adapters.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQModuleTopology {


    public static final String LOBBY_EXCHANGE = "lobby-commands";
    public static final String LOBBY_QUEUE = "lobby-queue";


//    }

    @Bean
    TopicExchange lobbyEventsTopicExchange() {
        return new TopicExchange(LOBBY_EXCHANGE);
    }
    @Bean
    Queue lobbyEventsQueue() {
        return new Queue(LOBBY_QUEUE);
    }

    @Bean
    Binding bindGateQueueToTopic(TopicExchange lobbyTopicExchange, Queue lobbyQueue) {
        return BindingBuilder.bind(lobbyQueue).to(lobbyTopicExchange).with("battleships.*");
    }

}
