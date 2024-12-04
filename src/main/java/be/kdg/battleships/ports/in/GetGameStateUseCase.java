package be.kdg.battleships.ports.in;

public interface GetGameStateUseCase {
    void getGameState(GetGameStateCommand command);
}
