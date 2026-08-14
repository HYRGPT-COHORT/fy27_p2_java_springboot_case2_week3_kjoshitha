package com.example.demo.dto;
import com.example.demo.entity.IssuePriority;
import com.example.demo.entity.IssueStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record IssueRequest(

        @NotBlank(message = "Summary is required")
        @Size(max = 200, message = "Summary cannot exceed 200 characters")
        String summary,

        @NotNull(message = "Project ID is required")
        Long projectId,

        @NotBlank(message = "Description is required")
        @Size(max = 5000, message = "Description cannot exceed 5000 characters")
        String description,

        @NotNull(message = "Priority is required")
        IssuePriority priority,

        Long assigneeId,

        @NotNull(message = "Owner ID is required")
        Long ownerId,

        IssueStatus status,

        @Size(max = 5000, message = "Comments cannot exceed 5000 characters")
        String comments
) {
}