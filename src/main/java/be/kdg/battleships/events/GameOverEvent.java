package be.kdg.battleships.events;

import be.kdg.battleships.domain.CellState;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record GameOverEvent(UUID gameSessionId, UUID winnerId, UUID loserId, List<CellState> winnerMoves, List<CellState> loserMoves,
                            LocalDateTime startTime, LocalDateTime endTime) {
}
