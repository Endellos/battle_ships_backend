package be.kdg.battleships.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class GameSessionTest {

    private Player player1;
    private Player player2;
    private GameSession gameSession;

    @BeforeEach
    void setUp() {
        player1 = new Player(UUID.randomUUID(),"Player1");
        player2 = new Player(UUID.randomUUID(),"Player2");
        gameSession = new GameSession(player1, player2);
    }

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
