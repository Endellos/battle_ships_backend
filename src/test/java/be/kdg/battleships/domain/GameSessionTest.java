package be.kdg.battleships.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GameSessionTest {


    private GameSession gameSession;
    private Player player1;
    private Player player2;
    private Board board1;
    private Board board2;
    private Coordinates coordinates;

    @BeforeEach
    public void setUp() {
        player1 = mock(Player.class);
        player2 = mock(Player.class);
        board1 = mock(Board.class);
        board2 = mock(Board.class);

        coordinates = new Coordinates(2, 3);

        gameSession = new GameSession(player1, player2);

        gameSession.setBoard1(board1);
        gameSession.setBoard2(board2);
        gameSession.setCurrentPlayer(player1);
    }

    @Test
    public void testProcessMovePlayerTurnHitButGameNotEnded() {
        // Arrange
        CellState cellState = CellState.HIT; // Example cell state
        Move move = new Move(coordinates, cellState);

        when(board2.applyMove(coordinates)).thenReturn(move);
        when(board2.checkIfShipIsSunk(coordinates)).thenReturn(false);

        // Act
        Move result = gameSession.processMove(player1, coordinates);

        // Assert
        assertNotNull(result);
        assertEquals(coordinates, result.coordinates());
        assertEquals(cellState, result.cellState());
        assertEquals(GameStatus.IN_PROGRESS, gameSession.getGameStatus());

        //Verify
        verify(board2, times(1)).applyMove(coordinates);
        verify(board2, times(1)).checkIfShipIsSunk(coordinates);
        verify(board2, times(0)).areAllShipsSunk();
    }

    @Test
    public void testProcessMoveNotCurrentPlayersTurn() {

        // Arrange
        CellState cellState = CellState.HIT;
        Move move = new Move(coordinates, cellState);

        when(board2.applyMove(coordinates)).thenReturn(move);

        // Act
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            gameSession.processMove(player2, coordinates);
        });

        // Assert
        assertEquals("Not this player's turn", exception.getMessage());
    }

    @Test
    public void testProcessMoveShipSunkAndGameEnded() {

        // Arrange
        CellState cellState = CellState.HIT;
        Move move = new Move(coordinates, cellState);

        when(board2.applyMove(coordinates)).thenReturn(move);
        when(board2.checkIfShipIsSunk(coordinates)).thenReturn(true);
        when(board2.areAllShipsSunk()).thenReturn(true);

        // Act
        Move result = gameSession.processMove(player1, coordinates);

        // Assert
        assertNotNull(result);
        assertEquals(coordinates, result.coordinates());
        assertEquals(cellState, result.cellState());
        assertEquals(GameStatus.ENDED, gameSession.getGameStatus());

        //Verify
        verify(board2, times(1)).applyMove(coordinates);
        verify(board2, times(1)).checkIfShipIsSunk(coordinates);
        verify(board2, times(1)).areAllShipsSunk();
    }

//    private Player player1;
//    private Player player2;
//    private GameSession gameSession;
//
//    @BeforeEach
//    void setUp() {
//        player1 = new Player(UUID.randomUUID(),"Player1");
//        player2 = new Player(UUID.randomUUID(),"Player2");
//        gameSession = new GameSession(player1, player2);
//    }

//    @Test
//    void testGameSessionInitialization() {
//        assertNotNull(gameSession);
//        assertEquals(player1, gameSession.getPlayer1());
//        assertEquals(player2, gameSession.getPlayer2());
//        assertNotNull(gameSession.getBoard(player1));
//        assertNotNull(gameSession.getBoard(player2));
//    }
//
//    @Test
//    void testPlaceShipsSuccessfully() {
//        Board player1Board = gameSession.getBoard(player1);
//
//        assertTrue(player1Board.placeShip(new Ship(3), List.of(
//                new Coordinates(0, 0),
//                new Coordinates(0, 1),
//                new Coordinates(0, 2)
//        )), "Ship placement should succeed.");
//    }
//
//    @Test
//    void testPlaceShipsInvalid() {
//        Board player1Board = gameSession.getBoard(player1);
//
//        // Invalid placement (diagonal)
//        assertFalse(player1Board.placeShip(new Ship(3), List.of(
//                new Coordinates(0, 0),
//                new Coordinates(1, 1),
//                new Coordinates(2, 2)
//        )), "Diagonal placement should fail.");
//
//        // Invalid placement (overlapping ships)
//        player1Board.placeShip(new Ship(3), List.of(
//                new Coordinates(0, 0),
//                new Coordinates(0, 1),
//                new Coordinates(0, 2)
//        ));
//        assertFalse(player1Board.placeShip(new Ship(2), List.of(
//                new Coordinates(0, 1),
//                new Coordinates(0, 2)
//        )), "Overlapping placement should fail.");
//    }
//
//    @Test
//    void testMakeMoveHit() {
//        Board player2Board = gameSession.getBoard(player2);
//
//        // Place a ship on Player2's board
//        player2Board.placeShip(new Ship(3), List.of(
//                new Coordinates(1, 1),
//                new Coordinates(1, 2),
//                new Coordinates(1, 3)
//        ));
//
//        // Player1 makes a move
//        Move move = gameSession.makeMove(player1, new Coordinates(1, 2));
//        assertEquals(CellState.HIT, move.cellState(), "The move should result in a HIT.");
//    }
//
//    @Test
//    void testMakeMoveMiss() {
//        // Player1 makes a move to an empty spot on Player2's board
//        Move move = gameSession.makeMove(player1, new Coordinates(5, 5));
//        assertEquals(CellState.MISS, move.cellState(), "The move should result in a MISS.");
//    }
//
//    @Test
//    void testTurnsAreEnforced() {
//        // Player1 makes a move
//        gameSession.makeMove(player1, new Coordinates(1, 1));
//
//        // Player1 tries to move again without Player2 moving
//        assertThrows(IllegalStateException.class, () -> {
//            gameSession.makeMove(player1, new Coordinates(2, 2));
//        }, "Player1 should not be allowed to play out of turn.");
//    }
//
//    @Test
//    void testGameOver() {
//        Board player2Board = gameSession.getBoard(player2);
//
//        // Place a single ship on Player2's board
//        player2Board.placeShip(new Ship(1), List.of(
//                new Coordinates(0, 0)
//        ));
//
//        // Player1 sinks Player2's ship
//        gameSession.makeMove(player1, new Coordinates(0, 0));
//
//        assertTrue(gameSession.isGameOver(), "The game should be over after all ships are sunk.");
//        assertEquals(player1, gameSession.getWinner(), "Player1 should be the winner.");
//    }
}
