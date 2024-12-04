package be.kdg.battleships.ports.in;

import java.util.UUID;

public record GetGameStateCommand(UUID gameSessionId, UUID playerId ) {
}
