package com.firstclub.membership.config;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

public class MembershipCatalogConfig {

    @Valid
    @NotEmpty
    @JsonProperty("plans")
    private List<PlanConfig> plans;

    @Valid
    @NotEmpty
    @JsonProperty("tiers")
    private List<TierConfig> tiers;

    @NotBlank
    @JsonProperty("defaultTier")
    private String defaultTier;

    public List<PlanConfig> getPlans() {
        return plans;
    }

    public void setPlans(List<PlanConfig> plans) {
        this.plans = plans;
    }

    public List<TierConfig> getTiers() {
        return tiers;
    }

    public void setTiers(List<TierConfig> tiers) {
        this.tiers = tiers;
    }

    public String getDefaultTier() {
        return defaultTier;
    }

    public void setDefaultTier(String defaultTier) {
        this.defaultTier = defaultTier;
    }
}
