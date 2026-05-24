package com.firstclub.membership.repository;

import com.firstclub.membership.models.UserActivityProfile;

import java.util.Optional;
import java.util.function.Supplier;

public interface UserActivityRepository {

    UserActivityProfile getOrCreate(String userId);

    Optional<UserActivityProfile> findByUserId(String userId);

    <T> T withUserLock(String userId, Supplier<T> action);
}
