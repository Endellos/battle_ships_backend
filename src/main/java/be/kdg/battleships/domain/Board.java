package be.kdg.battleships.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board {

    private final Logger logger = LoggerFactory.getLogger(Board.class);
    private final int size = 10;
    private CellState[][] boardGrid;
    private List<Ship> ships;


    public Board() {
        this.boardGrid = new CellState[size][size];
        initializeBoard();

        ships = new ArrayList<>();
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
            if (checkIfThereIsNotOverlapOrOutOfBounds(forwardCoordinates)) {
                return forwardCoordinates;
            }

            List<Coordinate> backwardCoordinates = generatePositions(size, shipPosition, xCoordinate, yCoordinate, false);
            if (checkIfThereIsNotOverlapOrOutOfBounds(backwardCoordinates)) {
                return backwardCoordinates;
            }
        }
    }

    public int getSize() {
        return size;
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


    private ShipPosition randomlySelectTheShipPosition() {

        Random random = new Random();
        int randomNumber = random.nextInt(2) + 1;
        return (randomNumber == 1) ? ShipPosition.VERTICAL : ShipPosition.HORIZONTAL;
    }

    private int randomlySelectACoordinate() {
        Random random = new Random();
        return random.nextInt(10);
    }


    /**
     * Initializes the board by setting all cells to WATER.
     * This method iterates over the entire board grid and sets each cell to the default state of WATER.
     */
//    public for testing
    public void initializeBoard() {

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                boardGrid[i][j] = CellState.WATER;
            }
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

//    for testing
    public void placeShip(Ship ship) {
        // Ensure the ship's coordinates do not overlap or go out of bounds
        if (!checkIfThereIsNotOverlapOrOutOfBounds(ship.getPositions())) {
            throw new IllegalArgumentException("Ship position is invalid: overlaps or out of bounds.");
        }

        // Add the ship to the list and update the board grid
        ships.add(ship);
        placeShipOnGrid(ship.getPositions());

        logger.info("Ship placed on the board: {}", ship.getPositions());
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
        } else {
            boardGrid[x][y] = CellState.MISS; // Update board
            return new Move(coordinates, CellState.MISS);
        }
    }


    private void placeShipOnGrid(List<Coordinate> positions) {

        for (Coordinate coord : positions) {
            boardGrid[coord.x()][coord.y()] = CellState.SHIP;
        }

    }

    private boolean checkIfThereIsNotOverlapOrOutOfBounds(List<Coordinate> positions) {

        for (Coordinate coord : positions) {
            if (!isValidCoordinate(coord) || boardGrid[coord.x()][coord.y()] != CellState.WATER) {
                return false;
            }
        }
        return true;
    }


    // Check if a coordinate is within board bounds
    private boolean isValidCoordinate(Coordinate coord) {
        return coord.x() >= 0 && coord.x() < size && coord.y() >= 0 && coord.y() < size;
    }


    public CellState[][] getBoardGrid() {
        return boardGrid;
    }


    public List<Ship> getShips() {
        return ships;
    }

    public void setShips(List<Ship> ships) {
        this.ships = ships;
    }
}

