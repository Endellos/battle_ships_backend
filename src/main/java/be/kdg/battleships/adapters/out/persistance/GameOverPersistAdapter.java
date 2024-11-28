package be.kdg.battleships.adapters.out.persistance;

import be.kdg.battleships.events.GameOverEvent;
import be.kdg.battleships.ports.out.GameOverPort;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;

@Component
public class GameOverPersistAdapter implements GameOverPort {
    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(GameSessionCreatedPersistAdapter.class);
    private final ActiveGameSessionsList activeGameSessionsList;

    public GameOverPersistAdapter(ActiveGameSessionsList activeGameSessionsList) {
        this.activeGameSessionsList = activeGameSessionsList;
    }

    @Override
    public void handelGameOver(GameOverEvent gameOverEvent) {

        activeGameSessionsList.removeGameSessionByUUID(gameOverEvent.gameSessionId());
        logger.info("Game session removed from active sessions list: " + gameOverEvent.gameSessionId().toString());
//        logger.info(activeGameSessionsList.getActiveGameSessions().stream().count() + " active game sessions remaining");
    }
}
