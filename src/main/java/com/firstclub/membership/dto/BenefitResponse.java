package com.firstclub.membership.dto;

import com.firstclub.membership.enums.BenefitType;
import com.firstclub.membership.models.Benefit;

public class BenefitResponse {

    private BenefitType type;
    private String description;
    private String value;

    public BenefitResponse() {
    }

    public BenefitResponse(BenefitType type, String description, String value) {
        this.type = type;
        this.description = description;
        this.value = value;
    }

    public static BenefitResponse from(Benefit benefit) {
        return new BenefitResponse(benefit.getType(), benefit.getDescription(), benefit.getValue());
    }

    public BenefitType getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public String getValue() {
        return value;
    }
}
