package be.kdg.battleships.adapters.out.web;

import be.kdg.battleships.events.GameOverEvent;
import be.kdg.battleships.ports.out.GameOverPort;
import org.slf4j.Logger;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class GameOverWSAdapter implements GameOverPort {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(GameSessionCreatedWSAdapter.class);



    private final SimpMessagingTemplate messagingTemplate;

    public GameOverWSAdapter(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    public void handelGameOver(GameOverEvent gameOverEvent) {
        // Send game over event to web socket
        messagingTemplate.convertAndSend("/gameSession/"+gameOverEvent.gameSessionId()+"/gameOver", gameOverEvent);
        logger.info("Game over event sent to websocket");
    }
}
