package be.kdg.battleships.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class BoardTest {

    private Board board;
    private Ship ship1, ship2;
    private List<Ship> ships;

    @BeforeEach
    void setUp() {
        // Create mock ships
        ship1 = mock(Ship.class);
        ship2 = mock(Ship.class);

        // Create positions for ship1
        List<Coordinates> positions1 = List.of(new Coordinates(0, 0), new Coordinates(0, 1), new Coordinates(0, 2));
        when(ship1.getPositions()).thenReturn(positions1);

        // Create positions for ship2
        List<Coordinates> positions2 = List.of(new Coordinates(1, 0), new Coordinates(1, 1), new Coordinates(1, 2));
        when(ship2.getPositions()).thenReturn(positions2);

        ships = List.of(ship1, ship2);

        // Initialize Board with mock ships
        board = new Board(ships);

        // Get the board grid and set initial states to WATER
        CellState[][] boardGrid = board.getBoardGrid();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                boardGrid[i][j] = CellState.WATER;  // Default to WATER
            }
        }

        // Set the initial cell state to SHIP where ships are located
        for (Coordinates pos : positions1) {
            boardGrid[pos.x()][pos.y()] = CellState.SHIP;
        }
        for (Coordinates pos : positions2) {
            boardGrid[pos.x()][pos.y()] = CellState.SHIP;
        }
    }

    @Test
    void testCheckIfShipIsSunkWhenShipIsNotSunk() {
        // Ship will not sunk since no coordinates have been hit before
        Coordinates hitCoord = new Coordinates(0, 0);

        when(ship1.isSunk()).thenReturn(false);

        boolean isSunk = board.checkIfShipIsSunk(hitCoord);

        // Assert
        assertFalse(isSunk);

        // Verify
        verify(ship1, times(1)).setIsSunk(false);
        verify(ship1, times(1)).isSunk();
        verify(ship1, atLeastOnce()).getPositions();
    }

    @Test
    void testCheckIfShipIsSunkWhenShipIsSunk() {

        Coordinates hitCoord = new Coordinates(0, 0); // A position on ship1
        CellState[][] boardGrid = board.getBoardGrid();

        // Set cell states to HIT for all positions of the ship
        boardGrid[0][0] = CellState.HIT;
        boardGrid[0][1] = CellState.HIT;
        boardGrid[0][2] = CellState.HIT;

        when(ship1.isSunk()).thenReturn(true);

        boolean isSunk = board.checkIfShipIsSunk(hitCoord);

        // Assert
        assertTrue(isSunk);

        // Verify
        verify(ship1, times(1)).setIsSunk(true);
        verify(ship1, times(1)).isSunk();
        verify(ship1, atLeastOnce()).getPositions();
    }
}
