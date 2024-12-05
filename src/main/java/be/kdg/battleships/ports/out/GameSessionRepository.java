package be.kdg.battleships.ports.out;

import be.kdg.battleships.domain.GameSession;

import java.util.List;
import java.util.UUID;

public interface GameSessionRepository {

    List<GameSession> getActiveGameSessions();

    void addGameSession(GameSession session);

    void removeGameSession(GameSession session);

    void removeGameSessionByUUID(UUID uuid);

    GameSession getGameSessionByUUID(UUID uuid);

    void updateGameSession(GameSession gameSession);

    GameSession getGameSessionByPlayerId(UUID playerId);


}
