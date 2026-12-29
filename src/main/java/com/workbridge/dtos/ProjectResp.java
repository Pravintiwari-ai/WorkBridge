
package com.workbridge.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.workbridge.entities.ProjectStatus;

public record ProjectResp(
    Long id,
    String title,
    String description,
    BigDecimal budget,
    ProjectStatus status,
    String clientName,
    LocalDateTime createdAt
) {}
