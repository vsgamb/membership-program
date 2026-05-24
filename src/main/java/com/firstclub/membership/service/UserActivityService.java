package com.firstclub.membership.service;

import com.firstclub.membership.dto.CohortResponse;
import com.firstclub.membership.dto.OrderActivityResponse;
import com.firstclub.membership.repository.UserActivityRepository;

import java.math.BigDecimal;
import java.time.Instant;

public class UserActivityService {

    private UserActivityRepository userActivityRepository;

    public UserActivityService(UserActivityRepository userActivityRepository) {
        this.userActivityRepository = userActivityRepository;
    }

    public OrderActivityResponse recordOrder(String userId, BigDecimal orderValue) {
        return userActivityRepository.withUserLock(userId, () -> {
            var profile = userActivityRepository.getOrCreate(userId);
            profile.recordOrder(orderValue, Instant.now());
            return OrderActivityResponse.from(profile);
        });
    }

    public CohortResponse updateCohort(String userId, String cohort) {
        return userActivityRepository.withUserLock(userId, () -> {
            var profile = userActivityRepository.getOrCreate(userId);
            profile.setCohort(cohort);
            return new CohortResponse(profile.getUserId(), profile.getCohort());
        });
    }
}
