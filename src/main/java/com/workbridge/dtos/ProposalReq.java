package com.workbridge.dtos;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProposalReq(

    @NotNull(message = "Proposed amount is required")
    @DecimalMin(
        value = "0.01",
        message = "Proposed amount must be greater than zero"
    )
    BigDecimal proposedAmount,

    @NotNull(message = "Estimated days are required")
    @Min(
        value = 1,
        message = "Estimated days must be at least 1"
    )
    Integer estimatedDays,

    @Size(
        max = 2000,
        message = "Cover letter cannot exceed 2000 characters"
    )
    String coverLetter

) {}