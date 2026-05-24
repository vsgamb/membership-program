package com.firstclub.membership.dto;

import com.firstclub.membership.enums.TierName;

import java.math.BigDecimal;

public class TierEvaluationResponse {

    private String userId;
    private int totalOrderCount;
    private BigDecimal monthlyOrderValue;
    private String cohort;
    private TierName eligibleTier;

    public TierEvaluationResponse() {
    }

    public TierEvaluationResponse(String userId, int totalOrderCount, BigDecimal monthlyOrderValue, String cohort, TierName eligibleTier) {
        this.userId = userId;
        this.totalOrderCount = totalOrderCount;
        this.monthlyOrderValue = monthlyOrderValue;
        this.cohort = cohort;
        this.eligibleTier = eligibleTier;
    }

    public String getUserId() {
        return userId;
    }

    public int getTotalOrderCount() {
        return totalOrderCount;
    }

    public BigDecimal getMonthlyOrderValue() {
        return monthlyOrderValue;
    }

    public String getCohort() {
        return cohort;
    }

    public TierName getEligibleTier() {
        return eligibleTier;
    }
}
