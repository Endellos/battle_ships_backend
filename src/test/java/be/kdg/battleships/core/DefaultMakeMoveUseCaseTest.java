//package be.kdg.battleships.core;
//
//import be.kdg.battleships.adapters.out.persistance.ActiveGameSessionsList;
//import be.kdg.battleships.domain.*;
//import be.kdg.battleships.events.MoveMadeEvent;
//import be.kdg.battleships.events.ShipSunkEvent;
//import be.kdg.battleships.exceptions.UseCaseException;
//import be.kdg.battleships.ports.in.MakeMoveCommand;
//import be.kdg.battleships.ports.out.MoveMadePort;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.slf4j.Logger;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.UUID;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import static org.mockito.Mockito.*;
//
//public class DefaultMakeMoveUseCaseTest {
//
//    private ActiveGameSessionsList activeGameSessionsList;
//    private MoveMadePort moveMadePort;
//    private DefaultMakeMoveUseCase makeMoveUseCase;
//
//
//    private GameSession gameSession;
//    private UUID gameSessionId;
//    private UUID player1Id;
//    private UUID player2Id;
//
//    private final Logger logger = org.slf4j.LoggerFactory.getLogger(DefaultMakeMoveUseCase.class);
//
//    @BeforeEach
//    public void setUp() {
//        // Initialize the ActiveGameSessionsList singleton
//        activeGameSessionsList = ActiveGameSessionsList.getInstance();
//        activeGameSessionsList.getActiveGameSessions().clear();
//
//        // Mock MoveMadePort (external dependency)
//        moveMadePort = mock(MoveMadePort.class);
//
//
//        // Initialize DefaultMakeMoveUseCase
//        makeMoveUseCase = new DefaultMakeMoveUseCase(activeGameSessionsList, moveMadePort, new ArrayList<>());
//
//        ;
//
//        // Set up players and game session
//        player1Id = UUID.randomUUID();
//        player2Id = UUID.randomUUID();
//
//
//        Player player1 = new Player(player1Id, "Player1");
//        Player player2 = new Player(player2Id, "Player2");
//
//        gameSession = new GameSession( player1, player2);
//        gameSessionId = gameSession.getUuid();
//        gameSession.setCurrentPlayer(player1);
//        activeGameSessionsList.addGameSession(gameSession);
//
//        // Add a ship to Player 2's board for testing
//        Ship ship1 = new Ship(3, List.of(
//                new Coordinate(1, 1),
//                new Coordinate(1, 2),
//                new Coordinate(1, 3)
//        ));
////        add another ship so sinking ship one doesn't end the game
//
//        Ship ship2 = new Ship(3, List.of(
//                new Coordinate(2, 1),
//                new Coordinate(2, 2),
//                new Coordinate(2, 3)
//        ));
////        make board grid empty
//        gameSession.getBoardForPlayer(gameSession.getOpponentId(player1Id)).initializeBoard();
////        remove all ships that are initialised by default
//        gameSession.getBoardForPlayer(gameSession.getOpponentId(player1Id)).setShips(new ArrayList<>());
//
//        gameSession.getBoardForPlayer(gameSession.getOpponentId(player1Id)).placeShip(ship1);
//        gameSession.getBoardForPlayer(gameSession.getOpponentId(player1Id)).placeShip(ship2);
//    }
//
//    @Test
//    public void testMakeMove_HitAndSinkShip() {
//        // Arrange
//        Coordinate coordinate = new Coordinate(1, 1); // Hit coordinate
//        MakeMoveCommand command = new MakeMoveCommand(gameSessionId, player1Id, coordinate);
////        make other cells hit
//      gameSession.getBoardForPlayer(gameSession.getOpponentId(player1Id)).getBoardGrid()[1][2]= CellState.HIT;
//        gameSession.getBoardForPlayer(gameSession.getOpponentId(player1Id)).getBoardGrid()[1][3]= CellState.HIT;
//        logger.info("2: "+gameSession.getBoardForPlayer(gameSession.getOpponentId(player1Id)).getBoardGrid()[1][2]+" 3: "+gameSession.getBoardForPlayer(gameSession.getOpponentId(player1Id)).getBoardGrid()[1][3]);
//
//
//        // Act
//        makeMoveUseCase.makeMove(command);
//
//        // Assert
//        verify(moveMadePort).moveMade(any(MoveMadeEvent.class), eq(gameSessionId));
//        verify(moveMadePort).shipSunk(any(ShipSunkEvent.class), eq(gameSessionId));
//
////        // Check the ship is sunk
//        var opponentBoard = gameSession.getBoardForPlayer(gameSession.getOpponentId(player1Id));
//        assertEquals(CellState.HIT, opponentBoard.getBoardGrid()[coordinate.x()][coordinate.y()]);
//        assertEquals(true, opponentBoard.checkIfShipIsSunk(coordinate));
//    }
////
//    @Test
//    public void testMakeMove_Miss() {
//        // Arrange
//        Coordinate coordinate = new Coordinate(9, 2); // Miss coordinate
//        MakeMoveCommand command = new MakeMoveCommand(gameSessionId, player1Id, coordinate);
//
//        // Act
//        makeMoveUseCase.makeMove(command);
//
//        // Assert
//        verify(moveMadePort).moveMade(any(MoveMadeEvent.class), eq(gameSessionId));
//        verify(moveMadePort, never()).shipSunk(any(ShipSunkEvent.class), eq(gameSessionId));
//
//        // Check the cell state is MISS
//        var opponentBoard = gameSession.getBoardForPlayer(gameSession.getOpponentId(player1Id));
//        assertEquals(CellState.MISS, opponentBoard.getBoardGrid()[coordinate.x()][coordinate.y()]);
//    }
//
//    @Test
//    public void testMakeMove_InvalidMove() {
//        // Arrange
//        Coordinate coordinate = new Coordinate(1, 1); // Already targeted coordinate
//        MakeMoveCommand command = new MakeMoveCommand(gameSessionId, player1Id, coordinate);
//
//        // Simulate Player 1 already hitting the cell
//        gameSession.getBoardForPlayer(gameSession.getOpponentId(player1Id)).getBoardGrid()[1][1] = CellState.HIT;
//
//        // Act & Assert
//        UseCaseException exception = assertThrows(UseCaseException.class, () -> makeMoveUseCase.makeMove(command));
//
//        // Verify exception message
//        assertEquals("Move not allowed: Cannot hit the same cell twice.", exception.getMessage());
//
//        // Verify no events were published
//        verify(moveMadePort, never()).moveMade(any(), any());
//        verify(moveMadePort, never()).shipSunk(any(), any());
//    }
//
//    @Test
//    public void testMakeMove_NotPlayersTurn() {
//        // Arrange
//        Coordinate coordinate = new Coordinate(3, 3);
//        MakeMoveCommand command = new MakeMoveCommand(gameSessionId, player2Id, coordinate); // It's Player 1's turn
//
//        // Act & Assert
//        UseCaseException exception = assertThrows(UseCaseException.class, () -> makeMoveUseCase.makeMove(command));
//
//        // Verify exception message
//        assertEquals("Move not allowed: Not this player's turn", exception.getMessage());
//
//        // Verify no events were published
//        verify(moveMadePort, never()).moveMade(any(), any());
//        verify(moveMadePort, never()).shipSunk(any(), any());
//    }
//
//    @Test
//    public void testMakeMove_GameOver() {
//        // Arrange
//        // Use the existing game setup with two ships; we'll sink them all.
//        var opponentBoard = gameSession.getBoardForPlayer(gameSession.getOpponentId(player1Id));
//
//        // Hit all cells of the first ship
//        MakeMoveCommand command1 = new MakeMoveCommand(gameSessionId, player1Id, new Coordinate(1, 1));
//        MakeMoveCommand command2 = new MakeMoveCommand(gameSessionId, player1Id, new Coordinate(1, 2));
//        MakeMoveCommand command3 = new MakeMoveCommand(gameSessionId, player1Id, new Coordinate(1, 3));
//
//        // Hit all cells of the second ship
//        MakeMoveCommand command4 = new MakeMoveCommand(gameSessionId, player1Id, new Coordinate(2, 1));
//        MakeMoveCommand command5 = new MakeMoveCommand(gameSessionId, player1Id, new Coordinate(2, 2));
//        MakeMoveCommand command6 = new MakeMoveCommand(gameSessionId, player1Id, new Coordinate(2, 3));
//
//        // Act: Sink all ships
//        makeMoveUseCase.makeMove(command1);
//        makeMoveUseCase.makeMove(command2);
//        makeMoveUseCase.makeMove(command3);
//        makeMoveUseCase.makeMove(command4);
//        makeMoveUseCase.makeMove(command5);
//        makeMoveUseCase.makeMove(command6);
//
//        // Assert: Verify the "game over" handling
//        verify(moveMadePort, times(6)).moveMade(any(MoveMadeEvent.class), eq(gameSessionId));
//        verify(moveMadePort, times(2)).shipSunk(any(ShipSunkEvent.class), eq(gameSessionId));
//
//
//        // Check the game session is marked as over
//        assertEquals(true, gameSession.isGameOver());
//    }
//
//}
