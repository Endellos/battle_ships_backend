package be.kdg.battleships.adapters.in.web;


import be.kdg.battleships.exceptions.UseCaseException;
import be.kdg.battleships.ports.in.MakeMoveCommand;
import be.kdg.battleships.ports.in.MakeMoveUseCase;
import be.kdg.battleships.ports.in.ResignCommand;
import be.kdg.battleships.ports.in.ResignUseCase;
import org.slf4j.Logger;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class WSController {

    private final MakeMoveUseCase makeMoveUseCase;

    private final ResignUseCase resignUseCase;

    private SimpMessagingTemplate messagingTemplate;
    private final Logger logger = org.slf4j.LoggerFactory.getLogger(WSController.class);

    public WSController(MakeMoveUseCase makeMoveUseCase, ResignUseCase resignUseCase, SimpMessagingTemplate messagingTemplate) {
        this.makeMoveUseCase = makeMoveUseCase;
        this.resignUseCase = resignUseCase;
        this.messagingTemplate = messagingTemplate;
    }

    //    @MessageMapping("/ws/gameMove")
//    public void handleGameMove(MakeMoveCommand command) {
//        // Log or process the incoming message
//      logger.info("Received move from player: " + command.playerId() + " in game session: " + command.gameSessionId());
//
//        // Delegate to your use case or service to process the move
//        makeMoveUseCase.makeMove(command);
//
//
//    }
    @MessageMapping("/gameMove")
    public void handleGameMove(@Payload MakeMoveCommand command) {
        // Log or process the incoming message
//    logger.info("IM COMING FROM THE FRONTEND" + command.toString());

        try {
            makeMoveUseCase.makeMove(command);
        } catch (UseCaseException e) {
            logger.error("Error during move processing: {}", e.getMessage());
            messagingTemplate.convertAndSend("/gameSession/" + command.gameSessionId() + "/errors",
                    e);
        }

    }

    @MessageMapping({"/gameResign", "/gameDisconnected"})

    public void handleGameResign(@Payload ResignCommand command) {
        // Log or process the incoming message
        logger.info("Received resign from player: " + command.playerId() + " in game session: " + command.gameSessionId());

        // Delegate to your use case or service to process the move
        resignUseCase.resign(command);
    }


}
