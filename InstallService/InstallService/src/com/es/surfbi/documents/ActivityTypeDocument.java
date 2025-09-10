package com.es.surfbi.documents;

import java.util.ArrayList;
import java.util.List;

import com.es.surfbi.dto.CustomAttributesListDTO;
import com.es.surfbi.enums.ActivityFieldType;
import com.es.surfbi.enums.OptionalEnum;






public class ActivityTypeDocument extends BaseDocument {

  public String sourceActivityTypeId;
  public String sourceActivityTypeCode;
  public String description;
  public Double estimatedCompletionTime;
  public ActivityFieldType meterReadingRequired;
  public ActivityFieldType completionCommentsRequired;
  public ActivityFieldType incompletionCommentsRequired;
  public Boolean pickupActivity;
  public ActivityFieldType reviewRequired;
  public ActivityFieldType paymentDetailsRequired;
  public ActivityFieldType issueCodeRequired;
  public ActivityFieldType actionTakenCodeRequired;
  public ActivityFieldType commentsRequiredFlag;
  public OptionalEnum waterQualityRelatedRequired;
  public List<ActivityTypeStepDocument> steps;
  public ActivityTypeAssignmentDocument assignments;
  public OptionalEnum meterValidationRequired;
  public List<ActivityTypeAccountingCodesDocument> accountingCodesDocuments;
  public CustomAttributesListDTO customAttributesListDTO;
  public ArrayList<String> pickupActivities; // to add activities of type pickup order
  public String activityCategory;
  
  public Integer defaultExpiryDays; // Thasif - EAM - 2019.06
  public String activityClassType; // Thasif - EAM - 2019.06
}
