package be.kdg.battleships.adapters.out.web;

import be.kdg.battleships.dtos.GameStateDTO;
import be.kdg.battleships.ports.out.GetGameStatePort;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Component
public class GetGameStateWSAdapter implements GetGameStatePort {

    private final SimpMessagingTemplate messagingTemplate;

    public GetGameStateWSAdapter(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    public void communicateGameState(GameStateDTO gameState, UUID playerId) {
        messagingTemplate.convertAndSend("/player/"+playerId+"/gameState", gameState);
    }

    @Override
    public void communicateGameSessionForPlayer(UUID gameSessionId, UUID playerId) {

        messagingTemplate.convertAndSend("/player/"+playerId+"/battleShipSession", gameSessionId);
    }
}
