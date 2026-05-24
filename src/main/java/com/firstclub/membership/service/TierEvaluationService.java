package com.firstclub.membership.service;

import com.firstclub.membership.dto.TierEvaluationResponse;
import com.firstclub.membership.enums.TierName;
import com.firstclub.membership.exception.ResourceNotFoundException;
import com.firstclub.membership.repository.UserActivityRepository;
import com.firstclub.membership.tier.TierEvaluator;

public class TierEvaluationService {

    private TierEvaluator tierEvaluator;
    private UserActivityRepository userActivityRepository;

    public TierEvaluationService(TierEvaluator tierEvaluator, UserActivityRepository userActivityRepository) {
        this.tierEvaluator = tierEvaluator;
        this.userActivityRepository = userActivityRepository;
    }

    public TierName evaluateEligibleTier(String userId) {
        return userActivityRepository.withUserLock(userId, () -> {
            var profile = userActivityRepository.getOrCreate(userId);
            return tierEvaluator.resolveEligibleTier(profile);
        });
    }

    public TierEvaluationResponse evaluateWithDetails(String userId) {
        return userActivityRepository.withUserLock(userId, () -> {
            var profile = userActivityRepository.findByUserId(userId)
                    .orElseThrow(() -> new ResourceNotFoundException("No activity profile found for user: " + userId));
            TierName eligibleTier = tierEvaluator.resolveEligibleTier(profile);
            return new TierEvaluationResponse(userId, profile.getTotalOrderCount(), profile.getMonthlyOrderValue(), profile.getCohort(), eligibleTier);
        });
    }
}
