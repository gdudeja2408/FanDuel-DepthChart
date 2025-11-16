package org.example.model;

import java.util.Objects;

/**
 * Player number uniquely identifies the player within a team.
 */
public record Player(int number, String name) {

    public Player {
        if (number <= 0) throw new IllegalArgumentException("Player number must be positive.");
        Objects.requireNonNull(name, "Player name cannot be null");
        if (name.isBlank()) throw new IllegalArgumentException("Player name cannot be blank");
    }

    @Override
    public String toString() {
        return "#" + number + " – " + name;
    }
}