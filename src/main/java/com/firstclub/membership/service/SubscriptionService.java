package com.firstclub.membership.service;

import com.firstclub.membership.catalog.MembershipCatalog;
import com.firstclub.membership.enums.PlanType;
import com.firstclub.membership.enums.SubscriptionStatus;
import com.firstclub.membership.enums.TierName;
import com.firstclub.membership.exception.ConflictException;
import com.firstclub.membership.exception.InvalidInputException;
import com.firstclub.membership.exception.ResourceNotFoundException;
import com.firstclub.membership.models.MembershipPlan;
import com.firstclub.membership.models.Subscription;
import com.firstclub.membership.repository.SubscriptionRepository;

import java.time.Instant;
import java.util.UUID;

public class SubscriptionService {

    private MembershipCatalog catalog;
    private SubscriptionRepository subscriptionRepository;
    private TierEvaluationService tierEvaluationService;

    public SubscriptionService(MembershipCatalog catalog, SubscriptionRepository subscriptionRepository, TierEvaluationService tierEvaluationService) {
        this.catalog = catalog;
        this.subscriptionRepository = subscriptionRepository;
        this.tierEvaluationService = tierEvaluationService;
    }

    public Subscription subscribe(String userId, PlanType planType, TierName requestedTier) {
        MembershipPlan plan = catalog.getPlan(planType)
                .orElseThrow(() -> new ResourceNotFoundException("Plan not found: " + planType));
        catalog.getTier(requestedTier)
                .orElseThrow(() -> new ResourceNotFoundException("Tier not found: " + requestedTier));
        checkTierEligibility(userId, requestedTier);

        return subscriptionRepository.withUserLock(userId, () -> {
            Instant now = Instant.now();
            subscriptionRepository.findActiveByUserId(userId).ifPresent(existing -> {
                existing.refreshStatus(now);
                if (existing.isActive(now)) {
                    throw new ConflictException("User already has an active subscription");
                }
            });

            Instant expiry = now.plusSeconds(plan.getDurationDays() * 24L * 60L * 60L);
            Subscription subscription = new Subscription(UUID.randomUUID().toString(), userId, plan.getId(), plan.getPlanType(), requestedTier, SubscriptionStatus.ACTIVE, now, expiry);
            subscriptionRepository.save(subscription);
            return subscription;
        });
    }

    public Subscription getCurrentMembership(String userId) {
        Instant now = Instant.now();
        Subscription subscription = subscriptionRepository.findActiveByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("No subscription found for user: " + userId));
        subscription.refreshStatus(now);
        if (!subscription.isActive(now)) {
            throw new ResourceNotFoundException("No active subscription found for user: " + userId);
        }
        return subscription;
    }

    public Subscription upgradeTier(String userId, TierName targetTier) {
        return changeTier(userId, targetTier, true);
    }

    public Subscription downgradeTier(String userId, TierName targetTier) {
        return changeTier(userId, targetTier, false);
    }

    public Subscription cancel(String userId) {
        return subscriptionRepository.withUserLock(userId, () -> {
            Instant now = Instant.now();
            Subscription subscription = getActiveSubscription(userId, now);
            subscription.cancel(now);
            subscriptionRepository.save(subscription);
            return subscription;
        });
    }

    private Subscription changeTier(String userId, TierName targetTier, boolean upgrade) {
        catalog.getTier(targetTier)
                .orElseThrow(() -> new ResourceNotFoundException("Tier not found: " + targetTier));
        if (upgrade) {
            checkTierEligibility(userId, targetTier);
        }

        return subscriptionRepository.withUserLock(userId, () -> {
            Instant now = Instant.now();
            Subscription subscription = getActiveSubscription(userId, now);
            TierName currentTier = subscription.getTier();
            if (upgrade) {
                if (!targetTier.isHigherThan(currentTier)) {
                    throw new InvalidInputException("Target tier must be higher than current tier: " + currentTier);
                }
            } else if (!targetTier.isLowerThan(currentTier)) {
                throw new InvalidInputException("Target tier must be lower than current tier: " + currentTier);
            }
            subscription.setTier(targetTier);
            subscriptionRepository.save(subscription);
            return subscription;
        });
    }

    private void checkTierEligibility(String userId, TierName requestedTier) {
        TierName eligibleTier = tierEvaluationService.evaluateEligibleTier(userId);
        if (requestedTier.isHigherThan(eligibleTier)) {
            throw new InvalidInputException("User is not eligible for tier " + requestedTier + ". Eligible tier: " + eligibleTier);
        }
    }

    private Subscription getActiveSubscription(String userId, Instant now) {
        Subscription subscription = subscriptionRepository.findActiveByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("No subscription found for user: " + userId));
        subscription.refreshStatus(now);
        if (!subscription.isActive(now)) {
            throw new InvalidInputException("Subscription is not active");
        }
        return subscription;
    }
}
