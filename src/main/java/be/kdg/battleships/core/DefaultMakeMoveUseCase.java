package be.kdg.battleships.core;

import be.kdg.battleships.domain.Player;
import be.kdg.battleships.dtos.ShipDTO;
import be.kdg.battleships.adapters.out.persistance.ActiveGameSessionsList;
import be.kdg.battleships.domain.CellState;
import be.kdg.battleships.domain.GameSession;
import be.kdg.battleships.domain.Move;
import be.kdg.battleships.events.GameOverEvent;
import be.kdg.battleships.events.MoveMadeEvent;
import be.kdg.battleships.events.ShipSunkEvent;
import be.kdg.battleships.exceptions.UseCaseException;
import be.kdg.battleships.ports.in.GameOverUseCase;
import be.kdg.battleships.ports.in.MakeMoveCommand;
import be.kdg.battleships.ports.in.MakeMoveUseCase;
import be.kdg.battleships.ports.out.GameSessionRepository;
import be.kdg.battleships.ports.out.MoveMadePort;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class DefaultMakeMoveUseCase implements MakeMoveUseCase {

    private final GameSessionRepository gameSessionRepository;

    private final Logger logger = org.slf4j.LoggerFactory.getLogger(DefaultMakeMoveUseCase.class);
    private MoveMadePort moveMadePort;

    private GameOverUseCase gameOverUseCase;

    public DefaultMakeMoveUseCase(GameSessionRepository gameSessionRepository, MoveMadePort moveMadePort, GameOverUseCase gameOverUseCase) {
        this.gameSessionRepository = gameSessionRepository;
        this.moveMadePort = moveMadePort;
        this.gameOverUseCase = gameOverUseCase;
    }

    @Override
    public void makeMove(MakeMoveCommand command) {


        try {
            GameSession gameSession = gameSessionRepository.getGameSessionByUUID(command.gameSessionId());
            Move move = gameSession.processMove(
                    gameSession.getPlayerById(command.playerId()),
                    command.coordinate()
            );
//            make move
            moveMadePort.moveMade(new MoveMadeEvent(move, command.playerId()), gameSession.getUuid());

//            ship sunk
            if (move.cellState().equals(CellState.HIT)){
            var ship = gameSession.getShipByCoordinate(command.coordinate(),gameSession.getOpponentId(command.playerId()));
            if (ship.isSunk()) {
                ShipDTO shipDTO = new ShipDTO(ship.getLength(), ship.getPositions());
                ShipSunkEvent shipSunkEvent = new ShipSunkEvent(shipDTO, gameSession.getOpponentId(command.playerId()));
                moveMadePort.shipSunk(shipSunkEvent, gameSession.getUuid());

                gameSessionRepository.updateGameSession(gameSession);

//                check if game is over
                if (gameSession.isGameOver()) {

                    logger.info("Game over");
                    gameOverUseCase.handelGameOver(gameSession);

                }
            }}

        } catch (
                IllegalStateException | IllegalArgumentException e ){
            logger.warn("Move could not be processed: {}", e.getMessage());
            throw new UseCaseException("Move not allowed: " + e.getMessage(), e); // Custom exception for higher layers
        }
    }


}
