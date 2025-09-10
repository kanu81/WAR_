package com.es.surfbi.documents;

public class OrganizationDocument extends BaseDocument{
	public String levelCode;
	  public String orgName;
	  public String orgCode;
	  //public OrganizationType orgType;
	  //public TimeTemplate logicalDayStartTime;
	  public Integer departmentId;
	  public String orgSourceCode;
	  public Double taxPercent;
	  public Double markupPercent;
	  public String currencyCode;
	  public String currencySymbol;
	  public String defaultMaterialAccount;
	  public String defaultResourceAccount;
	  public String defaultOverheadAccount;
	  public String defaultJobCostAccount;
	  public String defaultMiscellaneousAccount;
	  public String defaultInventoryAdjustmentAccount;
	  public String defaultReceivedNotInvoicedAccount;
	  public String defaultSubInventoryId;
	  public String location;
	  public String locationId;
	  public String contactId;
	  public String contactName;
	  public Double collectionThresholdLimit;
	  public Boolean enableGeoFencing;
	  public Double geoFencingLimit;
	  public Integer daystoGenerateWOs;
	  public Integer daystoGeneratePOs;
	  public Integer appointmentSlotDurationInMins;
	  public String appointmentSlotType;
	  public Integer appointmentSlotStartHour;
	  public Integer appointmentSlotEndHour;
	  public String appointmentsModel;
	  public Boolean autoAdjustCapacity;
	  public String claimCapacityAllocationHour;
	  public Integer maxDaysForCapacitySlots;
	  public String workingDaysTemplateId;
	  public String workingDaysTemplateName;
	  public Boolean invoiceSplitWorkOrder;
	  public Boolean dynamicScheduling;
	  public String isMasterOrg;
	  public  String costingMethod;
	  public Boolean extendDueDate;
	  public String firmOrdersOnShiftCleanUp;
	  public String pickSlipProcessRequired;
	  public String allDayAppointmentSlotName;
	  public Boolean clockSameTimeAsCrewLead;
	  public String costComputationRequired;
	  public String backDatedTransactionEnabled;
	  public String timeZone;
	@Override
	public String toString() {
		return "OrganizationDocument [levelCode=" + levelCode + ", orgName=" + orgName + ", orgCode=" + orgCode + ", orgType="  + ", logicalDayStartTime=" 
				+ ", departmentId=" + departmentId + ", orgSourceCode=" + orgSourceCode + ", taxPercent=" + taxPercent + ", markupPercent=" + markupPercent + ", currencyCode=" + currencyCode
				+ ", currencySymbol=" + currencySymbol + ", defaultMaterialAccount=" + defaultMaterialAccount + ", defaultResourceAccount=" + defaultResourceAccount + ", defaultOverheadAccount="
				+ defaultOverheadAccount + ", defaultJobCostAccount=" + defaultJobCostAccount + ", defaultMiscellaneousAccount=" + defaultMiscellaneousAccount + ", defaultInventoryAdjustmentAccount="
				+ defaultInventoryAdjustmentAccount + ", defaultReceivedNotInvoicedAccount=" + defaultReceivedNotInvoicedAccount + ", defaultSubInventoryId=" + defaultSubInventoryId + ", location="
				+ location + ", locationId=" + locationId + ", contactId=" + contactId + ", contactName=" + contactName + ", collectionThresholdLimit=" + collectionThresholdLimit
				+ ", enableGeoFencing=" + enableGeoFencing + ", geoFencingLimit=" + geoFencingLimit + ", daystoGenerateWOs=" + daystoGenerateWOs + ", daystoGeneratePOs=" + daystoGeneratePOs
				+ ", appointmentSlotDurationInMins=" + appointmentSlotDurationInMins + ", appointmentSlotType=" + appointmentSlotType + ", appointmentSlotStartHour=" + appointmentSlotStartHour
				+ ", appointmentSlotEndHour=" + appointmentSlotEndHour + ", appointmentsModel=" + appointmentsModel + ", autoAdjustCapacity=" + autoAdjustCapacity + ", claimCapacityAllocationHour="
				+ claimCapacityAllocationHour + ", maxDaysForCapacitySlots=" + maxDaysForCapacitySlots + ", workingDaysTemplateId=" + workingDaysTemplateId + ", workingDaysTemplateName="
				+ workingDaysTemplateName + ", invoiceSplitWorkOrder=" + invoiceSplitWorkOrder + ", dynamicScheduling=" + dynamicScheduling + ", isMasterOrg=" + isMasterOrg + ", costingMethod="
				+ costingMethod + ", extendDueDate=" + extendDueDate + ", firmOrdersOnShiftCleanUp=" + firmOrdersOnShiftCleanUp + ", pickSlipProcessRequired=" + pickSlipProcessRequired
				+ ", allDayAppointmentSlotName=" + allDayAppointmentSlotName + ", clockSameTimeAsCrewLead=" + clockSameTimeAsCrewLead + "]";
	}
}
