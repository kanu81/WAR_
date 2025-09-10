package com.es.surfbi.enums;

public enum OrganizationCategory {
    EAM("EAM"),
    FSM("FSM");

    private String organizationCategory;

    OrganizationCategory(String organizationCategory) {
        this.organizationCategory = organizationCategory;
    }

    public String getOrganizationCategory() {
        return organizationCategory;
    }

    public void setOrganizationCategory(String organizationCategory) {
        this.organizationCategory = organizationCategory;
    }
}
