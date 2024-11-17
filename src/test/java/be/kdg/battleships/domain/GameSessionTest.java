//package be.kdg.battleships.domain;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//class GameSessionTest {
//
//
//    private GameSession gameSession;
//    private Player player1;
//    private Player player2;
//    private Board board1;
//    private Board board2;
//    private Coordinates coordinates;
//
//    @BeforeEach
//    public void setUp() {
//        player1 = mock(Player.class);
//        player2 = mock(Player.class);
//        board1 = mock(Board.class);
//        board2 = mock(Board.class);
//
//        coordinates = new Coordinates(2, 3);
//
//        gameSession = new GameSession(player1, player2);
//
//        gameSession.setBoard1(board1);
//        gameSession.setBoard2(board2);
//        gameSession.setCurrentPlayer(player1);
//    }
//
//    @Test
//    public void testProcessMovePlayerTurnHitButGameNotEnded() {
//        // Arrange
//        CellState cellState = CellState.HIT; // Example cell state
//        Move move = new Move(coordinates, cellState);
//
//        when(board2.applyMove(coordinates)).thenReturn(move);
//        when(board2.checkIfShipIsSunk(coordinates)).thenReturn(false);
//
//        // Act
//        Move result = gameSession.processMove(player1, coordinates);
//
//        // Assert
//        assertNotNull(result);
//        assertEquals(coordinates, result.coordinates());
//        assertEquals(cellState, result.cellState());
//        assertEquals(GameStatus.IN_PROGRESS, gameSession.getGameStatus());
//
//        //Verify
//        verify(board2, times(1)).applyMove(coordinates);
//        verify(board2, times(1)).checkIfShipIsSunk(coordinates);
//        verify(board2, times(0)).areAllShipsSunk();
//    }
//
//    @Test
//    public void testProcessMoveNotCurrentPlayersTurn() {
//
//        // Arrange
//        CellState cellState = CellState.HIT;
//        Move move = new Move(coordinates, cellState);
//
//        when(board2.applyMove(coordinates)).thenReturn(move);
//
//        // Act
//        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
//            gameSession.processMove(player2, coordinates);
//        });
//
//        // Assert
//        assertEquals("Not this player's turn", exception.getMessage());
//    }
//
//    @Test
//    public void testProcessMoveShipSunkAndGameEnded() {
//
//        // Arrange
//        CellState cellState = CellState.HIT;
//        Move move = new Move(coordinates, cellState);
//
//        when(board2.applyMove(coordinates)).thenReturn(move);
//        when(board2.checkIfShipIsSunk(coordinates)).thenReturn(true);
//        when(board2.areAllShipsSunk()).thenReturn(true);
//
//        // Act
//        Move result = gameSession.processMove(player1, coordinates);
//
//        // Assert
//        assertNotNull(result);
//        assertEquals(coordinates, result.coordinates());
//        assertEquals(cellState, result.cellState());
//        assertEquals(GameStatus.ENDED, gameSession.getGameStatus());
//
//        //Verify
//        verify(board2, times(1)).applyMove(coordinates);
//        verify(board2, times(1)).checkIfShipIsSunk(coordinates);
//        verify(board2, times(1)).areAllShipsSunk();
//    }
//}
