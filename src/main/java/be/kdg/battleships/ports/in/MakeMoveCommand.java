package be.kdg.battleships.ports.in;

import be.kdg.battleships.domain.Coordinate;

import java.util.UUID;

public record MakeMoveCommand(UUID gameSessionId, UUID playerId, Coordinate coordinate) {
}
