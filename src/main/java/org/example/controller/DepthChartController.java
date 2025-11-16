package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.example.dto.*;
import org.example.exception.PlayerNotFoundException;
import org.example.model.Player;
import org.example.model.PlayerRegistry;
import org.example.service.DepthChartService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/depth-chart")
@Tag(name = "Depth Chart API", description = "Manage NFL Depth Charts")
public class DepthChartController {

    private final DepthChartService service;
    private final PlayerRegistry registry;

    public DepthChartController(DepthChartService service, PlayerRegistry registry) {
        this.service = service;
        this.registry = registry;
    }

    private String normalizePosition(String pos) {
        if (pos == null || pos.isBlank()) {
            throw new IllegalArgumentException("Position cannot be empty");
        }
        return pos.trim().toUpperCase();
    }

    private void validateNumber(Integer number) {
        if (number == null || number <= 0) {
            throw new IllegalArgumentException("Player number must be valid");
        }
    }

    private Player findPlayer(Integer number, String name, String position) {

        Player p = null;

        if (number != null && number > 0) {
            p = registry.get(number);
        }

        if (p == null && name != null && !name.isBlank()) {
            p = registry.findByName(name.trim());
        }

        if (p == null) {
            throw new PlayerNotFoundException(number != null ? number : -1, position);
        }

        return p;
    }

    // ----------------------------- ENDPOINTS -----------------------------

    @Operation(summary = "Add a player to the depth chart")
    @PostMapping("/add")
    public ResponseEntity<String> addPlayer(@RequestBody AddPlayerRequest req) {

        String position = normalizePosition(req.position());
        validateNumber(req.number());

        Player player = registry.getOrCreatePlayer(req.number(), req.name());

        service.addPlayerToDepthChart(position, player, req.depth());

        return ResponseEntity.ok("Player added successfully");
    }

    @Operation(summary = "Remove a player from the depth chart")
    @PostMapping("/remove")
    public ResponseEntity<PlayerResponse> remove(@RequestBody RemovePlayerRequest req) {

        String position = normalizePosition(req.position());
        validateNumber(req.number());

        Player player = findPlayer(req.number(), null, position);

        Player removed = service.removePlayerFromDepthChart(position, player);

        return ResponseEntity.ok(new PlayerResponse(removed.number(), removed.name()));
    }

    @Operation(summary = "Get backups for a player in a position")
    @PostMapping("/backups")
    public ResponseEntity<String> backups(@RequestBody GetBackupsRequest req) {

        String position = normalizePosition(req.position());

        Player player = findPlayer(req.number(), req.name(), position);

        List<Player> backups = service.getBackups(position, player);

        if (backups.isEmpty()) {
            return ResponseEntity.ok("<NO LIST>");
        }

        String result = backups.stream()
                .map(p -> "#" + p.number() + " – " + p.name())
                .collect(Collectors.joining("\n"));

        return ResponseEntity.ok(result);
    }

    @Operation(summary = "Get full depth chart for all positions")
    @GetMapping("/full")
    public ResponseEntity<DepthChartResponse> full() {
        return ResponseEntity.ok(new DepthChartResponse(service.getFullDepthChart()));
    }
}
