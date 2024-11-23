package be.kdg.battleships.events;

import be.kdg.battleships.domain.Move;

import java.util.UUID;

/**
 * @param move The move that was made
 * @param playerId The id of the player who made the move
 */
public record MoveMadeEvent(Move move,  UUID playerId) {
}
