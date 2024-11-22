package be.kdg.battleships.adapters.in.web;

import be.kdg.battleships.ports.in.PlayerDTO;
import be.kdg.battleships.ports.in.StartGameSessionCommand;
import be.kdg.battleships.ports.in.StartGameSessionUseCase;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller

public class GameSessionController {
    private final StartGameSessionUseCase startGameSessionUseCase;
    private final ObjectMapper objectMapper;

    public GameSessionController(StartGameSessionUseCase startGameSessionUseCase, ObjectMapper objectMapper) {
        this.startGameSessionUseCase = startGameSessionUseCase;
        this.objectMapper = objectMapper;
    }

    @PostMapping("/game/start")
    public ResponseEntity<String> startGame(@RequestBody String eventBody) {
        try {
            // Parse the incoming JSON
            JsonNode rootNode = objectMapper.readTree(eventBody);
            JsonNode player1Node = rootNode.path("player1");
            JsonNode player2Node = rootNode.path("player2");

            // Deserialize JSON nodes into PlayerDTO objects
            PlayerDTO player1 = objectMapper.treeToValue(player1Node, PlayerDTO.class);
            PlayerDTO player2 = objectMapper.treeToValue(player2Node, PlayerDTO.class);

            // Create StartGameSessionCommand and invoke the use case
            StartGameSessionCommand command = new StartGameSessionCommand(player1, player2);
            startGameSessionUseCase.startGameSession(command);

            // Return a success response
            return ResponseEntity.ok("Game session started successfully.");

        } catch (JsonProcessingException e) {
            // Handle JSON processing errors
            return ResponseEntity.badRequest().body("Invalid JSON format: " + e.getMessage());
        } catch (Exception e) {
            // Handle other unexpected exceptions
            return ResponseEntity.status(500).body("Internal server error: " + e.getMessage());
        }
    }
}


