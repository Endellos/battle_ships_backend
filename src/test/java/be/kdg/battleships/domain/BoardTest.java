package be.kdg.battleships.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {


    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
    }

    @Test
    void testPlaceShipsOnBoard_SuccessfulPlacement() {
        // Act
        board.placeShipsOnBoard();

        // Assert: Ensure that the correct number of ships is placed
        assertEquals(5, board.getShips().size(), "There should be exactly 5 ships on the board.");

        // Assert: Validate the grid to ensure all ship positions are marked as SHIP
        CellState[][] boardGrid = board.getBoardGrid();
        long shipCells = 0;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (boardGrid[i][j] == CellState.SHIP) {
                    shipCells++;
                }
            }
        }

        // The sum of ship cells should match the total ship sizes
        int totalShipCells = 2 + 3 + 3 + 4 + 5;
        assertEquals(totalShipCells, shipCells, "The number of SHIP cells should match the total ship sizes.");

        // Assert: Ensure ships don't overlap
        board.getShips().forEach(ship -> {
            ship.getPositions().forEach(position -> {
                assertEquals(CellState.SHIP, boardGrid[position.x()][position.y()],
                        "Each ship position should correspond to a SHIP cell on the grid.");
            });
        });

        // Assert: Ensure all ships are within bounds
        board.getShips().forEach(ship -> {
            ship.getPositions().forEach(position -> {
                assertTrue(position.x() >= 0 && position.x() < 10, "Ship position x is out of bounds.");
                assertTrue(position.y() >= 0 && position.y() < 10, "Ship position y is out of bounds.");
            });
        });

        board.getShips().forEach(ship -> {
            System.out.println(ship.getPositions());
        });
    }
}
