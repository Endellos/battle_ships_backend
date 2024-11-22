package be.kdg.battleships.adapters.dtos;

import be.kdg.battleships.domain.CellState;

public record BoardDTO (CellState[][] boardGrid , int size, ShipDTO[] ships){
}
