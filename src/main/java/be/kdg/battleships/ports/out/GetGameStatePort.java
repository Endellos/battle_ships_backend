package be.kdg.battleships.ports.out;

import be.kdg.battleships.dtos.GameStateDTO;

import java.util.UUID;

public interface GetGameStatePort {

    void communicateGameState(GameStateDTO gameState, UUID playerId);

    void communicateGameSessionForPlayer(UUID gameSessionId, UUID playerId);
}
