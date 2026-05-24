package com.firstclub.membership.dto;

import com.firstclub.membership.enums.TierName;

import javax.validation.constraints.NotNull;

public class ChangeTierRequest {

    @NotNull
    private TierName tier;

    public ChangeTierRequest() {
    }

    public TierName getTier() {
        return tier;
    }

    public void setTier(TierName tier) {
        this.tier = tier;
    }
}
