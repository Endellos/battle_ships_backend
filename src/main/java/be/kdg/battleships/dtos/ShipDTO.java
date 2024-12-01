package be.kdg.battleships.dtos;

import be.kdg.battleships.domain.Coordinate;

import java.util.List;

public record ShipDTO(int length, List<Coordinate> positions) {
}
