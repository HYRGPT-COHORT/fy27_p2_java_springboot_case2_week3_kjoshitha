package com.example.demo.dto;
import com.example.demo.entity.IssuePriority;
import com.example.demo.entity.IssueStatus;

import jakarta.validation.constraints.Size;

public record UpdateIssueRequest(

        @Size(max = 200, message = "Summary cannot exceed 200 characters")
        String summary,

        @Size(max = 5000, message = "Description cannot exceed 5000 characters")
        String description,

        IssuePriority priority,

        Long assigneeId,

        Long ownerId,

        IssueStatus status,

        @Size(max = 5000, message = "Comments cannot exceed 5000 characters")
        String comments
) {
}