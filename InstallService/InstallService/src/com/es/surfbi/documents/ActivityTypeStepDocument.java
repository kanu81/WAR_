package com.es.surfbi.documents;

import java.util.List;

import com.es.surfbi.enums.OptionalEnum;



public class ActivityTypeStepDocument extends BaseDocument {

  public String activityTypeId;
  public Integer stepNumber;
  public String stepCode;
  public String description;
  public String instructions;
  public Double estimatedCompletionTime;
  public Double yield;
  public Double setupTime;
  public OptionalEnum stepRequired;
  public OptionalEnum actionTakenCodeRequired;
  public OptionalEnum issueCodeRequired;
  public OptionalEnum commentsRequired;
  public OptionalEnum meterReadingRequired;
  public OptionalEnum completionRequired;
  public OptionalEnum waterQualityRelatedRequired;
  public List<CodeSetup> assignedActionTakenCodes;
  public OptionalEnum meterValidationRequired;
  public OptionalEnum captureMeterNumberRequired;
}
