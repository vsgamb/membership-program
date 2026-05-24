package com.firstclub.membership.repository;

import com.firstclub.membership.models.UserActivityProfile;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Supplier;

public class InMemoryUserActivityRepository implements UserActivityRepository {

    private Map<String, UserActivityProfile> profiles = new ConcurrentHashMap<>();
    private Map<String, ReentrantLock> userLocks = new ConcurrentHashMap<>();

    @Override
    public UserActivityProfile getOrCreate(String userId) {
        return profiles.computeIfAbsent(userId, UserActivityProfile::new);
    }

    @Override
    public Optional<UserActivityProfile> findByUserId(String userId) {
        return Optional.ofNullable(profiles.get(userId));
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
