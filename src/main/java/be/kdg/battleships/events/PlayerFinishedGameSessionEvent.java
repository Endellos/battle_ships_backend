package be.kdg.battleships.events;

import java.util.UUID;


import java.util.UUID;

/**
 * Event representing the completion of a game session by a player.
 *
 * @param sessionId the unique identifier of the game session
 * @param gameName the name of the game
 * @param playerId the unique identifier of the player
 * @param win indicates if the player won the game
 * @param misses the number of misses by the player
 * @param hits the number of hits by the player
 * @param duration the duration of the game session in seconds
 */
public record PlayerFinishedGameSessionEvent(UUID sessionId, String gameName, UUID playerId, boolean win, int misses, int hits, int duration) {
}


