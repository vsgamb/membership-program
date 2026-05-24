package com.firstclub.membership.tier;

import com.firstclub.membership.catalog.MembershipCatalog;
import com.firstclub.membership.enums.TierName;
import com.firstclub.membership.models.MembershipTier;
import com.firstclub.membership.models.UserActivityProfile;

import java.util.Comparator;

public class TierEvaluator {

    private MembershipCatalog catalog;

    public TierEvaluator(MembershipCatalog catalog) {
        this.catalog = catalog;
    }

    public TierName resolveEligibleTier(UserActivityProfile profile) {
        return catalog.getAllTiers().stream()
                .filter(tier -> matches(profile, tier))
                .map(MembershipTier::getName)
                .max(Comparator.comparingInt(TierName::getRank))
                .orElse(catalog.getDefaultTier());
    }

    private boolean matches(UserActivityProfile profile, MembershipTier tier) {
        if (profile.getTotalOrderCount() < tier.getCriteria().getMinOrderCount()) {
            return false;
        }
        if (profile.getMonthlyOrderValue().compareTo(tier.getCriteria().getMinMonthlyOrderValue()) < 0) {
            return false;
        }
        return tier.getAllowedCohorts().contains(profile.getCohort());
    }
}
