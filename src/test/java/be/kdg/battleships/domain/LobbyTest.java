package be.kdg.battleships.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.mockito.ArgumentCaptor;
import org.slf4j.Logger;

import java.util.UUID;

class LobbyTest {

    private Lobby lobby;
    private Player player1;
    private Player player2;
    private GameSession gameSession;

    @BeforeEach
    void setUp() {
        // Reset the singleton instance to avoid state persistence between tests
        lobby = Lobby.getInstance();
        lobby.getQueue().clear();  // Clear the queue before each test
        player1 = new Player(UUID.randomUUID(),"Player1");
        player2 = new Player(UUID.randomUUID(),"Player2");
        gameSession = mock(GameSession.class);
    }

    @Test
    void testAddPlayerToLobby() {
        lobby.addToQueue(player1);
        // Check if the player is added to the queue (asserting the size)
        assertEquals(1, lobby.getQueue().size());
        assert (lobby.getQueue().contains(player1));
    }

    @Test
    void testPairPlayersWhenTwoJoin() {
        Lobby spyLobby = spy(lobby);  // Spy on the real Lobby instance

        // Given: Two players join the lobby
        spyLobby.addToQueue(player1);
        spyLobby.addToQueue(player2);

        // When: The `pairPlayers` method is called after the second player joins
        // It should trigger the creation of a GameSession

        // Use an ArgumentCaptor to verify that the GameSession is created
        // First, we verify that the `pairPlayers` method is called
        verify(spyLobby, times(1)).addToQueue(player1);
        verify(spyLobby, times(1)).addToQueue(player2);


        // Now, the pairPlayers method should have triggered a GameSession creation
        verify(spyLobby, times(1)).pairPlayers();  // Ensure pairPlayers was called


    }

    @Test
    void testRemovePlayerFromQueue() {
        lobby.addToQueue(player1);  // Add player1 to the lobby
        lobby.removeFromQueue(player1);  // Remove player1 from the lobby

        // Ensure the queue is empty after removal
        assertTrue(lobby.getQueue().isEmpty());
    }

    @Test
    void testNotPairPlayersIfOnlyOnePlayerJoins() {
        // Spy on the Lobby instance
        Lobby spyLobby = spy(lobby);

        // Add only one player to the queue
        spyLobby.addToQueue(player1);

        // Assert that the queue has exactly one player
        assertEquals(1, spyLobby.getQueue().size(), "There should be exactly 1 player in the lobby.");

        // Verify that pairPlayers() was NOT called (since there is only one player)
        verify(spyLobby, never()).pairPlayers();  // Ensure that pairPlayers is NOT called

    }

    @Test
    void testLobbySingleton() {
        // Ensure the Lobby instance is a singleton
        Lobby lobby2 = Lobby.getInstance();

        // Assert that both instances are the same
        assertSame(lobby, lobby2, "Both lobby instances should be the same.");
    }
}
