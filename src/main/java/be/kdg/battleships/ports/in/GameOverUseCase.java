package be.kdg.battleships.ports.in;

import be.kdg.battleships.domain.GameSession;
import be.kdg.battleships.events.GameOverEvent;

public interface GameOverUseCase {



    void handelGameOver(GameSession gameSession);
}
