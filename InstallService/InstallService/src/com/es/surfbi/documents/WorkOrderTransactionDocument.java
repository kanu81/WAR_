package com.es.surfbi.documents;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;





import com.es.surfbi.dto.CustomAttributeDTO;
import com.es.surfbi.dto.ReadingData;
import com.es.surfbi.enums.OptionalEnum;
import com.es.surfbi.enums.ProjectType;
import com.es.surfbi.enums.WorkOrderTransactionType;


public class WorkOrderTransactionDocument extends BaseDocument {

	  public String workOrderId;
	  public String workOrderDescription;
	  public WorkOrderTransactionType transactionType;
	  public ArrayList<String> resourceNames;
	  public String transactionDate;
	  public String activityTypeId;
	  public String activityTypeStepId;
	  public String completeStatus;
	  public String actionTakenCode1;
	  public String actionTakenCode2;
	  public String completionReasons;
	  public String incompletionReasons;
	  public OptionalEnum stepRelatedTransaction;
	  public String remarks;
	  public String cancellationReasons;
	  public OptionalEnum reviewRequired;
	  public String reviewRequiredByName;
	  public String issueCode1;
	  public String issueCode2;
	  public OptionalEnum waterQualityRelated;
	  public String crewId;
	  public String resourceId;
	  public Double actualHours;
	  public Double standardHours;
	  public String laborReasonCode;
	  public Long startingMileage;
	  public Long endingMileage;
	  public String activityStartDate;
	  public String activityEndDate;
	  public String assemblyItemId;
	  public String itemId;
	  public String vehicleId;
	  public Double quantityUsed;
	  public Double standardQuantity;
	  public String primaryUOM;
	  public String itemSerialNumber;
	  public String materialReasonCode;
	  public String expenseCode;
	  public Double expenseAmount;
	  public String currency;
	  public String servicePointId;
	  public LocationDocument crewLocation;
	  public String meterReading;
	  public OptionalEnum emergencyAcknowledgement;
	  public ItemDocument itemDetails;
	  public String meterNumber;
	  public OptionalEnum unableToReadMeter;
	  public List<CustomAttributeDTO> customAttributes;
	  public List<ReadingData> multipleMeterReading;
	  public List<String> coAssignedCrewId;
	  private Map<String, String> multipleMeterReadingMap;
	  private Map<String, String> customAttributeValuesMap;
	  public OptionalEnum overrideMeterRead;
	  public Boolean isBillable;
	  
	  public String departmentId;
	  public String account;
	  public String project;
	  public String activity;
	  public ProjectType projectType;
	  public String itemName;
	  public String quantityUOM;
	  public String opName;
	  public String percentComplete;
	  public String crewName;
	  public String orgId;
	  public String UPC;
	  public String transactionDateTime;
	public String customerSignatureURL;
	 public String endDate;
	  public String endResourceTime;
	  public String startDate;
	  public String startResourceTime;
	public Map<String, String> surveyResponses;
	public Map<String, String> getCustomAttributeValuesMap() {
		return customAttributeValuesMap;
	}
	
	public String getCustomAttributeValue(String attributeName) {
		if(customAttributeValuesMap == null){
			this.customAttributeValuesMap = new HashMap<String, String>();
			if(customAttributes != null){
				for(CustomAttributeDTO customAttr : customAttributes){
					this.customAttributeValuesMap.put(customAttr.attributeName, customAttr.attributeValue);
				}
			}else{
				return null;
			}
		}
		return this.customAttributeValuesMap.get(attributeName);
	}
	public void setCustomAttributeValuesMap(Map<String, String> customAttributeValuesMap) {
		this.customAttributeValuesMap = customAttributeValuesMap;
	}

	public Map<String, String> getMultipleMeterReadingMap() {
		return multipleMeterReadingMap;
	}
	
	public String getMultipleMeterReadingMap(String key) {
		if(multipleMeterReadingMap == null){
			this.multipleMeterReadingMap = new HashMap<String, String>();
			if(multipleMeterReading != null){
				for(ReadingData readData : multipleMeterReading){
					this.multipleMeterReadingMap.put(readData.rowNumber, readData.meterReading);
				}
			}else{
				return null;
			}
		}
		return this.multipleMeterReadingMap.get(key);
	}

	public void setMultipleMeterReadingMap(Map<String, String> multipleMeterReadingMap) {
		this.multipleMeterReadingMap = multipleMeterReadingMap;
	}

}
