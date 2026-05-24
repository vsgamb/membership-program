package com.firstclub.membership.dto;

public class CohortResponse {

    private String userId;
    private String cohort;

    public CohortResponse() {
    }

    public CohortResponse(String userId, String cohort) {
        this.userId = userId;
        this.cohort = cohort;
    }

    public String getUserId() {
        return userId;
    }

    public String getCohort() {
        return cohort;
    }
}
