package be.kdg.battleships.events;

public record UserPerformance(boolean win, int misses, int hits, int duration) {
}
