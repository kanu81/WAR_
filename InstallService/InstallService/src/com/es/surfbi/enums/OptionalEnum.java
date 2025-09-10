package com.es.surfbi.enums;

public enum OptionalEnum {
  YES("Yes"), NO("No"), NA("NA"), Y("Yes"), N("No"), Yes("Yes"), No("No");
  private String mName;

  private OptionalEnum(String name) {
    this.mName = name;
  }

  public String getName() {
    return this.mName;
  }

  public String toString() {
    return this.mName;
  }
}
