package com.firstclub.membership.dto;

import com.firstclub.membership.enums.PlanType;
import com.firstclub.membership.enums.TierName;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class SubscribeRequest {

    @NotBlank
    private String userId;

    @NotNull
    private PlanType planType;

    @NotNull
    private TierName tier;

    public SubscribeRequest() {
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public PlanType getPlanType() {
        return planType;
    }

    public void setPlanType(PlanType planType) {
        this.planType = planType;
    }

    public TierName getTier() {
        return tier;
    }

    public void setTier(TierName tier) {
        this.tier = tier;
    }
}
