package com.example.demo.dto;

import java.time.LocalDate;

import com.example.demo.entity.Project;

public record ProjectResponse(
        Long id,
        String projectName,
        Long ownerId,
        LocalDate startDate,
        LocalDate endDate
) {
    public static ProjectResponse from(Project project) {
        return new ProjectResponse(
                project.getId(),
                project.getProjectName(),
                project.getOwnerId(),
                project.getStartDate(),
                project.getEndDate()
        );
    }
}