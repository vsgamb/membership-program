package com.firstclub.membership;

import com.firstclub.membership.config.MembershipCatalogConfig;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.dropwizard.Configuration;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

public class MembershipConfiguration extends Configuration {

    @Valid
    @NotNull
    @JsonProperty("membershipCatalog")
    private MembershipCatalogConfig membershipCatalog;

    public MembershipCatalogConfig getMembershipCatalog() {
        return membershipCatalog;
    }

    public void setMembershipCatalog(MembershipCatalogConfig membershipCatalog) {
        this.membershipCatalog = membershipCatalog;
    }
}
