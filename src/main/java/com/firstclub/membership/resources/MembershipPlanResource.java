package com.firstclub.membership.resources;

import com.firstclub.membership.dto.PlanResponse;
import com.firstclub.membership.service.MembershipPlanService;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import java.util.List;

@Path("/plans")
@Produces(MediaType.APPLICATION_JSON)
public class MembershipPlanResource {

    private MembershipPlanService planService;

    public MembershipPlanResource(MembershipPlanService planService) {
        this.planService = planService;
    }

    @GET
    public List<PlanResponse> listPlans() {
        return planService.listPlans().stream().map(PlanResponse::from).toList();
    }
}
