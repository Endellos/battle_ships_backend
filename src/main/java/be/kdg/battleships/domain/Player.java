package be.kdg.battleships.domain;

import java.util.UUID;

public class Player {
    private UUID uuid;

    private String username;

// list<moves>
    public UUID getUuid() {
        return uuid;
    }

    public Player(UUID uuid, String username) {
        this.uuid = uuid;
        this.username = username;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
