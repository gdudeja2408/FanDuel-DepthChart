package org.example.model;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class PlayerRegistry {

    private final Map<Integer, Player> registry = new ConcurrentHashMap<>();

    private String normalizeName(String name) {
        return name == null ? null : name.trim().replaceAll("\\s+", " ");
    }

    public Player getOrCreatePlayer(int number, String name) {
        return registry.computeIfAbsent(number,
                n -> new Player(n, normalizeName(name))
        );
    }

    public Player get(int number) {
        return registry.get(number);
    }

    public Player findByName(String name) {
        if (name == null || name.isBlank()) return null;

        String normalized = normalizeName(name);

        return registry.values().stream()
                .filter(p -> p.name() != null && p.name().equalsIgnoreCase(normalized))
                .findFirst()
                .orElse(null);
    }
}
