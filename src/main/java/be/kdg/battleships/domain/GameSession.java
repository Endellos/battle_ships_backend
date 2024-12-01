package be.kdg.battleships.domain;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

public class GameSession {

    private UUID uuid;
    private Player player1;
    private Player player2;

    private LocalDateTime startTime;
    private  LocalDateTime endTime;

    private Board board1;
    private Board board2;

    private GameStatus gameStatus;

    private Player currentPlayer;

    public GameSession(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.uuid = UUID.randomUUID();
        startGame();
    }


    public GameSession (Player player1) {
        this.player1 = player1;

        this.gameStatus = GameStatus.PENDING;

    }

    public boolean isGameOver() {
        return gameStatus.equals(GameStatus.ENDED);
    }
    public Player getWinner() {
        if (!isGameOver()) {
            throw new IllegalStateException("Game is not over yet");
        }
        if (getBoardForPlayer(player1.getUuid()).areAllShipsSunk()) {
            return player2;
        } else {
            return player1;
        }
    }
    public void changeTurn(){
//        only change turn if the last move was a miss
      if (currentPlayer.getMoves().get(currentPlayer.getMoves().size() - 1).cellState().equals(CellState.MISS)){
          Player otherPlayer = (currentPlayer.equals(player1)) ? player2 : player1;
          currentPlayer = otherPlayer;

    }}

    private void checkGameReady(){
        if (player2 == null || player2.equals(player1) || player1==null) {
            throw new IllegalStateException("Game cannot start without a second player");
        }
        setGameStatus(GameStatus.IN_PROGRESS);
        startTime = LocalDateTime.now();
    }


    public void startGame(){
        checkGameReady();
        setBoard1(placeShipsOnTheBoard());
        setBoard2(placeShipsOnTheBoard());
        currentPlayer = randomlySelectPlayerToPlayFirst();

    }

    public Board placeShipsOnTheBoard() {

        Board placedBoard = new Board().placeShipsOnBoard();

        return placedBoard;
    }

//    private Board getBoardForPlayer(UUID playerUUID) {
//        if (player1.getUuid().equals(playerUUID)) {
//            return board1 = new Board();
//        } else if (player2.getUuid().equals(playerUUID)) {
//            return board2 = new Board();
//        } else {
//            throw new IllegalStateException(playerUUID + " does not belong to any of these players");
//        }
//    }


    private Player randomlySelectPlayerToPlayFirst(){

        Random random = new Random();
        int randomNumber = random.nextInt(2) + 1;

        if(randomNumber == 1){
            return player1;
        }
        else{
            return player2;
        }
    }


    public Move processMove(Player player, Coordinate coordinates) {

        checkIfMoveCanBeMade(player);

        // Determine target board
        Board targetBoard = (player.equals(player1)) ? board2 : board1;

        // Apply the move
        Move move = targetBoard.applyMove(coordinates);

        player.addMove(move);
        boolean isShipSunk = targetBoard.checkIfShipIsSunk(coordinates);
        checkIfGameIsFinished(isShipSunk, targetBoard);

        changeTurn();

        return move; // Return the result to the frontend
    }
    public Ship getShipByCoordinate(Coordinate coordinate, UUID playerUUID) {

        Board targetBoard = getBoardForPlayer(playerUUID);
       return targetBoard.getShips().stream().filter(ship -> ship.getPositions().contains(coordinate)).findFirst().orElseThrow();
    }

    private void checkIfMoveCanBeMade(Player player){

        if(gameStatus != GameStatus.IN_PROGRESS){
            throw new IllegalStateException("Game is not in progress");
        }

        if (!player.equals(currentPlayer)) {
            throw new IllegalStateException("Not this player's turn");
        }
    }

    private void checkIfGameIsFinished(boolean isShipSunk, Board targetBoard){

        if(isShipSunk){

            boolean isTheGameOver = targetBoard.areAllShipsSunk();

            if(isTheGameOver){
                setGameStatus(GameStatus.ENDED);
                setEndTime(LocalDateTime.now());
            }
        }

    }

    public void resignGame(UUID playerUUID){
        setGameStatus(GameStatus.ENDED);
        setEndTime(LocalDateTime.now());

      getBoardForPlayer(playerUUID).getShips().forEach(ship -> ship.setIsSunk(true));

    }

    public Player getPlayerById(UUID playerUUID) {
        if (player1.getUuid().equals(playerUUID)) {
            return player1;
        } else if (player2.getUuid().equals(playerUUID)) {
            return player2;
        } else {
            throw new IllegalStateException(playerUUID + " does not belong to any of these players");
        }
    }

    public UUID getOpponentId(UUID playerId) {
        if (player1.getUuid().equals(playerId)) {
            return player2.getUuid();
        } else if (player2.getUuid().equals(playerId)) {
            return player1.getUuid();
        } else {
            throw new IllegalStateException(playerId + " does not belong to any of these players");
        }
    }

    public Player getPlayer1() {
        return player1;
    }

    public void setPlayer1(Player player1) {
        this.player1 = player1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public void setPlayer2(Player player2) {
        this.player2 = player2;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public Board getBoard1() {
        return board1;
    }

    public void setBoard1(Board board1) {
        this.board1 = board1;
    }

    public Board getBoard2() {
        return board2;
    }

    public void setBoard2(Board board2) {
        this.board2 = board2;
    }

    public GameStatus getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(GameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public void setCurrentPlayer(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    public UUID getUuid() {
        return uuid;
    }

    public Board getBoardForPlayer(UUID playerId) {
        if (playerId.equals(player1.getUuid())) {
            return board1;
        } else if (playerId.equals(player2.getUuid())) {
            return board2;
        } else {
            throw new IllegalStateException(playerId + " does not belong to any of these players");
        }
    }
}
