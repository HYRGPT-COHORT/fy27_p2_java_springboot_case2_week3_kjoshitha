package com.example.demo.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;

public record ProjectRequest(
        @NotBlank
        @Size(max = 150)
        String projectName,

        @NotNull
        Long ownerId,

        @NotNull
        LocalDate startDate,

        @NotNull
        LocalDate endDate
) {
}