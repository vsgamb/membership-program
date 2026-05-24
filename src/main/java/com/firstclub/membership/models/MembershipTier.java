package com.firstclub.membership.models;

import com.firstclub.membership.enums.TierName;

import java.util.Collections;
import java.util.List;
import java.util.Set;

public class MembershipTier {

    private final TierName name;
    private final String displayName;
    private final List<Benefit> benefits;
    private final TierCriteria criteria;
    private final Set<String> allowedCohorts;

    public MembershipTier(TierName name, String displayName, List<Benefit> benefits, TierCriteria criteria, Set<String> allowedCohorts) {
        this.name = name;
        this.displayName = displayName;
        this.benefits = List.copyOf(benefits);
        this.criteria = criteria;
        this.allowedCohorts = allowedCohorts == null ? Set.of() : Set.copyOf(allowedCohorts);
    }

    public TierName getName() {
        return name;
    }

    public String getDisplayName() {
        return displayName;
    }

    public List<Benefit> getBenefits() {
        return Collections.unmodifiableList(benefits);
    }

    public TierCriteria getCriteria() {
        return criteria;
    }

    public Set<String> getAllowedCohorts() {
        return Collections.unmodifiableSet(allowedCohorts);
    }
}
