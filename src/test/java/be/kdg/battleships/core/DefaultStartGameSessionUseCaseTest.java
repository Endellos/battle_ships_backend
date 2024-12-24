//package be.kdg.battleships.core;
//
//import be.kdg.battleships.dtos.PlayerDTO;
//import be.kdg.battleships.adapters.out.persistance.ActiveGameSessionsList;
//import be.kdg.battleships.adapters.out.persistance.GameSessionCreatedPersistAdapter;
//import be.kdg.battleships.domain.GameSession;
//import be.kdg.battleships.ports.in.StartGameSessionCommand;
//import be.kdg.battleships.ports.in.StartGameSessionUseCase;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.util.UUID;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//public class DefaultStartGameSessionUseCaseTest {
//
//    private ActiveGameSessionsList activeGameSessionsList;
//    private StartGameSessionUseCase startGameSessionUseCase;
//
//    @BeforeEach
//    public void setUp() {
//        // Initialize the ActiveGameSessionsList singleton
//        activeGameSessionsList = ActiveGameSessionsList.getInstance();
//
//        // Clear the list to ensure a clean state for each test
//        activeGameSessionsList.getActiveGameSessions().clear();
//
//        // Create the PersistAdapter and inject it into the UseCase
//        GameSessionCreatedPersistAdapter persistAdapter = new GameSessionCreatedPersistAdapter(activeGameSessionsList);
//        startGameSessionUseCase = new DefaultStartGameSessionUseCase(
//                new ObjectMapper(),
//        persistAdapter
//        );
//    }
//
//    @Test
//    public void testGameSessionAddedToActiveGameSessionsList() {
//        // Arrange
//        UUID player1Id = UUID.randomUUID();
//        UUID player2Id = UUID.randomUUID();
//        StartGameSessionCommand command = new StartGameSessionCommand(
//                new PlayerDTO(player1Id, "Player1"),
//                new PlayerDTO(player2Id, "Player2")
//        );
//
//        // Act
//        startGameSessionUseCase.startGameSession(command);
//
//        // Assert
//        assertEquals(1, activeGameSessionsList.getActiveGameSessions().size(),
//                "Active game sessions list should contain exactly one game session.");
//        GameSession session = activeGameSessionsList.getActiveGameSessions().get(0);
//
//        // Verify session details
//        assertEquals(player1Id, session.getPlayer1().getUuid());
//        assertEquals("Player1", session.getPlayer1().getUsername());
//        assertEquals(player2Id, session.getPlayer2().getUuid());
//        assertEquals("Player2", session.getPlayer2().getUsername());
//    }
//}
