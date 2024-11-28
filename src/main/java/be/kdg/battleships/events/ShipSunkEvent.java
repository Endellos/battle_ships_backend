package be.kdg.battleships.events;

import be.kdg.battleships.dtos.ShipDTO;

import java.util.UUID;

/**
 * @param shipDTO The sunk ship
 * @param playerID The id of the player who owns the sunk ship
 */
public record ShipSunkEvent(ShipDTO shipDTO, UUID playerID) {
}
