package com.es.surfbi.enums;

public enum StatusCode {

  SUCCESS("Success"), SOFT_ERROR("Soft Error"), FATAL_ERROR("Fatal Error"),

  DATABASE_ERROR("Database Error"), DATABASE_NAME_ERROR(
          "Invalid database name"), DATABASE_HOST_ERROR("Database Host Error"),

  DOCUMENT_ERROR("Document Error"), DOCUMENT_QUERY_ERROR(
          "Document Search Error"), DUPLICATE_DOCUMENT_ERROR(
          "Duplicate Document"), DOCUMENT_CREATE_ERROR(
          "Create Document Failure"), DOCUMENT_DELETE_ERROR(
          "Delete Document Failure"), DOCUMENT_UPDATE_ERROR(
          "Update Document Failure"),

  JSON_ERROR("Json Error"), OBJECT_JSON_CONVERSION_ERROR(
          "Object to Json conversion Error"), JSON_OBJECT_CONVERSION_ERROR(
          "Json to Object conversion Error"),

  MISSING_MANDATORY_PARAMETER("Missing mandatory parameter"), INVALID_VALUE(
          "Invalid value"), NULL_VALUE("Null value"),

  SYSTEM_ERROR("System Error"), UNKNOWN_ENTITY("Unknown entity"),
  INVALID_OPERATION("Invalid operation"), FOREIGN_KEY_ERROR("Foreign key " +
          "validation error");

  private final String mName;

  private StatusCode(String name) {
    this.mName = name;
  }

  public String getName() {
    return this.mName;
  }

  public String toString() {
    return this.mName;
  }
}
