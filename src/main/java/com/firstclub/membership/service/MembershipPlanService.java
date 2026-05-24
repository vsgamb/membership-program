package com.firstclub.membership.service;

import com.firstclub.membership.catalog.MembershipCatalog;
import com.firstclub.membership.models.MembershipPlan;
import com.firstclub.membership.models.MembershipTier;

import java.util.List;

public class MembershipPlanService {

    private MembershipCatalog catalog;

    public MembershipPlanService(MembershipCatalog catalog) {
        this.catalog = catalog;
    }

    public List<MembershipPlan> listPlans() {
        return catalog.getAllPlans();
    }

    public List<MembershipTier> listTiers() {
        return catalog.getAllTiers();
    }
}
