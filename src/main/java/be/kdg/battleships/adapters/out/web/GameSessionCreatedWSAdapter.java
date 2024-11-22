package be.kdg.battleships.adapters.out.web;

import be.kdg.battleships.adapters.dtos.BoardDTO;
import be.kdg.battleships.adapters.dtos.GameStartedDTO;
import be.kdg.battleships.domain.GameSession;
import be.kdg.battleships.ports.out.GameSessionCreatedPort;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class GameSessionCreatedWSAdapter implements GameSessionCreatedPort {


    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(GameSessionCreatedWSAdapter.class);
    private final ObjectMapper objectMapper;


    private final SimpMessagingTemplate messagingTemplate;

    @Autowired
    public GameSessionCreatedWSAdapter(ObjectMapper objectMapper, SimpMessagingTemplate messagingTemplate) {
        this.objectMapper = objectMapper;
        this.messagingTemplate = messagingTemplate;
    }

    @Override

    public void gameSessionCreated(GameSession gameSession) {

        var boardDtoPlayer1 = objectMapper.convertValue(gameSession.getBoardForPlayer(gameSession.getPlayer1().getUuid()), BoardDTO.class);
        var boardDtoPlayer2 = objectMapper.convertValue(gameSession.getBoardForPlayer(gameSession.getPlayer2().getUuid()), BoardDTO.class);
        boolean player1first;
        if (gameSession.getCurrentPlayer().equals(gameSession.getPlayer1())){
            player1first = true;
        } else {
            player1first = false;
        }


        var gameSessionDtoForUser1 = new GameStartedDTO(gameSession.getUuid(), boardDtoPlayer1, gameSession.getPlayer2().getUsername(), gameSession.getPlayer1().getUsername(), player1first);
        var gameSessionDtoForUser2 = new GameStartedDTO(gameSession.getUuid(), boardDtoPlayer2, gameSession.getPlayer1().getUsername(), gameSession.getPlayer2().getUsername(), !player1first);



        messagingTemplate.convertAndSend("/player/"+gameSession.getPlayer1().getUuid()+"/gameStarts", gameSessionDtoForUser1);
        messagingTemplate.convertAndSend("/player/"+gameSession.getPlayer2().getUuid()+"/gameStarts", gameSessionDtoForUser2);


        logger.info("Sending game session to websocket"+gameSession.toString());
    }
}
