package com.firstclub.membership.dto;

import javax.validation.constraints.NotBlank;

public class UpdateCohortRequest {

    @NotBlank
    private String cohort;

    public UpdateCohortRequest() {
    }

    public String getCohort() {
        return cohort;
    }

    public void setCohort(String cohort) {
        this.cohort = cohort;
    }
}
