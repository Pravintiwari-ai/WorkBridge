package com.workbridge.dtos;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
public record FreelancerProfileReq(
		@NotBlank(message = "Skills are required")
	    @Size(max = 500, message = "Skills cannot exceed 500 characters")
	    String skills,

	    @Min(value = 0, message = "Experience cannot be negative")
	    Integer experienceYears,

	    @Size(max = 2000, message = "Bio cannot exceed 2000 characters")
	    String bio,

	    @Size(max = 255, message = "Portfolio URL cannot exceed 255 characters")
	    String portfolioUrl
		) {

}
