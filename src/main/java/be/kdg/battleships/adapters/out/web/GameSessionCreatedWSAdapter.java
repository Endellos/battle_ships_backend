package be.kdg.battleships.adapters.out.web;

import be.kdg.battleships.domain.GameSession;
import be.kdg.battleships.ports.out.GameSessionCreatedPort;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class GameSessionCreatedWSAdapter implements GameSessionCreatedPort {


    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(GameSessionCreatedWSAdapter.class);

    private final SimpMessagingTemplate messagingTemplate;

    @Autowired
    public GameSessionCreatedWSAdapter(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @Override

    public void gameSessionCreated(GameSession gameSession) {

        messagingTemplate.convertAndSend("/topic/gameSession", true);
        logger.info("Sending game session to websocket"+gameSession.toString());
    }
}
