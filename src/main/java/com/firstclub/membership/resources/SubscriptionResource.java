package com.firstclub.membership.resources;

import com.firstclub.membership.dto.ChangeTierRequest;
import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.dto.SubscriptionResponse;
import com.firstclub.membership.service.SubscriptionService;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/subscriptions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SubscriptionResource {

    private SubscriptionService subscriptionService;

    public SubscriptionResource(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @POST
    public SubscriptionResponse subscribe(@Valid SubscribeRequest request) {
        return SubscriptionResponse.from(subscriptionService.subscribe(request.getUserId(), request.getPlanType(), request.getTier()));
    }

    @GET
    @Path("/{userId}")
    public SubscriptionResponse getMembership(@PathParam("userId") @NotBlank String userId) {
        return SubscriptionResponse.from(subscriptionService.getCurrentMembership(userId));
    }

    @PUT
    @Path("/{userId}/upgrade")
    public SubscriptionResponse upgrade(@PathParam("userId") @NotBlank String userId, @Valid ChangeTierRequest request) {
        return SubscriptionResponse.from(subscriptionService.upgradeTier(userId, request.getTier()));
    }

    @PUT
    @Path("/{userId}/downgrade")
    public SubscriptionResponse downgrade(@PathParam("userId") @NotBlank String userId, @Valid ChangeTierRequest request) {
        return SubscriptionResponse.from(subscriptionService.downgradeTier(userId, request.getTier()));
    }

    @DELETE
    @Path("/{userId}")
    public SubscriptionResponse cancel(@PathParam("userId") @NotBlank String userId) {
        return SubscriptionResponse.from(subscriptionService.cancel(userId));
    }
}
