package be.kdg.battleships.ports.in;


import be.kdg.battleships.dtos.PlayerDTO;

public record StartGameSessionCommand(PlayerDTO player1, PlayerDTO player2) {
}
