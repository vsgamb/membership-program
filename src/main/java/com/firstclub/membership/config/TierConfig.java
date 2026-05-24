package com.firstclub.membership.config;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

public class TierConfig {

    @NotBlank
    @JsonProperty("name")
    private String name;

    @NotBlank
    @JsonProperty("displayName")
    private String displayName;

    @Valid
    @JsonProperty("benefits")
    private List<BenefitConfig> benefits;

    @Valid
    @NotNull
    @JsonProperty("criteria")
    private TierCriteriaConfig criteria;

    @NotEmpty
    @JsonProperty("allowedCohorts")
    private List<String> allowedCohorts;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public List<BenefitConfig> getBenefits() {
        return benefits;
    }

    public void setBenefits(List<BenefitConfig> benefits) {
        this.benefits = benefits;
    }

    public TierCriteriaConfig getCriteria() {
        return criteria;
    }

    public void setCriteria(TierCriteriaConfig criteria) {
        this.criteria = criteria;
    }

    public List<String> getAllowedCohorts() {
        return allowedCohorts;
    }

    public void setAllowedCohorts(List<String> allowedCohorts) {
        this.allowedCohorts = allowedCohorts;
    }
}
