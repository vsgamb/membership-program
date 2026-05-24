package com.firstclub.membership.models;

import com.firstclub.membership.enums.PlanType;
import com.firstclub.membership.enums.SubscriptionStatus;
import com.firstclub.membership.enums.TierName;

import java.time.Instant;

public class Subscription {

    private final String id;
    private final String userId;
    private final String planId;
    private final PlanType planType;
    private TierName tier;
    private SubscriptionStatus status;
    private final Instant startDate;
    private Instant expiryDate;
    private Instant cancelledAt;

    public Subscription(String id, String userId, String planId, PlanType planType, TierName tier, SubscriptionStatus status, Instant startDate, Instant expiryDate) {
        this.id = id;
        this.userId = userId;
        this.planId = planId;
        this.planType = planType;
        this.tier = tier;
        this.status = status;
        this.startDate = startDate;
        this.expiryDate = expiryDate;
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

    public void setTier(TierName tier) {
        this.tier = tier;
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

    public boolean isActive(Instant now) {
        refreshStatus(now);
        return status == SubscriptionStatus.ACTIVE;
    }

    public void cancel(Instant now) {
        refreshStatus(now);
        if (status == SubscriptionStatus.CANCELLED) {
            return;
        }
        this.status = SubscriptionStatus.CANCELLED;
        this.cancelledAt = now;
    }

    public void refreshStatus(Instant now) {
        if (status == SubscriptionStatus.CANCELLED) {
            return;
        }
        if (now.isAfter(expiryDate)) {
            status = SubscriptionStatus.EXPIRED;
        }
    }
}
