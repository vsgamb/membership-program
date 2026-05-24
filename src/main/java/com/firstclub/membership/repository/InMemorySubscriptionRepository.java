package com.firstclub.membership.repository;

import com.firstclub.membership.models.Subscription;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Supplier;

public class InMemorySubscriptionRepository implements SubscriptionRepository {

    private Map<String, Subscription> subscriptionsByUserId = new ConcurrentHashMap<>();
    private Map<String, ReentrantLock> userLocks = new ConcurrentHashMap<>();

    @Override
    public Optional<Subscription> findActiveByUserId(String userId) {
        return Optional.ofNullable(subscriptionsByUserId.get(userId));
    }

    @Override
    public void save(Subscription subscription) {
        subscriptionsByUserId.put(subscription.getUserId(), subscription);
    }

    @Override
    public <T> T withUserLock(String userId, Supplier<T> action) {
        ReentrantLock lock = userLocks.computeIfAbsent(userId, ignored -> new ReentrantLock());
        lock.lock();
        try {
            return action.get();
        } finally {
            lock.unlock();
        }
    }
}
