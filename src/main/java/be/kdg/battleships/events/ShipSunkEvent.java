package be.kdg.battleships.events;

import be.kdg.battleships.adapters.dtos.ShipDTO;

import java.util.UUID;

public record ShipSunkEvent(ShipDTO shipDTO, UUID playerID) {
}
