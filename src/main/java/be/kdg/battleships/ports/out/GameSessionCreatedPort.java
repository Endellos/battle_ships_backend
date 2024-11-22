package be.kdg.battleships.ports.out;

import be.kdg.battleships.domain.GameSession;

public interface GameSessionCreatedPort {
    void gameSessionCreated(GameSession gameSession);
}
