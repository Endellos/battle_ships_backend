//package be.kdg.battleships.core;
//
//import be.kdg.battleships.domain.GameSession;
//import be.kdg.battleships.domain.Player;
//import be.kdg.battleships.ports.in.ResignCommand;
//import be.kdg.battleships.ports.out.GameOverPort;
//import be.kdg.battleships.ports.out.GameSessionRepository;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.util.List;
//import java.util.UUID;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//class DefaultResignUseCaseTest {
//
//    private DefaultResignUseCase resignUseCase;
//    private GameSessionRepository mockGameSessionRepository;
//    private List<GameOverPort> mockGameOverPorts;
//    private GameSession mockGameSession;
//    private Player mockPlayer1;
//    private Player mockPlayer2;
//
//    @BeforeEach
//    void setUp() {
//        // Mock dependencies
//        mockGameSessionRepository = mock(GameSessionRepository.class);
//        mockGameOverPorts = List.of(mock(GameOverPort.class));
//
//        // Initialize use case with mocks
//        resignUseCase = new DefaultResignUseCase(mockGameSessionRepository, mockGameOverPorts);
//
//        // Mock players
//        mockPlayer1 = new Player(UUID.randomUUID(), "Player 1");
//        mockPlayer2 = new Player(UUID.randomUUID(), "Player 2");
//
//        // Mock game session
//        mockGameSession = mock(GameSession.class);
//        when(mockGameSession.getPlayer1()).thenReturn(mockPlayer1);
//        when(mockGameSession.getPlayer2()).thenReturn(mockPlayer2);
//
//        // Mock winner behavior
//        Player mockWinner = mockPlayer1; // Set player 1 as the winner for the test
//        when(mockGameSession.getWinner()).thenReturn(mockWinner); // Ensure getWinner does not return null
//    }
//
//    @Test
//    void testResign_Success() {
//        UUID gameSessionId = UUID.randomUUID();
//        UUID resigningPlayerId = mockPlayer1.getUuid();
//
//        // Set up the command and repository behavior
//        ResignCommand resignCommand = new ResignCommand(gameSessionId, resigningPlayerId);
//        when(mockGameSessionRepository.getGameSessionByUUID(gameSessionId)).thenReturn(mockGameSession);
//
//        // Execute the use case
//        resignUseCase.resign(resignCommand);
//
//        // Verify interactions
//        verify(mockGameSessionRepository, times(1)).getGameSessionByUUID(gameSessionId);
//        verify(mockGameSession, times(1)).resignGame(resigningPlayerId);
//        for (GameOverPort gameOverPort : mockGameOverPorts) {
//            verify(gameOverPort, atLeastOnce()).handelGameOver(any());
//        }
//    }
//
//    @Test
//    void testResign_GameSessionNotFound() {
//        UUID gameSessionId = UUID.randomUUID();
//        UUID resigningPlayerId = UUID.randomUUID();
//
//        ResignCommand resignCommand = new ResignCommand(gameSessionId, resigningPlayerId);
//
//        // Simulate the game session not being found
//        when(mockGameSessionRepository.getGameSessionByUUID(gameSessionId))
//                .thenThrow(new IllegalStateException("Game session not found"));
//
//        IllegalStateException exception = assertThrows(
//                IllegalStateException.class,
//                () -> resignUseCase.resign(resignCommand)
//        );
//
//        assertEquals("Game session not found", exception.getMessage());
//
//        // Ensure no further interactions occur
//        verify(mockGameSession, never()).resignGame(any());
//        for (GameOverPort gameOverPort : mockGameOverPorts) {
//            verify(gameOverPort, never()).handelGameOver(any());
//        }
//
//    }
//
//    @Test
//    void testResign_InvalidPlayer() {
//        UUID gameSessionId = UUID.randomUUID();
//        UUID invalidPlayerId = UUID.randomUUID(); // Player not part of the game
//
//        ResignCommand resignCommand = new ResignCommand(gameSessionId, invalidPlayerId);
//
//        when(mockGameSessionRepository.getGameSessionByUUID(gameSessionId)).thenReturn(mockGameSession);
//        doThrow(new IllegalStateException("Player with ID " + invalidPlayerId + " does not belong to this game."))
//
//                .when(mockGameSession).resignGame(invalidPlayerId);
//
//        IllegalStateException exception = assertThrows(
//                IllegalStateException.class,
//                () -> resignUseCase.resign(resignCommand)
//        );
//
//        assertEquals("Player with ID " + invalidPlayerId + " does not belong to this game.", exception.getMessage());
//
//
//        // Ensure GameOverUseCase is not called
//        for (GameOverPort gameOverPort : mockGameOverPorts) {
//            verify(gameOverPort, never()).handelGameOver(any());
//        }
//
//    }
//}
