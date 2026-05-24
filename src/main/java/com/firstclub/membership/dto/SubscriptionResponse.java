package com.firstclub.membership.dto;

import com.firstclub.membership.enums.PlanType;
import com.firstclub.membership.enums.SubscriptionStatus;
import com.firstclub.membership.enums.TierName;
import com.firstclub.membership.models.Subscription;

import java.time.Instant;

public class SubscriptionResponse {

    private String id;
    private String userId;
    private String planId;
    private PlanType planType;
    private TierName tier;
    private SubscriptionStatus status;
    private Instant startDate;
    private Instant expiryDate;
    private Instant cancelledAt;

    public SubscriptionResponse() {
    }

    public SubscriptionResponse(String id, String userId, String planId, PlanType planType, TierName tier, SubscriptionStatus status, Instant startDate, Instant expiryDate, Instant cancelledAt) {
        this.id = id;
        this.userId = userId;
        this.planId = planId;
        this.planType = planType;
        this.tier = tier;
        this.status = status;
        this.startDate = startDate;
        this.expiryDate = expiryDate;
        this.cancelledAt = cancelledAt;
    }

    public static SubscriptionResponse from(Subscription subscription) {
        return new SubscriptionResponse(subscription.getId(), subscription.getUserId(), subscription.getPlanId(), subscription.getPlanType(), subscription.getTier(), subscription.getStatus(), subscription.getStartDate(), subscription.getExpiryDate(), subscription.getCancelledAt());
    }

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getPlanId() {
        return planId;
    }

    public PlanType getPlanType() {
        return planType;
    }

    public TierName getTier() {
        return tier;
    }

    public SubscriptionStatus getStatus() {
        return status;
    }

    public Instant getStartDate() {
        return startDate;
    }

    public Instant getExpiryDate() {
        return expiryDate;
    }

    public Instant getCancelledAt() {
        return cancelledAt;
    }
}
