package be.kdg.battleships.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.LinkedList;
import java.util.Queue;

public class Lobby {

    private static final Logger logger = LoggerFactory.getLogger(Lobby.class);
    private static final int MAX_PLAYERS = 2; // Assuming a 2-player game
    private Queue<Player> queue;

    // Private constructor to prevent instantiation
    private Lobby() {
        this.queue = new LinkedList<>();
    }

    // Bill Pugh Singleton Design: The inner static class will hold the singleton instance
    private static class SingletonHelper {
        // The instance of the Lobby will be created only when this class is accessed.
        private static final Lobby INSTANCE = new Lobby();
    }

    // Public method to get the instance of the Lobby
    public static Lobby getInstance() {
        return SingletonHelper.INSTANCE;
    }

   public void addToQueue(Player player){

       this.queue.add(player);
       logger.info("{} has joined the lobby.", player.getUsername());

       if (this.queue.size() == MAX_PLAYERS) {
           logger.info("Game is starting...");
           pairPlayers();
       }
   }

//   if player leaves
    public void removeFromQueue(Player player) {
        this.queue.remove(player);
        logger.info("{} has left the lobby.", player.getUsername());  // Log player leaving
    }

   public void pairPlayers() {
        if (this.queue.size() >= MAX_PLAYERS) {
            Player player1 = this.queue.poll();  // Remove the first player from the queue
            Player player2 = this.queue.poll();  // Remove the second player

            // Log the pairing
            logger.info("Pairing players: {} and {}", player1.getUsername(), player2.getUsername());

            // Start a new game session with the paired players
            GameSession session = new GameSession(player1, player2);
            // You can add game session logic here, e.g., notifying players or starting the game
        }
    }

    public Queue<Player> getQueue() {
        return queue;
    }
}
