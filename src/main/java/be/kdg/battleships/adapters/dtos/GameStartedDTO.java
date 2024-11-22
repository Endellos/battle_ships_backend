package be.kdg.battleships.adapters.dtos;

import be.kdg.battleships.ports.in.PlayerDTO;

import java.util.UUID;

public record GameStartedDTO(UUID gameSessionId, BoardDTO boardDTO, String opponentUsername, String playerUsername, boolean IsThePlayerTurn){
}
