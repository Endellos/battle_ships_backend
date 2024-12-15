package be.kdg.battleships.adapters.in.amqp;

import be.kdg.battleships.adapters.config.RabbitMQModuleTopology;
import be.kdg.battleships.adapters.config.events.EventMessage;
import be.kdg.battleships.dtos.PlayerDTO;
import be.kdg.battleships.events.PlayerFinishedGameSessionEvent;
import be.kdg.battleships.ports.in.StartGameSessionCommand;
import be.kdg.battleships.ports.in.StartGameSessionUseCase;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class StartGameSessionInAmqpAdapter {

    private static final Logger logger = LoggerFactory.getLogger(StartGameSessionInAmqpAdapter.class);
    private final StartGameSessionUseCase startGameSessionUseCase;
    private final ObjectMapper objectMapper;


    public StartGameSessionInAmqpAdapter(StartGameSessionUseCase startGameSessionUseCase, ObjectMapper objectMapper) {
        this.startGameSessionUseCase = startGameSessionUseCase;
        this.objectMapper = objectMapper;
    }

    @RabbitListener(queues = RabbitMQModuleTopology.MATCH_MAKING_QUEUE, messageConverter = "#{jackson2JsonMessageConverter}")
    public void handleStartGameSession(EventMessage eventMessage) {
        logger.info(eventMessage.toString());
        eventMessage.getEventBody();
        try {
            // Deserialize the JSON string in eventBody to the appropriate PlayerDTO
            JsonNode rootNode = objectMapper.readTree(eventMessage.getEventBody());

            // Extract player1 and player2 as JsonNode
            JsonNode player1Node = rootNode.path("player1");
            JsonNode player2Node = rootNode.path("player2");

            // Deserialize each JsonNode into PlayerDTO
            PlayerDTO player1 = objectMapper.treeToValue(player1Node, PlayerDTO.class);
            PlayerDTO player2 = objectMapper.treeToValue(player2Node, PlayerDTO.class); // Assuming player2 is also stored in the same JSON

            StartGameSessionCommand startGameSessionCommand = new StartGameSessionCommand(player1, player2);
            logger.info("Received start game session command: {}", startGameSessionCommand);
            startGameSessionUseCase.startGameSession(startGameSessionCommand);

        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

    }


}
