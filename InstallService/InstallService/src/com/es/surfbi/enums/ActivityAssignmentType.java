package com.es.surfbi.enums;

public enum ActivityAssignmentType {

  ROLE("Roles"), VEHICLE("Vehicles"), TOOL("Tools"), SUPPRESSION("Suppression");

  private String mName;

  private ActivityAssignmentType(String name) {
    this.mName = name;
  }

  public String getName() {
    return this.mName;
  }

  public String toString() {
    return this.mName;
  }
}
