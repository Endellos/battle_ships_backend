package be.kdg.battleships.core;

import be.kdg.battleships.domain.*;
import be.kdg.battleships.events.GameOverEvent;
import be.kdg.battleships.ports.out.GameOverPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DefaultGameOverUseCaseTest {

    private DefaultGameOverUseCase gameOverUseCase;
    private GameOverPort mockGameOverPort;
    private GameSession gameSession;
    private Player player1;
    private Player player2;

    @BeforeEach
    void setUp() {
        mockGameOverPort = mock(GameOverPort.class);
        gameOverUseCase = new DefaultGameOverUseCase(List.of(mockGameOverPort));

        player1 = new Player(UUID.randomUUID(), "Player 1");
        player2 = new Player(UUID.randomUUID(), "Player 2");

        gameSession = new GameSession(player1, player2);
        gameSession.setStartTime(LocalDateTime.now());
        gameSession.setEndTime(LocalDateTime.now().plusMinutes(30));
        gameSession.setGameStatus(GameStatus.ENDED);
    }

    @Test
    void testHandelGameOver_CreatesAndSendsGameOverEvent() {
        // Mock player moves
        Move player1Move = new Move(new Coordinate(0, 0), CellState.MISS);
        Move player2Move = new Move(new Coordinate(1, 1), CellState.HIT);

        player1.addMove(player1Move);
        player2.addMove(player2Move);

        // Set player2 as the winner (player1's board sunk)
        gameSession.getBoard1().getShips().forEach(ship -> ship.setIsSunk(true));

        // Execute the method under test
        gameOverUseCase.handelGameOver(gameSession);

        // Capture the event sent to the port
        ArgumentCaptor<GameOverEvent> eventCaptor = ArgumentCaptor.forClass(GameOverEvent.class);
        verify(mockGameOverPort, times(1)).handelGameOver(eventCaptor.capture());

        GameOverEvent capturedEvent = eventCaptor.getValue();

        // Assertions on the captured event
        assertNotNull(capturedEvent);
        assertEquals(gameSession.getUuid(), capturedEvent.gameSessionId());
        assertEquals(player2.getUuid(), capturedEvent.winnerId());
        assertEquals(player1.getUuid(), capturedEvent.loserId());
        assertEquals(List.of(CellState.HIT), capturedEvent.winnerMoves());
        assertEquals(List.of(CellState.MISS), capturedEvent.loserMoves());
        assertEquals(gameSession.getStartTime(), capturedEvent.startTime());
        assertEquals(gameSession.getEndTime(), capturedEvent.endTime());
    }

    @Test
    void testHandelGameOver_ThrowsExceptionIfGameNotOver() {
        // Set the game status to something other than ENDED
        gameSession.setGameStatus(GameStatus.IN_PROGRESS);

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> gameOverUseCase.handelGameOver(gameSession)
        );

        assertEquals("Game is not over yet", exception.getMessage());
        verifyNoInteractions(mockGameOverPort);
    }
}
