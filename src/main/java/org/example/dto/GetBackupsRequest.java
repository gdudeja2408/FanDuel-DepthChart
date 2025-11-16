package org.example.dto;

public record GetBackupsRequest(
        String position,
        int number,
        String name
) {}