package be.kdg.battleships.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class Board {

    Logger logger= LoggerFactory.getLogger(Board.class);
    private final int size;

    private CellState[][] boardGrid;

    private List<Ship> ships;


    public Board(int size, List<Ship> ships) {
        this.size = size;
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

    public Move applyMove(Coordinates coordinates) {
        int x = coordinates.x();
        int y = coordinates.y();

        // Validate coordinates
        if (x < 0 || x >= size || y < 0 || y >= size) {
            throw new IllegalArgumentException("Move is out of bounds");
        }

        // Determine result of move
        CellState currentState = boardGrid[x][y];

        if (currentState == CellState.HIT || currentState == CellState.MISS) {
            throw new IllegalArgumentException("Cannot hit the same cell twice.");
        } else {
            if (currentState == CellState.SHIP) {
                boardGrid[x][y] = CellState.HIT; // Update board
                return new Move(coordinates, CellState.HIT);
            } else if (currentState == CellState.WATER) {
                boardGrid[x][y] = CellState.MISS; // Update board
                return new Move(coordinates, CellState.MISS);
            } else {
                // If the cell is already HIT or MISS, return it as is
                return new Move(coordinates, currentState);
            }
        }


    }


    // Method to place a ship on the board
    public boolean placeShip(Ship ship) {
        List<Coordinates> positions = ship.getPositions();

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
}

