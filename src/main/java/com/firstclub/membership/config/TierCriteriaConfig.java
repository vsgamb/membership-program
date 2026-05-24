package com.firstclub.membership.config;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

public class TierCriteriaConfig {

    @NotNull
    @JsonProperty("minOrderCount")
    private Integer minOrderCount;

    @NotNull
    @JsonProperty("minMonthlyOrderValue")
    private BigDecimal minMonthlyOrderValue;

    public Integer getMinOrderCount() {
        return minOrderCount;
    }

    public void setMinOrderCount(Integer minOrderCount) {
        this.minOrderCount = minOrderCount;
    }

    public BigDecimal getMinMonthlyOrderValue() {
        return minMonthlyOrderValue;
    }

    public void setMinMonthlyOrderValue(BigDecimal minMonthlyOrderValue) {
        this.minMonthlyOrderValue = minMonthlyOrderValue;
    }
}
