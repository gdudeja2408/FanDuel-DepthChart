package org.example.exception;

public class PlayerNotFoundException extends RuntimeException {

    public PlayerNotFoundException(int number, String position) {
        super("Player #" + number + " not found at position: " + position);
    }
}
