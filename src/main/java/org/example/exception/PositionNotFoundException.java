package org.example.exception;

public class PositionNotFoundException extends RuntimeException {

    public PositionNotFoundException(String position) {
        super("Position not found in depth chart: " + position);
    }
}
