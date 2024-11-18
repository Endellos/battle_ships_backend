//package be.kdg.battleships.domain;
//
//import org.junit.jupiter.api.Test;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//public class BoardTest {
//
//
//
//    @Test
//    void testPlaceShipsWithValidInput() {
//        // Arrange
//        Board board = new Board();
//
//        Ship mockShip1 = mock(Ship.class);
//        Ship mockShip2 = mock(Ship.class);
//        Ship mockShip3 = mock(Ship.class);
//        Ship mockShip4 = mock(Ship.class);
//        Ship mockShip5 = mock(Ship.class);
//
//        List<Ship> ships = List.of(mockShip1, mockShip2, mockShip3, mockShip4, mockShip5);
//
//        when(mockShip1.getPositions()).thenReturn(List.of(new Coordinates(0, 0), new Coordinates(0, 1), new Coordinates(0, 2)));
//        when(mockShip2.getPositions()).thenReturn(List.of(new Coordinates(1, 0), new Coordinates(1, 1), new Coordinates(1, 2)));
//        when(mockShip3.getPositions()).thenReturn(List.of(new Coordinates(2, 0), new Coordinates(2, 1)));
//        when(mockShip4.getPositions()).thenReturn(List.of(new Coordinates(3, 0), new Coordinates(3, 1), new Coordinates(3, 2), new Coordinates(3, 3)));
//        when(mockShip5.getPositions()).thenReturn(List.of(new Coordinates(4, 0), new Coordinates(4, 1), new Coordinates(4, 2), new Coordinates(4, 3), new Coordinates(4, 4)));
//
//        when(mockShip1.getLength()).thenReturn(3);
//        when(mockShip2.getLength()).thenReturn(3);
//        when(mockShip3.getLength()).thenReturn(2);
//        when(mockShip4.getLength()).thenReturn(4);
//        when(mockShip5.getLength()).thenReturn(5);
//
//        // Act
//        boolean result = board.placeShips(ships);
//
//        // Assert
//        assertTrue(result);
//
//        for (Coordinates coord : mockShip1.getPositions()) {
//            assertEquals(CellState.SHIP, board.getBoardGrid()[coord.x()][coord.y()]);
//        }
//        for (Coordinates coord : mockShip2.getPositions()) {
//            assertEquals(CellState.SHIP, board.getBoardGrid()[coord.x()][coord.y()]);
//        }
//        for (Coordinates coord : mockShip3.getPositions()) {
//            assertEquals(CellState.SHIP, board.getBoardGrid()[coord.x()][coord.y()]);
//        }
//        for (Coordinates coord : mockShip4.getPositions()) {
//            assertEquals(CellState.SHIP, board.getBoardGrid()[coord.x()][coord.y()]);
//        }
//        for (Coordinates coord : mockShip5.getPositions()) {
//            assertEquals(CellState.SHIP, board.getBoardGrid()[coord.x()][coord.y()]);
//        }
//
//        // Verify
//        verify(mockShip1, atLeastOnce()).getPositions();
//        verify(mockShip1, times(1)).getLength();
//        verify(mockShip2, atLeastOnce()).getPositions();
//        verify(mockShip2, times(1)).getLength();
//        verify(mockShip3, atLeastOnce()).getPositions();
//        verify(mockShip3, times(1)).getLength();
//        verify(mockShip4, atLeastOnce()).getPositions();
//        verify(mockShip4, times(1)).getLength();
//        verify(mockShip5, atLeastOnce()).getPositions();
//        verify(mockShip5, times(1)).getLength();
//    }
//
//
//
//    @Test
//    void testPlaceShipsWithLessThanFiveShips() {
//        // Arrange
//        Board board = new Board();
//
//        Ship mockShip1 = mock(Ship.class);
//        Ship mockShip2 = mock(Ship.class);
//        Ship mockShip3 = mock(Ship.class);
//        Ship mockShip4 = mock(Ship.class);
//
//        List<Ship> ships = List.of(mockShip1, mockShip2, mockShip3, mockShip4);
//
//        // Act & Assert
//        IllegalArgumentException exception = assertThrows(
//                IllegalArgumentException.class,
//                () -> board.placeShips(ships),
//                "There are not 5 ships!"
//        );
//
//        //Assert
//        assertEquals("There are not 5 ships!", exception.getMessage(), "Exception message does not match");
//
//        for (int i = 0; i < board.getBoardGrid().length; i++) {
//            for (int j = 0; j < board.getBoardGrid()[i].length; j++) {
//                assertEquals(CellState.WATER, board.getBoardGrid()[i][j]);
//            }
//        }
//
//        verify(mockShip1, times(0)).getPositions();
//        verify(mockShip1, times(0)).getLength();
//        verify(mockShip2, times(0)).getPositions();
//        verify(mockShip2, times(0)).getLength();
//        verify(mockShip3, times(0)).getPositions();
//        verify(mockShip3, times(0)).getLength();
//        verify(mockShip4, times(0)).getPositions();
//        verify(mockShip4, times(0)).getLength();
//    }
//
//
//
//    @Test
//    void testPlaceShipsWithOneOfThemWithASizeThatIsNotExpected() {
//        // Arrange
//        Board board = new Board();
//
//        Ship mockShip1 = mock(Ship.class);
//        Ship mockShip2 = mock(Ship.class);
//        Ship mockShip3 = mock(Ship.class);
//        Ship mockShip4 = mock(Ship.class);
//        Ship mockShip5 = mock(Ship.class);
//
//
//        when(mockShip1.getPositions()).thenReturn(List.of(new Coordinates(0, 0), new Coordinates(0, 1), new Coordinates(0, 2)));
//        when(mockShip2.getPositions()).thenReturn(List.of(new Coordinates(1, 0), new Coordinates(1, 1), new Coordinates(1, 2)));
//        when(mockShip3.getPositions()).thenReturn(List.of(new Coordinates(2, 0), new Coordinates(2, 1)));
//        when(mockShip4.getPositions()).thenReturn(List.of(new Coordinates(3, 0), new Coordinates(3, 1), new Coordinates(3, 2), new Coordinates(3, 3)));
//        when(mockShip5.getPositions()).thenReturn(List.of(new Coordinates(4, 0), new Coordinates(4, 1), new Coordinates(4, 2), new Coordinates(4, 3), new Coordinates(4, 4)));
//
//        when(mockShip1.getLength()).thenReturn(3);
//        when(mockShip2.getLength()).thenReturn(2);
//        when(mockShip3.getLength()).thenReturn(2);
//        when(mockShip4.getLength()).thenReturn(4);
//        when(mockShip5.getLength()).thenReturn(5);
//
//        List<Ship> ships = List.of(mockShip1, mockShip2, mockShip3, mockShip4, mockShip5);
//
//        // Act & Assert
//        IllegalArgumentException exception = assertThrows(
//                IllegalArgumentException.class,
//                () -> board.placeShips(ships),
//                "At least one of the ship sizes does not match the required configuration."
//        );
//
//        //Assert
//        assertEquals("At least one of the ship sizes does not match the required configuration.", exception.getMessage(),
//                "Exception message does not match");
//
//        for (int i = 0; i < board.getBoardGrid().length; i++) {
//            for (int j = 0; j < board.getBoardGrid()[i].length; j++) {
//                assertEquals(CellState.WATER, board.getBoardGrid()[i][j]);
//            }
//        }
//
//        verify(mockShip1, times(0)).getPositions();
//        verify(mockShip1, times(0)).getLength();
//        verify(mockShip2, times(0)).getPositions();
//        verify(mockShip2, times(0)).getLength();
//        verify(mockShip3, times(0)).getPositions();
//        verify(mockShip3, times(0)).getLength();
//        verify(mockShip4, times(0)).getPositions();
//        verify(mockShip4, times(0)).getLength();
//    }
//
//
//
//}
