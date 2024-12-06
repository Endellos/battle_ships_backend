package be.kdg.battleships.core;

import be.kdg.battleships.domain.GameSession;
import be.kdg.battleships.dtos.BoardDTO;
import be.kdg.battleships.dtos.GameStateDTO;
import be.kdg.battleships.ports.in.GetGameStateCommand;
import be.kdg.battleships.ports.in.GetGameStateUseCase;
import be.kdg.battleships.ports.out.GameSessionRepository;
import be.kdg.battleships.ports.out.GetGameStatePort;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
public class DefaultGetGameStateUseCase implements GetGameStateUseCase {

    private final GameSessionRepository gameSessionRepository;

    private final ObjectMapper objectMapper;

    private  final GetGameStatePort getGameStatePort;

    private  final Logger logger = org.slf4j.LoggerFactory.getLogger(DefaultGetGameStateUseCase.class);


    public DefaultGetGameStateUseCase(GameSessionRepository gameSessionRepository, ObjectMapper objectMapper, GetGameStatePort getGameStatePort) {
        this.gameSessionRepository = gameSessionRepository;
        this.objectMapper = objectMapper;
        this.getGameStatePort = getGameStatePort;
    }

    @Override
    public void getGameState(GetGameStateCommand command) {
        try {
            var gameSession = gameSessionRepository.getGameSessionByUUID(command.gameSessionId());

            if (gameSession == null) {
                throw new IllegalArgumentException("Game session not found for UUID: " + command.gameSessionId());
            }

            var gameState = constructGameStateDTO(gameSession, command.playerId());

            getGameStatePort.communicateGameState(gameState, command.playerId());
        } catch (Exception e) {
            // Handle the exception (log, notify, or rethrow as needed)
            logger.error("Error while retrieving game state: " + e.getMessage());
            // Optional: throw a custom exception or return a default response
            throw new RuntimeException("Failed to retrieve game state", e);
        }
    }



    private GameStateDTO constructGameStateDTO(GameSession gameSession, UUID playerId) {
        try {
            var player = gameSession.getPlayerById(playerId);
            var board = gameSession.getBoardForPlayer(playerId);

            if (board == null) {
                throw new IllegalArgumentException("Board not found for player ID: " + playerId);
            }

            var boardDto = objectMapper.convertValue(board, BoardDTO.class);
            var opponentUsername = gameSession.getPlayerById(gameSession.getOpponentId(playerId)).getUsername();
            var playerUsername = player.getUsername();
            var isThePlayerTurn = gameSession.getCurrentPlayer().getUuid().equals(playerId);

            return new GameStateDTO(gameSession.getUuid(), boardDto, opponentUsername, playerUsername, isThePlayerTurn, player.getMoves());

        } catch (Exception e) {
            // Handle exceptions specifically for GameState construction
            logger.error("Error constructing GameStateDTO: " + e.getMessage());
            throw new RuntimeException("Failed to construct GameStateDTO", e);
        }
    }


    @Override
    public void getGameSessionForPlayer(UUID playerId) {
        var gameSession = gameSessionRepository.getGameSessionByPlayerId(playerId);
        if (gameSession == null) {
            throw new IllegalArgumentException("No game session found for player ID: " + playerId);
        }
        getGameStatePort.communicateGameSessionForPlayer(gameSession.getUuid(), playerId);
    }

}
