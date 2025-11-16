package org.example.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.dto.AddPlayerRequest;
import org.example.dto.GetBackupsRequest;
import org.example.dto.RemovePlayerRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class DepthChartControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper mapper;

    @BeforeEach
    void setup() {
    }

    @Test
    void testAddPlayer() throws Exception {
        AddPlayerRequest req = new AddPlayerRequest("QB", 12, "Tom Brady", 0);

        mockMvc.perform(post("/api/depth-chart/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(content().string("Player added successfully"));
    }

    @Test
    void testGetBackups() throws Exception {
        // Add players first
        mockMvc.perform(post("/api/depth-chart/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(new AddPlayerRequest("QB", 12, "Tom Brady", 0))));

        mockMvc.perform(post("/api/depth-chart/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(new AddPlayerRequest("QB", 11, "Blaine Gabbert", 1))));

        GetBackupsRequest req = new GetBackupsRequest("QB", 12,"");

        mockMvc.perform(post("/api/depth-chart/backups")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Blaine Gabbert")));
    }

    @Test
    void testRemovePlayer() throws Exception {
        // Add then remove
        mockMvc.perform(post("/api/depth-chart/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(new AddPlayerRequest("QB", 12, "Tom Brady", 0))));

        RemovePlayerRequest req = new RemovePlayerRequest("QB", 12);

        mockMvc.perform(post("/api/depth-chart/remove")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Tom Brady")));
    }

    @Test
    void testFullDepthChart() throws Exception {
        mockMvc.perform(get("/api/depth-chart/full"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }
}
