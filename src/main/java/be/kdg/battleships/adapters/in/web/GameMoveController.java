package be.kdg.battleships.adapters.in.web;


import be.kdg.battleships.ports.in.MakeMoveCommand;
import be.kdg.battleships.ports.in.MakeMoveUseCase;
import org.slf4j.Logger;
import org.springframework.messaging.Message;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

@Controller
public class GameMoveController {

    private final MakeMoveUseCase makeMoveUseCase;

    private final Logger logger = org.slf4j.LoggerFactory.getLogger(GameMoveController.class);

    public GameMoveController(MakeMoveUseCase makeMoveUseCase) {
        this.makeMoveUseCase = makeMoveUseCase;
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
    logger.info("IM COMING FROM THE FRONTEND" + command.toString());

    // Delegate to your use case or service to process the move
    makeMoveUseCase.makeMove(command);


}
}
