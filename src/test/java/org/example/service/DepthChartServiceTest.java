package org.example.service;

import org.example.exception.PlayerNotFoundException;
import org.example.model.Player;
import org.example.model.PlayerRegistry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class DepthChartServiceTest {

    private DepthChartService service;
    private PlayerRegistry registry;

    private Player tom;
    private Player gabbert;
    private Player trask;

    @BeforeEach
    void setup() {
        registry = new PlayerRegistry();
        service = new DepthChartService();

        tom = registry.getOrCreatePlayer(12, "Tom Brady");
        gabbert = registry.getOrCreatePlayer(11, "Blaine Gabbert");
        trask = registry.getOrCreatePlayer(2, "Kyle Trask");
    }

    @Test
    void testAddPlayerToDepthChart() {
        service.addPlayerToDepthChart("QB", tom, 0);
        service.addPlayerToDepthChart("QB", gabbert, 1);

        Map<String, List<Player>> chart = service.getFullDepthChart();
        List<Player> qbList = chart.get("QB");

        assertEquals(2, qbList.size());
        assertEquals(tom, qbList.get(0));
        assertEquals(gabbert, qbList.get(1));
    }

    @Test
    void testGetBackups() {
        service.addPlayerToDepthChart("QB", tom, 0);
        service.addPlayerToDepthChart("QB", gabbert, 1);
        service.addPlayerToDepthChart("QB", trask, 2);

        List<Player> backups = service.getBackups("QB", tom);

        assertEquals(2, backups.size());
        assertEquals(gabbert, backups.get(0));
        assertEquals(trask, backups.get(1));
    }

    @Test
    void testGetBackups_NoBackups() {
        service.addPlayerToDepthChart("QB", tom, 0);

        List<Player> backups = service.getBackups("QB", tom);

        assertTrue(backups.isEmpty());
    }

    @Test
    void testRemovePlayerFromDepthChart() {
        service.addPlayerToDepthChart("QB", tom, 0);
        service.addPlayerToDepthChart("QB", gabbert, 1);

        Player removed = service.removePlayerFromDepthChart("QB", tom);

        assertEquals(tom, removed);

        List<Player> qbList = service.getFullDepthChart().get("QB");
        assertEquals(1, qbList.size());
        assertEquals(gabbert, qbList.get(0));
    }

    @Test
    void testRemovePlayer_NotFound() {
        service.addPlayerToDepthChart("QB", new Player(12, "Tom Brady"), 0);

        Player unknown = new Player(99, "Unknown");

        assertThrows(
                PlayerNotFoundException.class,
                () -> service.removePlayerFromDepthChart("QB", unknown)
        );
    }
}
