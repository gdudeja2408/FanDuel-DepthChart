package org.example;

import jakarta.annotation.PostConstruct;
import org.example.model.PlayerRegistry;
import org.example.config.DepthChartDataLoader;
import org.example.service.DepthChartService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FanDuelApplication {

    private final DepthChartService service;
    private final PlayerRegistry registry;
    private final DepthChartDataLoader loader;

    public FanDuelApplication(DepthChartService service, PlayerRegistry registry, DepthChartDataLoader loader) {
        this.service = service;
        this.registry = registry;
        this.loader = loader;
    }

    public static void main(String[] args) {
        SpringApplication.run(FanDuelApplication.class, args);
    }

    @PostConstruct
    public void init() {
        loader.loadFromResource("depthchart.json", service, registry);
    }
}