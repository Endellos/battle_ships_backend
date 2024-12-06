package be.kdg.battleships.adapters.out.persistance;

import be.kdg.battleships.domain.GameSession;
import be.kdg.battleships.ports.out.GameSessionRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
public class ActiveGameSessionsList implements GameSessionRepository {

    // The single instance of the class
    private static ActiveGameSessionsList instance;

    // The list to store active game sessions
    private List<GameSession> activeGameSessions;

    // Private constructor to prevent instantiation
    private ActiveGameSessionsList() {
        activeGameSessions = new ArrayList<>();
    }

    // Public method to provide access to the single instance
    public static synchronized ActiveGameSessionsList getInstance() {
        if (instance == null) {
            instance = new ActiveGameSessionsList();
        }
        return instance;
    }

    // Methods to manipulate the game sessions
    @Override
    public List<GameSession> getActiveGameSessions() {
        return activeGameSessions;
    }

    @Override
    public void addGameSession(GameSession session) {
        activeGameSessions.add(session);
    }

    @Override
    public void removeGameSession(GameSession session) {
        activeGameSessions.remove(session);
    }

    @Override
    public void removeGameSessionByUUID(UUID uuid) {
        activeGameSessions.removeIf(session -> session.getUuid().equals(uuid));
    }
    @Override
    public GameSession getGameSessionByUUID(UUID uuid) {
        return activeGameSessions.stream().filter(session -> session.getUuid().equals(uuid)).findFirst().orElse(null);
    }

    @Override
    public void updateGameSession(GameSession gameSession) {
//        don't do anything
    }

    @Override
    public GameSession getGameSessionByPlayerId(UUID playerId) {
        return activeGameSessions.stream().filter(session -> session.getPlayer1().getUuid().equals(playerId) || session.getPlayer2().getUuid().equals(playerId)).findFirst().orElse(null);
    }


}
