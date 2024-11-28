package be.kdg.battleships.adapters.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQModuleTopology {


    public static final String LOBBY_EXCHANGE = "lobby-commands";
    public static final String LOBBY_QUEUE = "lobby-queue";

    public static final String ACHIEVEMENTS_EXCHANGE = "achievements-events";

    public static final String ACHIEVEMENTS_QUEUE = "achievements-queue";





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
    Binding bindLobbyQueueToTopic(TopicExchange lobbyTopicExchange, Queue lobbyQueue) {
        return BindingBuilder.bind(lobbyQueue).to(lobbyTopicExchange).with("battleships.*");
    }


//    @Bean
//    TopicExchange achievementsEventsTopicExchange() {
//        return new TopicExchange(ACHIEVEMENTS_EXCHANGE);
//    }
//    @Bean
//    Queue achievementsEventsQueue() {
//        return new Queue(ACHIEVEMENTS_QUEUE);
//    }
//
//    @Bean
//    Binding bindAchievementsQueueToTopic(TopicExchange achievementsEventsTopicExchange, Queue achievementsEventsQueue) {
//        return BindingBuilder.bind(achievementsEventsQueue).to(achievementsEventsTopicExchange).with("achievements.*");
//    }

}
