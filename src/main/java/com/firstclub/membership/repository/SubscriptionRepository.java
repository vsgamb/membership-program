package com.firstclub.membership.repository;

import com.firstclub.membership.models.Subscription;

import java.util.Optional;
import java.util.function.Supplier;

public interface SubscriptionRepository {

    Optional<Subscription> findActiveByUserId(String userId);

    void save(Subscription subscription);

    <T> T withUserLock(String userId, Supplier<T> action);
}
