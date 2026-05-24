package com.firstclub.membership.resources;

import com.firstclub.membership.dto.CohortResponse;
import com.firstclub.membership.dto.OrderActivityResponse;
import com.firstclub.membership.dto.RecordOrderRequest;
import com.firstclub.membership.dto.TierEvaluationResponse;
import com.firstclub.membership.dto.UpdateCohortRequest;
import com.firstclub.membership.service.TierEvaluationService;
import com.firstclub.membership.service.UserActivityService;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserActivityResource {

    private UserActivityService userActivityService;
    private TierEvaluationService tierEvaluationService;

    public UserActivityResource(UserActivityService userActivityService, TierEvaluationService tierEvaluationService) {
        this.userActivityService = userActivityService;
        this.tierEvaluationService = tierEvaluationService;
    }

    @POST
    @Path("/{userId}/orders")
    public OrderActivityResponse recordOrder(@PathParam("userId") @NotBlank String userId, @Valid RecordOrderRequest request) {
        return userActivityService.recordOrder(userId, request.getOrderValue());
    }

    @PUT
    @Path("/{userId}/cohort")
    public CohortResponse updateCohort(@PathParam("userId") @NotBlank String userId, @Valid UpdateCohortRequest request) {
        return userActivityService.updateCohort(userId, request.getCohort());
    }

    @GET
    @Path("/{userId}/tier-evaluation")
    public TierEvaluationResponse evaluateTier(@PathParam("userId") @NotBlank String userId) {
        return tierEvaluationService.evaluateWithDetails(userId);
    }
}
