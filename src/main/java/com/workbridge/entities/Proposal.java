package com.workbridge.entities;
import java.math.BigDecimal;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "proposals",
       uniqueConstraints = @UniqueConstraint(columnNames = {"project_id", "freelancer_id"}))
@Getter
@Setter
@NoArgsConstructor
public class Proposal  extends Base{

	 @ManyToOne(optional = false)
	    @JoinColumn(name = "project_id", nullable = false)
	    private Project project;

	    @ManyToOne(fetch = FetchType.LAZY, optional = false)
	    @JoinColumn(name = "freelancer_id", nullable = false)
	    private User freelancer;

	    @Column(name = "proposed_amount", nullable = false)
	    private BigDecimal proposedAmount;

	    @Column(name = "estimated_days", nullable = false)
	    private Integer estimatedDays;

	    @Column(name = "cover_letter")
	    private String coverLetter;

	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false, length = 20)
	    private ProposalStatus status = ProposalStatus.PENDING;
}
