package org.example.service;

import org.example.exception.PlayerNotFoundException;
import org.example.exception.PositionNotFoundException;
import org.example.model.Player;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class DepthChartService {

    private final Map<String, List<Player>> chart = new ConcurrentHashMap<>();

    private String normalizePosition(String position) {
        if (position == null || position.isBlank()) {
            throw new IllegalArgumentException("Position cannot be empty");
        }
        return position.trim().toUpperCase();
    }

    public void addPlayerToDepthChart(String position, Player player, Integer depthIndex) {
        position = normalizePosition(position);

        chart.compute(position, (p, players) -> {
            if (players == null) players = new ArrayList<>();

            players.remove(player); // remove existing duplicates

            if (depthIndex == null || depthIndex >= players.size()) {
                players.add(player);
            } else {
                players.add(depthIndex, player);
            }

            return players;
        });
    }

    public Player removePlayerFromDepthChart(String position, Player player) {
        position = normalizePosition(position);

        List<Player> players = chart.get(position);
        if (players == null) {
            throw new PositionNotFoundException(position);
        }

        boolean removed = players.remove(player);
        if (!removed) {
            throw new PlayerNotFoundException(player.number(), position);
        }

        return player;
    }

    public List<Player> getBackups(String position, Player player) {
        position = normalizePosition(position);

        List<Player> players = chart.get(position);
        if (players == null) return List.of();

        int index = players.indexOf(player);
        if (index == -1 || index == players.size() - 1) return List.of();

        return Collections.unmodifiableList(players.subList(index + 1, players.size()));
    }

    public Map<String, List<Player>> getFullDepthChart() {
        return chart.entrySet().stream()
                .collect(Collectors.toUnmodifiableMap(
                        Map.Entry::getKey,
                        e -> List.copyOf(e.getValue())
                ));
    }
}
