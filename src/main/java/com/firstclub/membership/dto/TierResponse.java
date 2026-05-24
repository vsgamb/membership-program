package com.firstclub.membership.dto;

import com.firstclub.membership.enums.TierName;
import com.firstclub.membership.models.MembershipTier;

import java.math.BigDecimal;
import java.util.List;

public class TierResponse {

    private TierName name;
    private String displayName;
    private List<BenefitResponse> benefits;
    private int minOrderCount;
    private BigDecimal minMonthlyOrderValue;
    private java.util.Set<String> allowedCohorts;

    public TierResponse() {
    }

    public TierResponse(TierName name, String displayName, List<BenefitResponse> benefits, int minOrderCount, BigDecimal minMonthlyOrderValue, java.util.Set<String> allowedCohorts) {
        this.name = name;
        this.displayName = displayName;
        this.benefits = benefits;
        this.minOrderCount = minOrderCount;
        this.minMonthlyOrderValue = minMonthlyOrderValue;
        this.allowedCohorts = allowedCohorts;
    }

    public static TierResponse from(MembershipTier tier) {
        List<BenefitResponse> benefits = tier.getBenefits().stream().map(BenefitResponse::from).toList();
        return new TierResponse(tier.getName(), tier.getDisplayName(), benefits, tier.getCriteria().getMinOrderCount(), tier.getCriteria().getMinMonthlyOrderValue(), tier.getAllowedCohorts());
    }

    public TierName getName() {
        return name;
    }

    public String getDisplayName() {
        return displayName;
    }

    public List<BenefitResponse> getBenefits() {
        return benefits;
    }

    public int getMinOrderCount() {
        return minOrderCount;
    }

    public BigDecimal getMinMonthlyOrderValue() {
        return minMonthlyOrderValue;
    }

    public java.util.Set<String> getAllowedCohorts() {
        return allowedCohorts;
    }
}
