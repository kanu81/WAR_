package com.es.surfbi.documents;

import java.util.ArrayList;
import java.util.List;

import com.es.surfbi.enums.CodeSetupType;
import com.es.surfbi.enums.LogicalPriority;
import com.es.surfbi.enums.OptionalEnum;
import com.es.surfbi.enums.WorkOrderStatus;





public class CodeSetup extends BaseDocument{

	public CodeSetupType type;
	public String value;
	public String description;
	public List<CodeSetupOptions> parameters;
	public OptionalEnum remarkRequired;
	public OptionalEnum pickupOrderRequired;
	public String sourceCode;
	public OptionalEnum autoAdjustCapacity;
	public String claimCapacityHour; // HH:mm
	public Integer claimCapacityDays; // Number of Days
	public OptionalEnum spawnNewJobOnCompletion;
	public String spawnedActivityTypeId;
	public String spawnedActivityTypeName;
	public WorkOrderStatus childWorkOrderStatus;
	public Integer daysOfExpiryFromTomorrow;
	public Integer defaultCapacityMins;
	public String manualAssignmentHour;

	public String priority;
	public LogicalPriority logicalPriority;
	public OptionalEnum specificCopyOfUDA;
	public String copyType;
	public ArrayList<String> toBeCopiedUDAs;
	public OptionalEnum copyCrew;
	public  ArrayList<String> orgIds;
	public  ArrayList<String> orgNames;
	public String category1; // Store Make for Model
	public String category2;
	public String category3;
	public String dueDateSameAsParent;
	public String parentId;
	public String parentName;
	public List<String> activityTypeIds;
	public List<String> activityTypeNames;

	public String assetInternalStatus;
	public String internalSubStatus;
	public Boolean copySurveyResponses;
    public String defaultWorkPlanId;
    public String defaultWorkPlanName;
    
	public String getValue() {
		return value;
	}
	public void setValue(String value) {
		this.value = value;
	}



}
