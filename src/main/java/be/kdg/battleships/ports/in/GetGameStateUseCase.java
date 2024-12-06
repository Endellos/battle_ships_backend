package be.kdg.battleships.ports.in;

import java.util.UUID;

public interface GetGameStateUseCase {
    void getGameState(GetGameStateCommand command);

    void getGameSessionForPlayer(UUID playerId);
}
