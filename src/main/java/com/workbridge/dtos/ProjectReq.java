package com.workbridge.dtos;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProjectReq(

    @NotBlank(message = "Project title is required")
    @Size(max = 150, message = "Title cannot exceed 150 characters")
    String title,

    @NotBlank(message = "Project description is required")
    String description,

    @NotNull(message = "Budget is required")
    @DecimalMin(value = "0.01", message = "Budget must be greater than zero")
    BigDecimal budget

) {}