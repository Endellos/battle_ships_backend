package be.kdg.battleships.adapters.out.amqp;

import be.kdg.battleships.adapters.config.RabbitMQModuleTopology;
import be.kdg.battleships.adapters.config.events.EventCatalog;
import be.kdg.battleships.adapters.config.events.EventHeader;
import be.kdg.battleships.adapters.config.events.EventMessage;
import be.kdg.battleships.domain.CellState;
import be.kdg.battleships.events.GameOverEvent;
import be.kdg.battleships.events.PlayerFinishedGameSessionEvent;
import be.kdg.battleships.events.UserPerformance;
import be.kdg.battleships.ports.out.GameOverPort;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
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

        // Create the event headers
        var eventHeader = EventHeader.builder()
                .eventID(UUID.randomUUID())
//                todo: match name with the event catalog
                .eventCatalog(EventCatalog.GAME_OVER_PLAYER_ACHIEVEMENT_EVENT)
                .build();

        try {
            // Convert the gameOverEvent into winner and loser event objects
            var winnerEvent = convertToPlayerFinishedGameSessionEventWinner(gameOverEvent);
            var loserEvent = convertToPlayerFinishedGameSessionEventLoser(gameOverEvent);

            EventMessage eventMessage = EventMessage.builder()
                    .eventHeader(eventHeader)
                    .eventBody(objectMapper.writeValueAsString(winnerEvent))
                    .build();
            // Send the winner event
            rabbitTemplate.convertAndSend(
                    RabbitMQModuleTopology.ACH_EXCHANGE,
                    "user.finished.game.session.q",
                    eventMessage
            );

            log.info("Sent winner event to achievements context: " + winnerEvent);

            // Send the loser event
            rabbitTemplate.convertAndSend(
                    RabbitMQModuleTopology.ACH_EXCHANGE,
                    "user.finished.game.session.q",
                    EventMessage.builder()
                            .eventHeader(eventHeader)
                            .eventBody(objectMapper.writeValueAsString(loserEvent))
                            .build()
            );
            log.info("Sent loser event to achievements context" + loserEvent);

        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize event body", e);
        }
    }

    private PlayerFinishedGameSessionEvent convertToPlayerFinishedGameSessionEventWinner(GameOverEvent gameOverEvent) {
        UUID playerId = gameOverEvent.winnerId();
        UUID sessionId = gameOverEvent.gameSessionId();
        boolean winner = true;
        int misses = gameOverEvent.winnerMoves().stream().filter(cellState -> cellState == CellState.MISS).toList().size();
        int hits = gameOverEvent.winnerMoves().stream().filter(cellState -> cellState == CellState.HIT).toList().size();
        Duration duration = Duration.between(gameOverEvent.startTime(), gameOverEvent.endTime());
        int seconds = (int) duration.getSeconds();
        UserPerformance userPerformance = new UserPerformance(winner, misses, hits, seconds);

        return new PlayerFinishedGameSessionEvent(sessionId, "BattleShip", playerId, userPerformance);


    }

    private PlayerFinishedGameSessionEvent convertToPlayerFinishedGameSessionEventLoser(GameOverEvent gameOverEvent) {
        UUID playerId = gameOverEvent.loserId();
        UUID sessionId = gameOverEvent.gameSessionId();
        boolean winner = false;
        int misses = gameOverEvent.loserMoves().stream().filter(cellState -> cellState == CellState.MISS).toList().size();
        int hits = gameOverEvent.loserMoves().stream().filter(cellState -> cellState == CellState.HIT).toList().size();
        Duration duration = Duration.between(gameOverEvent.startTime(), gameOverEvent.endTime());
        int seconds = (int) duration.getSeconds();
        UserPerformance userPerformance = new UserPerformance(winner, misses, hits, seconds);
        return new PlayerFinishedGameSessionEvent(sessionId, "BattleShip", playerId, userPerformance);


    }


}
