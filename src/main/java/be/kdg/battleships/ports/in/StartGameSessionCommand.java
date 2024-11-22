package be.kdg.battleships.ports.in;



public record StartGameSessionCommand(PlayerDTO player1, PlayerDTO player2) {
}
