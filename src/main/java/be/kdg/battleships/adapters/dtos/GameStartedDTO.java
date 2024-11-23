package be.kdg.battleships.adapters.dtos;

import java.util.UUID;

public record GameStartedDTO(UUID gameSessionId, BoardDTO boardDTO, String opponentUsername, String playerUsername, boolean IsThePlayerTurn){
}
