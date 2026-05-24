package com.firstclub.membership.dto;

import com.firstclub.membership.enums.PlanType;
import com.firstclub.membership.models.MembershipPlan;

import java.math.BigDecimal;

public class PlanResponse {

    private String id;
    private PlanType planType;
    private String displayName;
    private String description;
    private BigDecimal price;
    private int durationDays;

    public PlanResponse() {
    }

    public PlanResponse(String id, PlanType planType, String displayName, String description, BigDecimal price, int durationDays) {
        this.id = id;
        this.planType = planType;
        this.displayName = displayName;
        this.description = description;
        this.price = price;
        this.durationDays = durationDays;
    }

    public static PlanResponse from(MembershipPlan plan) {
        return new PlanResponse(plan.getId(), plan.getPlanType(), plan.getDisplayName(), plan.getDescription(), plan.getPrice(), plan.getDurationDays());
    }

    public String getId() {
        return id;
    }

    public PlanType getPlanType() {
        return planType;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getDurationDays() {
        return durationDays;
    }
}
