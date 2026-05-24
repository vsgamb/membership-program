package com.firstclub.membership.models;

import java.math.BigDecimal;

public class TierCriteria {

    private final int minOrderCount;
    private final BigDecimal minMonthlyOrderValue;

    public TierCriteria(int minOrderCount, BigDecimal minMonthlyOrderValue) {
        this.minOrderCount = minOrderCount;
        this.minMonthlyOrderValue = minMonthlyOrderValue;
    }

    public int getMinOrderCount() {
        return minOrderCount;
    }

    public BigDecimal getMinMonthlyOrderValue() {
        return minMonthlyOrderValue;
    }
}
