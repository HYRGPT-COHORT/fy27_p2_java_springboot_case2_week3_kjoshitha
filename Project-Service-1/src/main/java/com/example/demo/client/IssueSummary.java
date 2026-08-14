package com.example.demo.client;

public record IssueSummary(
        Long id,
        String summary,
        Long projectId,
        String priority,
        String status,
        Long assigneeId
) {
}
