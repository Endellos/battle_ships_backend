package be.kdg.battleships.dtos;

import java.util.UUID;

public record GameStartedDTO(UUID gameSessionId, BoardDTO boardDTO, String opponentUsername, String playerUsername, boolean IsThePlayerTurn){
}
