package com.es.surfbi.documents;

import java.util.List;

import com.es.surfbi.enums.ActivityAssignmentType;


public class ActivityTypeAssignmentDocument extends BaseDocument {


  public String activityTypeId;
  public ActivityAssignmentType assignmentType;
  public String assignmentId;
  //public List<Role> roles;
  public List<ItemDocument> tools;
  public List<CodeSetup> actionTakenCodes;
  public List<CodeSetup> completionComments;
  public List<CodeSetup> incompletionComments;
  public List<CodeSetup> validRemarks;
  public List<CodeSetup> issueCodes;
  public List<ActivityTypeAccountingCodesDocument> accountingCodes;

}
