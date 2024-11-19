package be.kdg.battleships.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Player {

    private UUID uuid;
    private String username;
    private List<Move> moves;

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

    public List<Move> getMoves() {
        return moves;
    }



    public void addMove(Move move) {
        if (this.moves == null) {
            this.moves = new ArrayList<>();
        }
        this.moves.add(move);
    }
}
