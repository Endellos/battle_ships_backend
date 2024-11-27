package be.kdg.battleships.exceptions;

public class UseCaseException extends RuntimeException {
    public UseCaseException(String message, Throwable cause) {
        super(message, cause);
    }
}
