package be.kdg.battleships.core;

import be.kdg.battleships.domain.CellState;
import be.kdg.battleships.domain.GameSession;
import be.kdg.battleships.domain.Move;
import be.kdg.battleships.domain.Player;
import be.kdg.battleships.events.GameOverEvent;
import be.kdg.battleships.ports.in.ResignCommand;
import be.kdg.battleships.ports.in.ResignUseCase;
import be.kdg.battleships.ports.out.GameOverPort;
import be.kdg.battleships.ports.out.GameSessionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
public class DefaultResignUseCase implements ResignUseCase {

    private final GameSessionRepository gameSessionRepository;

    private final List<GameOverPort> gameOverPorts;


    public DefaultResignUseCase(GameSessionRepository gameSessionRepository, List<GameOverPort> gameOverPorts) {
        this.gameSessionRepository = gameSessionRepository;

        this.gameOverPorts = gameOverPorts;
    }

    @Override
    public void resign(ResignCommand resignCommand) {
        UUID gameSessionId = resignCommand.gameSessionId();
        UUID playerId = resignCommand.playerId();

        // Fetch the game session
        GameSession gameSession = gameSessionRepository.getGameSessionByUUID(gameSessionId);
        if (gameSession == null) {
            throw new IllegalStateException("Game session with ID " + gameSessionId + " does not exist.");
        }

        // Validate that the resigning player is part of the game
        if (!isPlayerInGame(gameSession, playerId)) {
            throw new IllegalStateException("Player with ID " + playerId + " does not belong to this game.");
        }

        // Process resignation
        gameSession.resignGame(playerId);

        // Handle game over logic
        var event = createGameOverEvent(gameSession);

        for (GameOverPort gameOverPort : gameOverPorts) {
            gameOverPort.handelGameOver(event);

        }

    }

    private boolean isPlayerInGame(GameSession gameSession, UUID playerId) {
        return (gameSession.getPlayer1() != null && gameSession.getPlayer1().getUuid().equals(playerId)) ||
                (gameSession.getPlayer2() != null && gameSession.getPlayer2().getUuid().equals(playerId));
    }

    private GameOverEvent createGameOverEvent(GameSession gameSession) {
        Player winner = gameSession.getWinner();
        UUID loserId = gameSession.getOpponentId(winner.getUuid());
        Player loser = gameSession.getPlayerById(loserId);
        List<CellState> winnerMoves;
        List<CellState> loserMoves;
        try {
            winnerMoves = winner.getMoves().stream().map(Move::cellState).toList();

        } catch (NullPointerException e) {
            winnerMoves = Collections.emptyList();

        }
        try {
            loserMoves = loser.getMoves().stream().map(Move::cellState).toList();
        } catch (NullPointerException e) {
            loserMoves = Collections.emptyList();}


        LocalDateTime startTime = gameSession.getStartTime();
        LocalDateTime endTime = gameSession.getEndTime();
        return new GameOverEvent(gameSession.getUuid(), winner.getUuid(), loserId, winnerMoves, loserMoves, startTime, endTime);
    }
}
