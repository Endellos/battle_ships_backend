package be.kdg.battleships.core;

import be.kdg.battleships.adapters.dtos.ShipDTO;
import be.kdg.battleships.adapters.out.persistance.ActiveGameSessionsList;
import be.kdg.battleships.domain.GameSession;
import be.kdg.battleships.domain.Move;
import be.kdg.battleships.events.MoveMadeEvent;
import be.kdg.battleships.events.ShipSunkEvent;
import be.kdg.battleships.exceptions.UseCaseException;
import be.kdg.battleships.ports.in.MakeMoveCommand;
import be.kdg.battleships.ports.in.MakeMoveUseCase;
import be.kdg.battleships.ports.out.MoveMadePort;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

@Service
public class DefaultMakeMoveUseCase implements MakeMoveUseCase {

    private final ActiveGameSessionsList activeGameSessionsList;

    private final Logger logger = org.slf4j.LoggerFactory.getLogger(DefaultMakeMoveUseCase.class);
    private MoveMadePort moveMadePort;

    public DefaultMakeMoveUseCase(ActiveGameSessionsList activeGameSessionsList, MoveMadePort moveMadePort) {
        this.activeGameSessionsList = activeGameSessionsList;
        this.moveMadePort = moveMadePort;
    }

    @Override
    public void makeMove(MakeMoveCommand command) {
//
//        GameSession gameSession = activeGameSessionsList.getGameSessionByUUID(command.gameSessionId());
//
//       Move move =  gameSession.processMove(gameSession.getPlayerById(command.playerId()), command.coordinate());
////        check if ship sunk
////        check if game over
//        moveMadePort.moveMade(new MoveMadeEvent(move, command.playerId()), gameSession.getUuid());

        try {
            GameSession gameSession = activeGameSessionsList.getGameSessionByUUID(command.gameSessionId());
            Move move = gameSession.processMove(
                    gameSession.getPlayerById(command.playerId()),
                    command.coordinate()
            );
            moveMadePort.moveMade(new MoveMadeEvent(move, command.playerId()), gameSession.getUuid());

            var ship = gameSession.getShipByCoordinate(command.coordinate(), command.playerId());
            if (ship.isSunk()) {
                ShipDTO shipDTO = new ShipDTO(ship.getLength(), ship.getPositions());
                ShipSunkEvent shipSunkEvent = new ShipSunkEvent(shipDTO, gameSession.getOpponentId(command.playerId()));
                moveMadePort.shipSunk(shipSunkEvent, gameSession.getUuid());
            }

        } catch (
                IllegalStateException e) {
            logger.warn("Move could not be processed: {}", e.getMessage());
            throw new UseCaseException("Move not allowed: " + e.getMessage(), e); // Custom exception for higher layers
        }
    }
}
