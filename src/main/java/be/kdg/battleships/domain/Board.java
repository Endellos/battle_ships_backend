package be.kdg.battleships.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class Board {

    Logger logger= LoggerFactory.getLogger(Board.class);
    private final int size = 10;

    private CellState[][] boardGrid;

    private List<Ship> ships;


    public Board(List<Ship> ships) {

        this.boardGrid = new CellState[size][size];
        this.ships = ships;

        // Initialize the board with WATER
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                boardGrid[i][j] = CellState.WATER;
            }
        }
        for (Ship ship : ships) {
            try {
                placeShip(ship);
            }
            catch (IllegalArgumentException e) {
                logger.error("Error placing ship: {}", e.getMessage());
            }
        }
    }

    private void checkIfWeHaveFiveCorrectShipsInTheBoard(List<Ship> ships){

        checkIfThereAre5ShipsInTheBoard(ships);
        checkIfWeHaveTheShipsWithCorrectSize(ships);
    }

    private void checkIfThereAre5ShipsInTheBoard(List<Ship> ships){

        if(ships.size() != 5){
            throw new IllegalArgumentException("There're 5 ships!");
        }
    }

    private void checkIfWeHaveTheShipsWithCorrectSize(List<Ship> ships) {
        long countSize3 = ships.stream().filter(ship -> ship.getLength() == 3).count();
        long countSize2 = ships.stream().filter(ship -> ship.getLength() == 2).count();
        long countSize4 = ships.stream().filter(ship -> ship.getLength() == 4).count();
        long countSize5 = ships.stream().filter(ship -> ship.getLength() == 5).count();

        if (countSize3 != 2 || countSize2 != 1 || countSize4 != 1 || countSize5 != 1) {
            throw new IllegalArgumentException("Ship sizes do not match the required configuration.");
        }
    }


    public boolean checkIfShipIsSunk(Coordinates coordinates) {

        int shipsListIndex = 0;
        boolean shipNotFound = true;
        boolean isShipSunk = false;

        while (shipNotFound && shipsListIndex < ships.size()) {
            Ship ship = ships.get(shipsListIndex);

            if (ship.getPositions().contains(coordinates)) {
                shipNotFound = false;
                ship.setIsSunk(checkIfEveryPositionOfaShipIsHit(ship));
                isShipSunk = ship.isSunk();
            }
            shipsListIndex++;
        }

        return isShipSunk;
    }


    private boolean checkIfEveryPositionOfaShipIsHit(Ship ship) {

        int positionsOfAShipIndex = 0;
        boolean allPositionsHit = true;

        while (allPositionsHit && positionsOfAShipIndex < ship.getPositions().size()) {

            Coordinates position = ship.getPositions().get(positionsOfAShipIndex);
            CellState cellState = boardGrid[position.x()][position.y()];
            allPositionsHit = cellState == CellState.HIT;
            positionsOfAShipIndex++;
        }

        return allPositionsHit;
    }


    public boolean areAllShipsSunk() {
        for (Ship ship : ships) {
            if (!ship.isSunk()) {
                return false;
            }
        }
        return true;
    }


    public Move applyMove(Coordinates coordinates) {
        int x = coordinates.x();
        int y = coordinates.y();
        Move move;

        checkIfValidateCoordinates(x, y);

        // Determine result of move
        CellState currentState = boardGrid[x][y];


        checkIfCellWasAlreadyHit(currentState);
        move = setCellStateToHitOrMiss(currentState, x, y, coordinates);

        return move;
    }

    private void checkIfValidateCoordinates(int x, int y) {

        if (x < 0 || x >= size || y < 0 || y >= size) {
            throw new IllegalArgumentException("Move is out of bounds");
        }
    }

    private void checkIfCellWasAlreadyHit(CellState currentState) {

        if (currentState == CellState.HIT || currentState == CellState.MISS) {
            throw new IllegalArgumentException("Cannot hit the same cell twice.");
        }

    }

    private Move setCellStateToHitOrMiss(CellState currentState, int x, int y, Coordinates coordinates) {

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
    private boolean placeShip(Ship ship) {
        List<Coordinates> positions = ship.getPositions();

        checkIfWeHaveFiveCorrectShipsInTheBoard(ships);

        if (!isValid(positions, ship.getLength())) {
            throw new IllegalArgumentException("Cannot place ship: Invalid positions or length mismatch.");
        }

        for (Coordinates coord : positions) {
            if (!isValidCoordinate(coord) || boardGrid[coord.x()][coord.y()] != CellState.WATER) {
                throw new IllegalArgumentException("Cannot place ship: Overlap or out-of-bounds detected.");
            }
        }

        // Place the ship
        for (Coordinates coord : positions) {
            boardGrid[coord.x()][coord.y()] = CellState.SHIP;
        }
        ships.add(ship);
        return true;
    }


    // Check if a coordinate is within board bounds
    private boolean isValidCoordinate(Coordinates coord) {
        return coord.x() >= 0 && coord.x() < size && coord.y() >= 0 && coord.y() < size;
    }

    // Validate ship placement rules
    private boolean isValid(List<Coordinates> positions, int length) {
        // Check length
        if (positions.size() != length) {
            return false;
        }

        // Check adjacency
        for (int i = 1; i < positions.size(); i++) {
            Coordinates prev = positions.get(i - 1);
            Coordinates curr = positions.get(i);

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
}

