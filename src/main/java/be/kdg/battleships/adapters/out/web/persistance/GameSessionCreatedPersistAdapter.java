package be.kdg.battleships.adapters.out.web.persistance;

import be.kdg.battleships.domain.GameSession;
import be.kdg.battleships.ports.out.GameSessionCreatedPort;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;;

@Component
public class GameSessionCreatedPersistAdapter implements GameSessionCreatedPort {
    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(GameSessionCreatedPersistAdapter.class);
    private final ActiveGameSessionsList activeGameSessionsList;

    public GameSessionCreatedPersistAdapter(ActiveGameSessionsList activeGameSessionsList) {
        this.activeGameSessionsList = activeGameSessionsList;
    }

    @Override
    public void gameSessionCreated(GameSession gameSession) {
        activeGameSessionsList.addGameSession(gameSession);
        logger.info("Game session added to active sessions list: " + gameSession.toString());
    }
}
