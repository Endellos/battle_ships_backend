package be.kdg.battleships.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board {

    private final Logger logger= LoggerFactory.getLogger(Board.class);
    private final int size = 10;
    private CellState[][] boardGrid;
    private List<Ship> ships;
    private boolean alreadySet;


    public Board() {
        this.boardGrid = new CellState[size][size];
        initializeOrResetBoard();
        alreadySet = false;
        ships = new ArrayList<>();
    }

    public boolean placeShips(List<Ship> ships){

        try{
            attemptToPlaceAllShips(ships);
            alreadySet = true;
            this.ships = ships;
            return alreadySet;
        }
        catch(IllegalArgumentException e){
            logger.error("Error placing ship: {}", e.getMessage());
            throw e;
        }
    }



    /////////////////////////////////////////////////////////////////////////////

    public Board placeShipsOnBoard() {

        int[] shipSizes = {2, 3, 3, 4, 5};

        for (int size : shipSizes) {
            List<Coordinate> shipCoordinates = createShipPosition(size);
            Ship ship = new Ship(size, shipCoordinates);
            this.ships.add(ship);
            placeShipOnGrid(shipCoordinates);
        }

        return this;
    }

    private List<Coordinate> createShipPosition(int size) {

        while (true) {

            ShipPosition shipPosition = randomlySelectTheShipPosition();
            int xCoordinate = randomlySelectACoordinate();
            int yCoordinate = randomlySelectACoordinate();

            // Try both positive and negative directions
            List<Coordinate> forwardCoordinates = generatePositions(size, shipPosition, xCoordinate, yCoordinate, true);
            if (!checkIfThereIsOverlapOrOutOfBounds(forwardCoordinates)) {
                return forwardCoordinates;
            }

            List<Coordinate> backwardCoordinates = generatePositions(size, shipPosition, xCoordinate, yCoordinate, false);
            if (!checkIfThereIsOverlapOrOutOfBounds(backwardCoordinates)) {
                return backwardCoordinates;
            }
        }
    }

    private List<Coordinate> generatePositions(int size, ShipPosition shipPosition, int x, int y, boolean forward) {

        List<Coordinate> coordinates = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            int newX = shipPosition == ShipPosition.VERTICAL ? (forward ? x + i : x - i) : x;
            int newY = shipPosition == ShipPosition.HORIZONTAL ? (forward ? y + i : y - i) : y;
            coordinates.add(new Coordinate(newX, newY));
        }
        return coordinates;
    }

    ////////////////////////////////////////////////////////////////////////////////



    private ShipPosition randomlySelectTheShipPosition(){

        Random random = new Random();
        int randomNumber = random.nextInt(2) + 1;
        return (randomNumber == 1) ? ShipPosition.VERTICAL : ShipPosition.HORIZONTAL;
    }

    private  int randomlySelectACoordinate(){
        Random random = new Random();
        return random.nextInt(10);
    }

    private void attemptToPlaceAllShips(List<Ship> ships) {
        checkIfWeHaveFiveShipsWithTheCorrectSizes(ships);
        ships.forEach(this::placeShip);
    }

    private void initializeOrResetBoard(){

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                boardGrid[i][j] = CellState.WATER;
            }
        }
    }

    private void checkIfWeHaveFiveShipsWithTheCorrectSizes(List<Ship> ships){

        if(ships.size() != 5){
            throw new IllegalArgumentException("There are not 5 ships!");
        }

        long countSize3 = ships.stream().filter(ship -> ship.getPositions().size() == 3).count();
        long countSize2 = ships.stream().filter(ship -> ship.getPositions().size() == 2).count();
        long countSize4 = ships.stream().filter(ship -> ship.getPositions().size() == 4).count();
        long countSize5 = ships.stream().filter(ship -> ship.getPositions().size() == 5).count();

        if (countSize3 != 2 || countSize2 != 1 || countSize4 != 1 || countSize5 != 1) {
            throw new IllegalArgumentException("At least one of the ship sizes does not match the required configuration.");
        }
    }



    public boolean checkIfShipIsSunk(Coordinate coordinates) {
        return ships.stream()
                .filter(ship -> ship.getPositions().contains(coordinates))
                .findFirst()
                .map(ship -> {
                    boolean isSunk = checkIfEveryPositionOfShipIsHit(ship);
                    ship.setIsSunk(isSunk);
                    return isSunk;
                })
                .orElse(false); // I return false if no ship contains the coordinates
    }

    private boolean checkIfEveryPositionOfShipIsHit(Ship ship) {
        return ship.getPositions().stream()
                .allMatch(position -> boardGrid[position.x()][position.y()] == CellState.HIT);
    }


    public boolean areAllShipsSunk() {
        return ships.stream().allMatch(Ship::isSunk);
    }


    public Move applyMove(Coordinate coordinates) {

        int x = coordinates.x();
        int y = coordinates.y();
        Move move;

        checkIfValidCoordinates(x, y);

        // Determine result of move
        CellState currentState = boardGrid[x][y];


        checkIfCellWasAlreadyHit(currentState);
        move = setCellStateToHitOrMiss(currentState, x, y, coordinates);

        return move;
    }

    private void checkIfValidCoordinates(int x, int y) {

        if (x < 0 || x >= size || y < 0 || y >= size) {
            throw new IllegalArgumentException("Move is out of bounds");
        }
    }

    private void checkIfCellWasAlreadyHit(CellState currentState) {

        if (currentState == CellState.HIT || currentState == CellState.MISS) {
            throw new IllegalArgumentException("Cannot hit the same cell twice.");
        }

    }

    private Move setCellStateToHitOrMiss(CellState currentState, int x, int y, Coordinate coordinates) {

        if (currentState == CellState.SHIP) {
            boardGrid[x][y] = CellState.HIT; // Update board
            return new Move(coordinates, CellState.HIT);
        }
        else{
            boardGrid[x][y] = CellState.MISS; // Update board
            return new Move(coordinates, CellState.MISS);
        }
    }


    // Method to place a ship on the board
    private void placeShip(Ship ship) {

        List<Coordinate> positions = ship.getPositions();
        checkIfInvalidPositionsOrLengthMismatch(positions, ship);
        checkIfThereIsOverlapOrOutOfBounds(positions);
        placeShipOnGrid(positions);
    }

    private void placeShipOnGrid(List<Coordinate> positions) {

        for (Coordinate coord : positions) {
            boardGrid[coord.x()][coord.y()] = CellState.SHIP;
        }

    }

    private boolean checkIfThereIsOverlapOrOutOfBounds(List<Coordinate> positions){

        boolean isThereOverlap = false;

        for (Coordinate coord : positions) {
            if (!isValidCoordinate(coord) || boardGrid[coord.x()][coord.y()] != CellState.WATER) {
                isThereOverlap = true;
            }
        }

        return isThereOverlap;
    }

    private void checkIfInvalidPositionsOrLengthMismatch(List<Coordinate> positions, Ship ship) {

        if (!isValid(positions, ship.getLength())) {
            throw new IllegalArgumentException("Cannot place ship: Invalid positions or length mismatch.");
        }
    }


    // Check if a coordinate is within board bounds
    private boolean isValidCoordinate(Coordinate coord) {
        return coord.x() >= 0 && coord.x() < size && coord.y() >= 0 && coord.y() < size;
    }

    // Validate ship placement rules
    private boolean isValid(List<Coordinate> positions, int length) {
        // Check length
        if (positions.size() != length) {
            return false;
        }

        // Check adjacency
        for (int i = 1; i < positions.size(); i++) {
            Coordinate prev = positions.get(i - 1);
            Coordinate curr = positions.get(i);

            // Ensure positions are horizontally or vertically adjacent
            boolean isAdjacent = (prev.x() == curr.x() && Math.abs(prev.y() - curr.y()) == 1)
                    || (prev.y() == curr.y() && Math.abs(prev.x() - curr.x()) == 1);
            if (!isAdjacent) {
                return false;
            }
        }
        return true;
    }

    public CellState[][] getBoardGrid() {
        return boardGrid;
    }

    public boolean isAlreadySet() {
        return alreadySet;
    }
}

