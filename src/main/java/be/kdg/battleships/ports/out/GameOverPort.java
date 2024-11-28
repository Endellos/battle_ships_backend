package be.kdg.battleships.ports.out;

import be.kdg.battleships.events.GameOverEvent;

public interface GameOverPort {
    void handelGameOver(GameOverEvent gameOverEvent);
}
