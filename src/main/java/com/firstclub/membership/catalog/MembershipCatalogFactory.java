package com.firstclub.membership.catalog;

import com.firstclub.membership.config.BenefitConfig;
import com.firstclub.membership.config.MembershipCatalogConfig;
import com.firstclub.membership.config.PlanConfig;
import com.firstclub.membership.config.TierConfig;
import com.firstclub.membership.config.TierCriteriaConfig;
import com.firstclub.membership.enums.BenefitType;
import com.firstclub.membership.enums.PlanType;
import com.firstclub.membership.enums.TierName;
import com.firstclub.membership.exception.InvalidInputException;
import com.firstclub.membership.models.Benefit;
import com.firstclub.membership.models.MembershipPlan;
import com.firstclub.membership.models.MembershipTier;
import com.firstclub.membership.models.TierCriteria;

import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MembershipCatalogFactory {

    private MembershipCatalogFactory() {
    }

    public static MembershipCatalog fromConfig(MembershipCatalogConfig config) {
        if (config == null) {
            throw new InvalidInputException("MembershipCatalog configuration is required");
        }
        Map<TierName, MembershipTier> tiers = buildTiers(config.getTiers());
        TierName defaultTier = resolveDefaultTier(config.getDefaultTier(), tiers);
        return new MembershipCatalog(buildPlans(config.getPlans()), tiers, defaultTier);
    }

    private static TierName resolveDefaultTier(String configuredDefaultTier, Map<TierName, MembershipTier> tiers) {
        TierName defaultTier = parseTierName(configuredDefaultTier);
        if (!tiers.containsKey(defaultTier)) {
            throw new InvalidInputException("DefaultTier is not configured in tiers: " + defaultTier);
        }
        TierName lowestRankedTier = tiers.keySet().stream().min(Comparator.comparingInt(TierName::getRank)).orElseThrow();
        if (defaultTier.getRank() != lowestRankedTier.getRank()) {
            throw new InvalidInputException("DefaultTier must be the lowest-ranked tier. Configured: " + defaultTier + ", lowest: " + lowestRankedTier);
        }
        return defaultTier;
    }

    private static Map<PlanType, MembershipPlan> buildPlans(List<PlanConfig> planConfigs) {
        Map<PlanType, MembershipPlan> plans = new EnumMap<>(PlanType.class);
        for (PlanConfig planConfig : planConfigs) {
            PlanType planType = parsePlanType(planConfig.getPlanType());
            if (plans.containsKey(planType)) {
                throw new InvalidInputException("Duplicate plan configuration for planType: " + planType);
            }
            plans.put(planType, new MembershipPlan(planConfig.getId(), planType, planConfig.getPrice(), planConfig.getDisplayName(), planConfig.getDescription()));
        }
        return plans;
    }

    private static Map<TierName, MembershipTier> buildTiers(List<TierConfig> tierConfigs) {
        Map<TierName, MembershipTier> tiers = new EnumMap<>(TierName.class);
        for (TierConfig tierConfig : tierConfigs) {
            TierName tierName = parseTierName(tierConfig.getName());
            if (tiers.containsKey(tierName)) {
                throw new InvalidInputException("Duplicate tier configuration for name: " + tierName);
            }
            List<Benefit> benefits = tierConfig.getBenefits() == null
                    ? List.of()
                    : tierConfig.getBenefits().stream().map(MembershipCatalogFactory::toBenefit).toList();
            TierCriteriaConfig criteriaConfig = tierConfig.getCriteria();
            TierCriteria criteria = new TierCriteria(criteriaConfig.getMinOrderCount(), criteriaConfig.getMinMonthlyOrderValue());
            tiers.put(tierName, new MembershipTier(tierName, tierConfig.getDisplayName(), benefits, criteria, Set.copyOf(tierConfig.getAllowedCohorts())));
        }
        return tiers;
    }

    private static Benefit toBenefit(BenefitConfig benefitConfig) {
        return new Benefit(parseBenefitType(benefitConfig.getType()), benefitConfig.getDescription(), benefitConfig.getValue());
    }

    private static PlanType parsePlanType(String value) {
        try {
            return PlanType.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new InvalidInputException("Unknown planType in configuration: " + value);
        }
    }

    private static TierName parseTierName(String value) {
        try {
            return TierName.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new InvalidInputException("Unknown tier name in configuration: " + value);
        }
    }

    private static BenefitType parseBenefitType(String value) {
        try {
            return BenefitType.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new InvalidInputException("Unknown benefit type in configuration: " + value + ". Allowed values: " + allowedBenefitTypes());
        }
    }

    private static String allowedBenefitTypes() {
        Set<String> names = new HashSet<>();
        for (BenefitType type : BenefitType.values()) {
            names.add(type.name());
        }
        return String.join(", ", names);
    }
}
