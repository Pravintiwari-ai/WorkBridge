
package com.workbridge.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.workbridge.entities.ProposalStatus;



public record ProposalResp(

    Long id,
    Long projectId,
    String projectTitle,
    Long freelancerId,
    String freelancerName,
    BigDecimal proposedAmount,
    Integer estimatedDays,
    String coverLetter,
    ProposalStatus status,
    LocalDateTime createdAt

) {}
