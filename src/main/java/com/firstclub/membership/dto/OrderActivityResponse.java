package com.firstclub.membership.dto;

import com.firstclub.membership.models.UserActivityProfile;

import java.math.BigDecimal;

public class OrderActivityResponse {

    private String userId;
    private int totalOrderCount;
    private BigDecimal monthlyOrderValue;
    private String cohort;

    public OrderActivityResponse() {
    }

    public OrderActivityResponse(String userId, int totalOrderCount, BigDecimal monthlyOrderValue, String cohort) {
        this.userId = userId;
        this.totalOrderCount = totalOrderCount;
        this.monthlyOrderValue = monthlyOrderValue;
        this.cohort = cohort;
    }

    public static OrderActivityResponse from(UserActivityProfile profile) {
        return new OrderActivityResponse(profile.getUserId(), profile.getTotalOrderCount(), profile.getMonthlyOrderValue(), profile.getCohort());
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
}
