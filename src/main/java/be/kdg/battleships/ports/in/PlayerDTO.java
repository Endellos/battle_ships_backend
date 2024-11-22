package be.kdg.battleships.ports.in;

import java.util.UUID;

public record PlayerDTO(UUID uuid, String username) {
}
