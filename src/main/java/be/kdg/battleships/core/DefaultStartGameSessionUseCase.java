package be.kdg.battleships.core;

import be.kdg.battleships.domain.GameSession;
import be.kdg.battleships.domain.Player;
import be.kdg.battleships.ports.in.StartGameSessionCommand;
import be.kdg.battleships.ports.in.StartGameSessionUseCase;
import be.kdg.battleships.ports.out.GameSessionCreatedPort;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DefaultStartGameSessionUseCase implements StartGameSessionUseCase {

    private final ObjectMapper objectMapper;

    Logger logger = LoggerFactory.getLogger(DefaultStartGameSessionUseCase.class);

     private  final GameSessionCreatedPort gameSessionCreatedPort;

    public DefaultStartGameSessionUseCase(ObjectMapper objectMapper, GameSessionCreatedPort gameSessionCreatedPort) {
        this.objectMapper = objectMapper;


        this.gameSessionCreatedPort = gameSessionCreatedPort;
    }

    @Override
    public void startGameSession(StartGameSessionCommand command) {

        Player player1 = new Player(command.player1().uuid(), command.player1().username());
        Player player2 = new Player(command.player2().uuid(), command.player2().username());

        GameSession gameSession = new GameSession(player1, player2);
//        gameSessionCreatedPorts.forEach(gameSessionCreatedPort -> gameSessionCreatedPort.gameSessionCreated(gameSession));
        gameSessionCreatedPort.gameSessionCreated(gameSession);
        logger.info("Game session created: " + gameSession.getUuid());

        }






    }
