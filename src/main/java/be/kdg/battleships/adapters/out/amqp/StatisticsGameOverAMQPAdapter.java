package be.kdg.battleships.adapters.out.amqp;

import be.kdg.battleships.adapters.config.RabbitMQModuleTopology;
import be.kdg.battleships.events.AnalysisGameOverEvent;
import be.kdg.battleships.events.GameOverEvent;
import be.kdg.battleships.ports.out.GameOverPort;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class StatisticsGameOverAMQPAdapter implements GameOverPort {
    public static final Logger log = LoggerFactory.getLogger(AchievementsGameOverAMQPAdapter.class);
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public StatisticsGameOverAMQPAdapter(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void handelGameOver(GameOverEvent gameOverEvent) {
        AnalysisGameOverEvent analysisGameOverEvent = convertToAnalysisGameOverEvent(gameOverEvent);
        // Send analysisGameOverEvent to statistics context
        rabbitTemplate.convertAndSend(
                RabbitMQModuleTopology.DATA_ANALYTICS_EXCHANGE,
                "game.over",
                analysisGameOverEvent
        );

        log.info("Sent game over event to statistics context");

    }

    private AnalysisGameOverEvent convertToAnalysisGameOverEvent(GameOverEvent gameOverEvent) {
        return new AnalysisGameOverEvent(
                gameOverEvent.gameSessionId(),
                "battleships",
                gameOverEvent.winnerId(),
                gameOverEvent.loserId(),
                gameOverEvent.startTime(),
                gameOverEvent.endTime(),
                gameOverEvent.winnerMoves().size(),
                gameOverEvent.loserMoves().size(),
                gameOverEvent.winnerId()
        );
    }
}
