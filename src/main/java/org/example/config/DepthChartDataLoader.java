package org.example.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.Player;
import org.example.model.PlayerRegistry;
import org.example.service.DepthChartService;
import org.springframework.stereotype.Component;

import java.io.InputStream;

@Component
public class DepthChartDataLoader {

    private final ObjectMapper mapper = new ObjectMapper();

    public void loadFromResource(String resourceFile,
                                 DepthChartService service,
                                 PlayerRegistry registry) {

        try (InputStream is = getClass().getClassLoader().getResourceAsStream(resourceFile)) {

            JsonNode root = mapper.readTree(is);
            JsonNode positionsNode = root.get("positions");

            positionsNode.fields().forEachRemaining(entry -> {
                String position = entry.getKey();

                JsonNode playersArray = entry.getValue();
                for (int depth = 0; depth < playersArray.size(); depth++) {

                    JsonNode p = playersArray.get(depth);
                    Player player = registry.getOrCreatePlayer(
                            p.get("number").asInt(),
                            p.get("name").asText()
                    );

                    service.addPlayerToDepthChart(position, player, depth);
                }
            });

        } catch (Exception e) {
            throw new RuntimeException("Failed to load JSON depth chart", e);
        }
    }
}


