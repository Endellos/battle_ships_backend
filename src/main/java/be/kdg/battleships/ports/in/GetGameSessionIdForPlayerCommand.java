package be.kdg.battleships.ports.in;

import java.util.UUID;

public record GetGameSessionIdForPlayerCommand(UUID playerId) {

}
