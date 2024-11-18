package be.kdg.battleships.domain;

import java.time.LocalDateTime;
import java.util.List;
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
        this.startTime = LocalDateTime.now();
        this.gameStatus = GameStatus.IN_PROGRESS;
    }


    public GameSession (Player player1) {
        this.player1 = player1;
        this.startTime = LocalDateTime.now();
        this.gameStatus = GameStatus.PENDING;

    }
    public void changeTurn(){
        if(currentPlayer == player1){
            currentPlayer = player2;
        }else{
            currentPlayer = player1;
        }
    }

    public void gamePreparation(){
        if (player2 == null || player2.equals(player1) || player1==null) {
            throw new IllegalStateException("Game cannot start without a second player");
        }
        setGameStatus(GameStatus.PREPARATION);
    }

    public boolean placeShipsOnTheBoard(List<Ship> ships, UUID playerUUID){

//        boolean piecesCorrectlyPlaced;
//
//        if(player1.getUuid().equals(playerUUID)){
//
//            board1 = new Board();
//            piecesCorrectlyPlaced = board1.placeShips(ships);
//        }
//        else if(player2.getUuid().equals(playerUUID)){
//
//            board2 = new Board();
//            piecesCorrectlyPlaced = board2.placeShips(ships);
//        }
//        else{
//            throw new IllegalStateException(playerUUID + " does not belong to any of these players");
//        }
//
//        checkIfGameReadyToBeStarted();
//
//        return piecesCorrectlyPlaced;

        return true;
    }

    private void checkIfGameReadyToBeStarted(){

        if(board1.isAlreadySet() && board2.isAlreadySet()){
            this.gameStatus = GameStatus.IN_PROGRESS;
            this.startTime = LocalDateTime.now();
        }
    }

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
            }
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
}
