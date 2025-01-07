package be.kdg.battleships.events;

import java.util.UUID;


import java.util.UUID;

/**
 * Event representing the completion of a game session by a player.
 *
 * @param sessionId the unique identifier of the game session
 * @param gameName the name of the game
 * @param playerId the unique identifier of the player
    * @param userPerformance the performance of the player in the game
 */
public record PlayerFinishedGameSessionEvent(UUID sessionId, String gameName, UUID playerId, UserPerformance userPerformance) {
}


