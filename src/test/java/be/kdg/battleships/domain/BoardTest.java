//package be.kdg.battleships.domain;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class BoardTest {
//
//
//    private Board board;
//
//    @BeforeEach
//    void setUp() {
//        board = new Board();
//        board.placeShipsOnBoard();
//    }
//
//    @Test
//    void testPlaceShipsOnBoardSuccessfulPlacement() {
//
//        // Assert: Ensure that the correct number of ships is placed
//        assertEquals(5, board.getShips().size(), "There should be exactly 5 ships on the board.");
//
//        // Assert: Validate the grid to ensure all ship positions are marked as SHIP
//        CellState[][] boardGrid = board.getBoardGrid();
//        long shipCells = 0;
//        for (int i = 0; i < 10; i++) {
//            for (int j = 0; j < 10; j++) {
//                if (boardGrid[i][j] == CellState.SHIP) {
//                    shipCells++;
//                }
//            }
//        }
//
//        // The sum of ship cells should match the total ship sizes
//        int totalShipCells = 2 + 3 + 3 + 4 + 5;
//        assertEquals(totalShipCells, shipCells, "The number of SHIP cells should match the total ship sizes.");
//
//        // Assert: Ensure ships don't overlap
//        board.getShips().forEach(ship -> {
//            ship.getPositions().forEach(position -> {
//                assertEquals(CellState.SHIP, boardGrid[position.x()][position.y()],
//                        "Each ship position should correspond to a SHIP cell on the grid.");
//            });
//        });
//
//        // Assert: Ensure all ships are within bounds
//        board.getShips().forEach(ship -> {
//            ship.getPositions().forEach(position -> {
//                assertTrue(position.x() >= 0 && position.x() < 10, "Ship position x is out of bounds.");
//                assertTrue(position.y() >= 0 && position.y() < 10, "Ship position y is out of bounds.");
//            });
//        });
//
//        // Assert: The board is set to alreadySet
//
//
//        // Do not delete this, it is just to print the positions and appreciate the creation of them
////        board.getShips().forEach(ship -> {
////            System.out.println(ship.getPositions());
////        });
//    }
//
//
//    @Test
//    void testApplyMoveHitShip() {
//        // Arrange: Get a coordinate where there is a ship
//        Coordinate coordinate = board.getShips().get(0).getPositions().get(0);
//
//        // Act: Make a move on the ship position
//        Move move = board.applyMove(coordinate);
//
//        // Assert: Verify the move registers as a hit
//        assertEquals(CellState.HIT, move.cellState());
//        assertEquals(CellState.HIT, board.getBoardGrid()[coordinate.x()][coordinate.y()]);
//    }
//
//    @Test
//    void testApplyMoveMiss() {
//        // Act: Make a move on a cell with water
//
//        CellState[][] boardGrid = board.getBoardGrid();
//        Coordinate coordinate = new Coordinate(12, 12);
//
//        for (int row = 0; row < 10; row++) {
//            for (int col = 0; col < 10; col++) {
//                if (boardGrid[row][col] == CellState.WATER) {
//                    coordinate = new Coordinate(row, col);
//                    break;
//                }
//            }
//        }
//
//        Move move = board.applyMove(coordinate);
//
//        // Assert: Verify the move registers as a miss
//        assertEquals(CellState.MISS, move.cellState());
//        assertEquals(CellState.MISS, board.getBoardGrid()[coordinate.x()][coordinate.y()]);
//    }
//
//    @Test
//    void testApplyMoveCellAlreadyHit() {
//
//        // Arrange: Get a coordinate where there is a ship
//        Coordinate coordinate = board.getShips().get(0).getPositions().get(0);
//        CellState[][] boardGrid = board.getBoardGrid();
//        boardGrid[coordinate.x()][coordinate.y()] = CellState.HIT;
//
//        // Act & Assert: Verify hitting the same cell throws an exception
//        Exception exception = assertThrows(IllegalArgumentException.class, () -> board.applyMove(coordinate));
//        assertEquals("Cannot hit the same cell twice.", exception.getMessage());
//    }
//
//    @Test
//    void testApplyMoveOutOfBounds() {
//        // Act & Assert: Verify an out-of-bounds move throws an exception
//        Exception exception = assertThrows(IllegalArgumentException.class, () -> board.applyMove(new Coordinate(-1, 8)));
//        assertEquals("Move is out of bounds", exception.getMessage());
//    }
//
//}
