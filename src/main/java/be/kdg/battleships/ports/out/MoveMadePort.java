package be.kdg.battleships.ports.out;

import be.kdg.battleships.events.MoveMadeEvent;

import java.util.UUID;

public interface MoveMadePort {
    void moveMade(MoveMadeEvent event, UUID gameSessionId);
}
