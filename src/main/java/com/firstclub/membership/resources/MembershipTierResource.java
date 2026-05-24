package com.firstclub.membership.resources;

import com.firstclub.membership.dto.TierResponse;
import com.firstclub.membership.service.MembershipPlanService;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import java.util.List;

@Path("/tiers")
@Produces(MediaType.APPLICATION_JSON)
public class MembershipTierResource {

    private MembershipPlanService planService;

    public MembershipTierResource(MembershipPlanService planService) {
        this.planService = planService;
    }

    @GET
    public List<TierResponse> listTiers() {
        return planService.listTiers().stream().map(TierResponse::from).toList();
    }
}
