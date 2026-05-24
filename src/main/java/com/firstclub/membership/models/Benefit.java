package com.firstclub.membership.models;

import com.firstclub.membership.enums.BenefitType;

public class Benefit {

    private final BenefitType type;
    private final String description;
    private final String value;

    public Benefit(BenefitType type, String description, String value) {
        this.type = type;
        this.description = description;
        this.value = value;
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
