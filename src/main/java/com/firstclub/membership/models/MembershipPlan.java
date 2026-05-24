package com.firstclub.membership.models;

import com.firstclub.membership.enums.PlanType;

import java.math.BigDecimal;

public class MembershipPlan {

    private final String id;
    private final PlanType planType;
    private final BigDecimal price;
    private final String displayName;
    private final String description;

    public MembershipPlan(String id, PlanType planType, BigDecimal price, String displayName, String description) {
        this.id = id;
        this.planType = planType;
        this.price = price;
        this.displayName = displayName;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public PlanType getPlanType() {
        return planType;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    public int getDurationDays() {
        return planType.getDurationDays();
    }
}
