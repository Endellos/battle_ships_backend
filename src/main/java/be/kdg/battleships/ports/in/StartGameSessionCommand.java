package be.kdg.battleships.ports.in;


import be.kdg.battleships.adapters.dtos.PlayerDTO;

public record StartGameSessionCommand(PlayerDTO player1, PlayerDTO player2) {
}
