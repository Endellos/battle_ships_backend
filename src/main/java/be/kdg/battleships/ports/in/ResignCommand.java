package be.kdg.battleships.ports.in;

import java.util.UUID;

public record ResignCommand(UUID gameSessionId, UUID playerId) {
}
