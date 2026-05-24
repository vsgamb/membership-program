package com.firstclub.membership.catalog;

import com.firstclub.membership.enums.PlanType;
import com.firstclub.membership.enums.TierName;
import com.firstclub.membership.models.MembershipPlan;
import com.firstclub.membership.models.MembershipTier;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class MembershipCatalog {

    private Map<PlanType, MembershipPlan> plansByType;
    private Map<TierName, MembershipTier> tiersByName;
    private TierName defaultTier;

    public MembershipCatalog(Map<PlanType, MembershipPlan> plansByType, Map<TierName, MembershipTier> tiersByName, TierName defaultTier) {
        this.plansByType = Map.copyOf(plansByType);
        this.tiersByName = Map.copyOf(tiersByName);
        this.defaultTier = defaultTier;
    }

    public List<MembershipPlan> getAllPlans() {
        return plansByType.values().stream()
                .sorted(Comparator.comparing(plan -> plan.getPlanType().ordinal()))
                .toList();
    }

    public Optional<MembershipPlan> getPlan(PlanType planType) {
        return Optional.ofNullable(plansByType.get(planType));
    }

    public List<MembershipTier> getAllTiers() {
        return tiersByName.values().stream()
                .sorted(Comparator.comparing(tier -> tier.getName().getRank()))
                .toList();
    }

    public Optional<MembershipTier> getTier(TierName tierName) {
        return Optional.ofNullable(tiersByName.get(tierName));
    }

    public TierName getDefaultTier() {
        return defaultTier;
    }
}
