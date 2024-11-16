package be.kdg.battleships.domain;

import java.util.List;

public class Ship {
    private int length;

    private List<Coordinates> positions;

    private boolean isSunk;

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public List<Coordinates> getPositions() {
        return positions;
    }

    public void setPositions(List<Coordinates> positions) {
        this.positions = positions;
    }

    public boolean isSunk() {
        return isSunk;
    }

    public void setIsSunk(boolean sunk) {
        isSunk = sunk;
    }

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



    public Ship(int length, List<Coordinates> positions) {
        try {
            if (!isValid(positions, length)) {
                throw new IllegalArgumentException("Invalid ship placement");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        this.length = length;
        this.positions = positions;
    }
}
