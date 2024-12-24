//package be.kdg.battleships.domain;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//
//import java.util.UUID;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//class GameSessionTest {
//
//
//    //    creating a session with 2 players -> gamestate should be in progress and 2 boards should be created
//    @Test
//    void testCreateGameSessionWith2Players() {
//        Player player1 = mock(Player.class);
//        Player player2 = mock(Player.class);
//        GameSession gameSession = new GameSession(player1, player2);
//        assertNotNull(gameSession.getBoard1());
//        assertNotNull(gameSession.getBoard2());
//        assertEquals(GameStatus.IN_PROGRESS, gameSession.getGameStatus());
//    }
//
//    //    creating a session with 1 player -> gamestate should be pending and no boards should be created
//    @Test
//    void testCreateGameSessionWithOnePlayer() {
//        Player player1 = mock(Player.class);
//        GameSession gameSession = new GameSession(player1);
//        assertEquals(GameStatus.PENDING, gameSession.getGameStatus());
//        assertNull(gameSession.getBoard1());
//        assertNull(gameSession.getBoard2());
//    }
//
////    changing turn should only be possible if the last move was a miss
//
//    @Test
//    void testChangeTurnOnMiss() {
//        // Arrange
//        Player player1 = new Player(UUID.randomUUID(), "player1");
//        Player player2 = mock(Player.class);
//        GameSession game = new GameSession(player1, player2);
//        game.setCurrentPlayer(player1);
//        Move move = new Move(new Coordinate(1, 1), CellState.MISS);
//        game.getCurrentPlayer().addMove(move);
//
//
//        // Act
//        game.changeTurn();
//
//        // Assert
//        assertEquals(player2, game.getCurrentPlayer(), "Turn should switch to player2 on MISS.");
//    }
//
//    @Test
//    void testNotChangeTurnOnHit() {
//        // Arrange
//        Player player1 = new Player(UUID.randomUUID(), "player1");
//        Player player2 = mock(Player.class);
//        GameSession game = new GameSession(player1, player2);
//        game.setCurrentPlayer(player1);
//        Move move = new Move(new Coordinate(1, 1), CellState.HIT);
//        game.getCurrentPlayer().addMove(move);
//
//
//        // Act
//        game.changeTurn();
//
//        // Assert
//        assertEquals(player1, game.getCurrentPlayer(), "Turn should stay with player 1 on hit.");
//    }
//
//    @Test
//    void testProcessMove() {
//        Player player1 = new Player(UUID.randomUUID(), "Player 1");
//        Player player2 = new Player(UUID.randomUUID(), "Player 2");
//        Board board1 = mock(Board.class);
//        Board board2 = mock(Board.class);
//        GameSession gameSession = new GameSession(player1, player2);
//        gameSession.setBoard1(board1);
//        gameSession.setBoard2(board2);
//        // Arrange
//        Coordinate coordinates = new Coordinate(3, 4);
//        Move move = new Move(coordinates, CellState.HIT);
//
//        // Mock board behavior
//        when(board2.applyMove(coordinates)).thenReturn(move);
//        when(board2.checkIfShipIsSunk(coordinates)).thenReturn(false);
//
//        // Set the current player to player1
//        gameSession.setCurrentPlayer(player1);
//
//        // Act
//        Move result = gameSession.processMove(player1, coordinates);
//
//        // Assert
//        // Verify the move was applied to the opponent's board
//        verify(board2).applyMove(coordinates);
//
////        and not on the current player's board
//        verify(board1, never()).applyMove(any());
//
//
//        // Verify the move was added to the player's moves
//        assertTrue(player1.getMoves().contains(move), "The move should be added to the player's list of moves.");
//
//        // Verify the game is not finished (no ship sunk)
//        assertEquals(GameStatus.IN_PROGRESS, gameSession.getGameStatus(), "The game should still be in progress.");
//
//        // Verify the turn does not switch
//        assertEquals(player1, gameSession.getCurrentPlayer(), "The turn should switch to the other player.");
//
//        // Verify the returned move is the same as applied
//        assertEquals(move, result, "The returned move should match the applied move.");
//    }
//
//    @Test
//    void testProcessMoveWhenNotPlayersTurn() {
//        Player player1 = new Player(UUID.randomUUID(), "Player 1");
//        Player player2 = new Player(UUID.randomUUID(), "Player 2");
//        Board board1 = mock(Board.class);
//        Board board2 = mock(Board.class);
//        GameSession gameSession = new GameSession(player1, player2);
//        gameSession.setBoard1(board1);
//        gameSession.setBoard2(board2);
//        // Arrange
//        Coordinate coordinates = new Coordinate(3, 4);
//        Move move = new Move(coordinates, CellState.HIT);
//
//        // Mock board behavior
//        when(board2.applyMove(coordinates)).thenReturn(move);
//        when(board2.checkIfShipIsSunk(coordinates)).thenReturn(false);
//
//        // Set the current player to player2
//        gameSession.setCurrentPlayer(player2);
//
//
//
//        assertThrows(IllegalStateException.class, () -> gameSession.processMove(player1, coordinates));
//        verify(board1, never()).applyMove(coordinates);
//        verify(board2, never()).applyMove(coordinates);
//    }
//
//
//}
