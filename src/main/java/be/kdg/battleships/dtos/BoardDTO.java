package be.kdg.battleships.dtos;

import be.kdg.battleships.domain.CellState;

public record BoardDTO (CellState[][] boardGrid , int size, ShipDTO[] ships){
}
