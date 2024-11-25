package be.kdg.battleships.adapters.out.web;

import be.kdg.battleships.events.MoveMadeEvent;
import be.kdg.battleships.events.ShipSunkEvent;
import be.kdg.battleships.ports.out.MoveMadePort;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class MoveMadeWSAdapter implements MoveMadePort {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(GameSessionCreatedWSAdapter.class);
    private final ObjectMapper objectMapper;


    private final SimpMessagingTemplate messagingTemplate;

    public MoveMadeWSAdapter(ObjectMapper objectMapper, SimpMessagingTemplate messagingTemplate) {
        this.objectMapper = objectMapper;
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    public void moveMade(MoveMadeEvent event, UUID gameSessionId) {

        messagingTemplate.convertAndSend("/gameSession/"+gameSessionId+"/moveMade", event);
        logger.info("Move made event sent to websocket");
    }

    @Override
    public void shipSunk(ShipSunkEvent event, UUID gameSessionId) {
        messagingTemplate.convertAndSend("/gameSession/"+gameSessionId+"/shipSunk", event);
        logger.info("Ship sunk event sent to websocket");
    }

}
