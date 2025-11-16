package org.example.dto;

import org.example.model.Player;

import java.util.List;
import java.util.Map;

public record DepthChartResponse(
        Map<String, List<Player>> positions
) {}
