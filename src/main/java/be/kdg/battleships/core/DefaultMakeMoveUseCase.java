package be.kdg.battleships.core;

import be.kdg.battleships.adapters.out.persistance.ActiveGameSessionsList;
import be.kdg.battleships.domain.GameSession;
import be.kdg.battleships.domain.Move;
import be.kdg.battleships.events.MoveMadeEvent;
import be.kdg.battleships.ports.in.MakeMoveCommand;
import be.kdg.battleships.ports.in.MakeMoveUseCase;
import be.kdg.battleships.ports.out.MoveMadePort;
import org.springframework.stereotype.Service;

@Service
public class DefaultMakeMoveUseCase implements MakeMoveUseCase {

    private final ActiveGameSessionsList activeGameSessionsList;
    private MoveMadePort moveMadePort;

    public DefaultMakeMoveUseCase(ActiveGameSessionsList activeGameSessionsList, MoveMadePort moveMadePort) {
        this.activeGameSessionsList = activeGameSessionsList;
        this.moveMadePort = moveMadePort;
    }

    @Override
    public void makeMove(MakeMoveCommand command) {

        GameSession gameSession = activeGameSessionsList.getGameSessionByUUID(command.gameSessionId());
       Move move =  gameSession.processMove(gameSession.getPlayerById(command.playerId()), command.coordinate());
        System.out.println(move.cellState());
        System.out.println(gameSession.getUuid());
//        check if ship sunk
//        check if game over
        moveMadePort.moveMade(new MoveMadeEvent(move, command.playerId()), gameSession.getUuid());
    }
}
