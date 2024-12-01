package be.kdg.battleships.core;

import be.kdg.battleships.domain.CellState;
import be.kdg.battleships.domain.GameSession;
import be.kdg.battleships.domain.Move;
import be.kdg.battleships.domain.Player;
import be.kdg.battleships.events.GameOverEvent;
import be.kdg.battleships.ports.in.GameOverUseCase;
import be.kdg.battleships.ports.out.GameOverPort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class DefaultGameOverUseCase implements GameOverUseCase {

    private List<GameOverPort> gameOverPorts;

    public DefaultGameOverUseCase(List<GameOverPort> gameOverPorts) {
        this.gameOverPorts = gameOverPorts;
    }


    @Override
    public void handelGameOver(GameSession gameSession) {

        GameOverEvent gameOverEvent = createGameOverEvent(gameSession);
        gameOverPorts.forEach(gameOverPort -> gameOverPort.handelGameOver(gameOverEvent));
    }

    private GameOverEvent createGameOverEvent(GameSession gameSession) {
        Player winner = gameSession.getWinner();
        UUID loserId = gameSession.getOpponentId(winner.getUuid());
        Player loser = gameSession.getPlayerById(loserId);
        List<CellState> winnerMoves;
        List<CellState> loserMoves;
        try {
            winnerMoves = winner.getMoves().stream().map(Move::cellState).toList();
            loserMoves = loser.getMoves().stream().map(Move::cellState).toList();
        } catch (NullPointerException e) {
            winnerMoves = new ArrayList<>();
            loserMoves = new ArrayList<>();
        }

        LocalDateTime startTime = gameSession.getStartTime();
        LocalDateTime endTime = gameSession.getEndTime();
        return new GameOverEvent(gameSession.getUuid(), winner.getUuid(), loserId, winnerMoves, loserMoves, startTime, endTime);
    }
}
