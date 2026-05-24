package com.firstclub.membership.dto;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

public class RecordOrderRequest {

    @NotNull
    @DecimalMin(value = "0", inclusive = true, message = "orderValue must be non-negative")
    private BigDecimal orderValue;

    public RecordOrderRequest() {
    }

    public BigDecimal getOrderValue() {
        return orderValue;
    }

    public void setOrderValue(BigDecimal orderValue) {
        this.orderValue = orderValue;
    }
}
