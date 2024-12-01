package be.kdg.battleships.core;

import be.kdg.battleships.domain.GameSession;
import be.kdg.battleships.ports.in.GameOverUseCase;
import be.kdg.battleships.ports.in.ResignCommand;
import be.kdg.battleships.ports.in.ResignUseCase;
import be.kdg.battleships.ports.out.GameSessionRepository;
import org.springframework.stereotype.Service;

@Service
public class DefaultResignUseCase implements ResignUseCase {

    private final GameSessionRepository gameSessionRepository;

    private  final GameOverUseCase gameOverUseCase;

    public DefaultResignUseCase(GameSessionRepository gameSessionRepository, GameOverUseCase gameOverUseCase) {
        this.gameSessionRepository = gameSessionRepository;
        this.gameOverUseCase = gameOverUseCase;
    }

    @Override
    public void resign(ResignCommand resignCommand) {

        GameSession gameSession = gameSessionRepository.getGameSessionByUUID(resignCommand.gameSessionId());
        gameSession.resignGame(resignCommand.playerId());
        gameOverUseCase.handelGameOver(gameSession);


    }
}
