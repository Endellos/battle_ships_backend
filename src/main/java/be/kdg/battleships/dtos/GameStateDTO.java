package be.kdg.battleships.dtos;

import be.kdg.battleships.domain.Move;

import java.util.List;
import java.util.UUID;

public record GameStateDTO(UUID gameSessionId, BoardDTO boardDTO, String opponentUsername, String playerUsername, boolean IsThePlayerTurn,
                           List<Move> listOfMoves){
}
