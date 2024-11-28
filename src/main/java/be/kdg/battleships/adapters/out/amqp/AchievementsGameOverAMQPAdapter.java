package be.kdg.battleships.adapters.out.amqp;

import be.kdg.battleships.adapters.config.RabbitMQModuleTopology;
import be.kdg.battleships.adapters.config.events.EventCatalog;
import be.kdg.battleships.adapters.config.events.EventHeader;
import be.kdg.battleships.adapters.config.events.EventMessage;
import be.kdg.battleships.events.GameOverEvent;
import be.kdg.battleships.ports.out.GameOverPort;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class AchievementsGameOverAMQPAdapter implements GameOverPort {
    public static final Logger log = LoggerFactory.getLogger(AchievementsGameOverAMQPAdapter.class);
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public AchievementsGameOverAMQPAdapter(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void handelGameOver(GameOverEvent gameOverEvent) {

        // Send game over event to achievements
        var eventHeader = EventHeader.builder().eventID(UUID.randomUUID()).eventCatalog(EventCatalog.GAME_OVER_PLAYER_ACHIEVEMENT_EVENT).build();
        var eventBody = gameOverEvent;

        try {
            rabbitTemplate.convertAndSend(RabbitMQModuleTopology.ACH_EXCHANGE, "battleships.user_finished_game_session", EventMessage.builder().eventHeader(eventHeader).eventBody(objectMapper.writeValueAsString(eventBody)).build());
            log.info("Sent to ach context" );
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
//    private
}
