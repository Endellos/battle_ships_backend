package be.kdg.battleships.events;

import java.time.LocalDateTime;
import java.util.UUID;

public record AnalysisGameOverEvent(UUID matchId, String game, UUID player1Id, UUID player2Id, LocalDateTime startTime,
                                    LocalDateTime endTime, int player1MoveCounts, int player2MoveCounts,
                                    UUID winnerId) {
}
//[match_id, game_id, player1_id, player2_id, start_time, end_time, player1_move_counts, player2_move_counts, winner_id]
