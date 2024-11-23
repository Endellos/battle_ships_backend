package be.kdg.battleships.adapters.out.web.persistance;

import be.kdg.battleships.domain.GameSession;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ActiveGameSessionsList {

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
    public List<GameSession> getActiveGameSessions() {
        return activeGameSessions;
    }

    public void addGameSession(GameSession session) {
        activeGameSessions.add(session);
    }

    public void removeGameSession(GameSession session) {
        activeGameSessions.remove(session);
    }
}
