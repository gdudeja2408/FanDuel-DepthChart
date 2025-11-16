package org.example.dto;

public record AddPlayerRequest(
        String position,
        int number,
        String name,
        Integer depth
) {}