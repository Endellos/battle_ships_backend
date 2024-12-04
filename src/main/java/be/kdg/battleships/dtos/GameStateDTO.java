package be.kdg.battleships.dtos;

import java.util.UUID;

public record GameStateDTO(UUID gameSessionId, BoardDTO boardDTO, String opponentUsername, String playerUsername, boolean IsThePlayerTurn){
}
