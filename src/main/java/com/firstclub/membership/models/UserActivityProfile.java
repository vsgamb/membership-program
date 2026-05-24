package com.firstclub.membership.models;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.YearMonth;
import java.time.ZoneOffset;

public class UserActivityProfile {

    private String userId;
    private int totalOrderCount;
    private BigDecimal monthlyOrderValue = BigDecimal.ZERO;
    private YearMonth trackedMonth = currentMonth();
    private String cohort = "DEFAULT";

    public UserActivityProfile(String userId) {
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }

    public int getTotalOrderCount() {
        return totalOrderCount;
    }

    public BigDecimal getMonthlyOrderValue() {
        resetMonthIfNeeded(currentMonth());
        return monthlyOrderValue;
    }

    public String getCohort() {
        return cohort;
    }

    public void recordOrder(BigDecimal orderValue, Instant when) {
        resetMonthIfNeeded(YearMonth.from(when.atZone(ZoneOffset.UTC)));
        totalOrderCount++;
        monthlyOrderValue = monthlyOrderValue.add(orderValue);
    }

    public void setCohort(String cohort) {
        this.cohort = cohort;
    }

    private void resetMonthIfNeeded(YearMonth now) {
        if (!trackedMonth.equals(now)) {
            trackedMonth = now;
            monthlyOrderValue = BigDecimal.ZERO;
        }
    }

    private static YearMonth currentMonth() {
        return YearMonth.from(Instant.now().atZone(ZoneOffset.UTC));
    }
}
