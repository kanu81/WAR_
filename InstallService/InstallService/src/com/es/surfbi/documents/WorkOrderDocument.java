package com.es.surfbi.documents;

import java.util.concurrent.TimeUnit;

import com.es.surfbi.dto.AttachmentDTO;
import com.es.surfbi.enums.AppointmentType;
import com.es.surfbi.enums.AssetWorkType;
import com.es.surfbi.enums.ContractType;
import com.es.surfbi.enums.LogicalPriority;
import com.es.surfbi.enums.OptionalEnum;
import com.es.surfbi.enums.OrganizationCategory;
import com.es.surfbi.enums.WorkOrderStatus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;




public class WorkOrderDocument extends BaseDocument {

	public String districtHierarchyId;
	public String customerLocationId;
	public String billingLocationId;
	public String shippingLocationId;
	public String servicePointId;
	private String servicePointTypeCode;
	private String servicePointDisconnectLocationCode;
	private String espServiceAgreement;
	private String meterDescription;
	private String meterStatusCode;
	private String meterManufacturer;
	private String meterType;
	public String meterSize;
	private String meterLocation;
	private String meterCycle;
	private String amrNumber;
	private String amrManufacturerCode;
	private String amrModelCode;
	private String amrFlag;
	private String readRowNumber;
	private String readUseCode;
	private String readTypeCode;
	private Long lastReading;
	private String lastReadDate;
	private Long multiplier;
	private Integer numberOfDigits;
	private String readingAmrNumber;
	private Long upperReadingLimit;
	private Long lowerReadingLimit;
	public String caseNumber;
	public String premiseThreatCode;
	public String qualifiedPremiseAddress;
	//public String spendingLimit;
	//public String spendingLimitCurrency;
	public AppointmentType appointmentType;
	public String invoiceId;
	public String invoiceNumber;
	public String invoiceGenerated;
	public String quotationId;
	public String caseId;
	public String workOrderSubType;
	public String workOrderSubType1;
	public TimeUnit estimatedTimeUnit;
	public Double estimatedTimeToComplete;
	public String purchaseOrders;
	public String premiseContactName;
	public Boolean quotationGenerated;
	public Double actualActivityCompletionTime;
	public String sourceWorkOrderId;
	public String sourceWorkOrderType;
	public String activityTypeId;
	public String plantCode;
	public ActivityTypeDocument activityType;
	public String priority;
	public LogicalPriority logicalPriority;
	public WorkOrderStatus workOrderStatus;
	public String premiseNumber;
	public String serviceArea;
	public ArrayList<HashMap<String, String>> districtHierarchy;
	public String meterReadingInstructions;
	public String earliestStartDate;
	public String dueDate;
	public String crewId;
	public String appointmentStartDate;
	public String appointmentFinishDate;
	public String sourceOrderRemarks;
	public String crewName;
	public String assignedCrewId;
	public String scheduledTravelStartDate;
	public String scheduledTravelEndDate;
	public String scheduledActivityStartDate;
	public String scheduledActivityEndDate;
	public String dispatchDate;
	public String actualTravelStartDate;
	public String actualTravelEndDate;
	public String actualActivityStartDate;
	public String actualActivityEndDate;
	public String completionDate;
	public String closeDate;
	public String schedulingArea;
	public String emergencyAcknowledgeTime;
	public String customerAccountId;
	public String customerName;
	public String customerType;
	public String orderTakenBy;
	public String customerAddress;
	public LocationDocument customerLocation;
	public LocationDocument billingLocation;
	public LocationDocument shippingLocation;
	public String primaryCustomerPhone;
	public String customerPhone2;
	public String customerPhone3;
	public String requestDescription;
	public String premiseLocationId;
	public String premisePhoneNumber;
	public String premiseDescriptionCode;
	public String premiseEntranceInstructionCode;
	public String lifeSupport;
	public String firmToCrew;
	public String maintenanceScheduleId;
	public String maintenanceScheduleName;
	public String maintenanceScheduleNumber;
	public String maintenanceScheduleLineNumber;
	public String maintenanceScheduleBasis;
	public Double assetMeterReading;
	public String maintenanceStatus;
	public String vehicleId;
	public String maintWOId;
//	public ArrayList<String> espServiceAgreementList;
	public String estimateReadFlag;
	//public MeterData meterData;
	public String parentWorkOrderId;
	public String parentSourceWorkOrderId;
	public String templateId;
	public String templateName;
	public String surveyId;
	public String surveyName;
	public String instructions;
	public String preferredScheduleDate;
	public String zone;
	public String paymentOrgId;
	public String payToLocationId;
	public String payToContactId;
	public String payToPriceListId;
	public String UOM;
	public String maintenanceLineId;
	public OrganizationCategory orgCategory;
	public List<String> assetIds;
	public List<String> assetNames;
	public Integer assetCount;
	/**
	 * @see com.kloudgin.platform.common.documents.WorkOrderDocument#pcdhs
	 */
	public String pcdhs;
	public String departmentId;
	public String orgId;
	public Boolean isDemandCreated;
	public Boolean skipFromTodaySchedule;
	public OptionalEnum assetsUnderWarranty;
	/**
	 * @see com.kloudgin.platform.common.documents.WorkOrderDocument#firmed
	 */
	public Boolean firmed;
	/**
	 * @see com.kloudgin.platform.common.documents.WorkOrderDocument#firmedDate
	 */
	public String firmedDate;
	/**
	 * @see com.kloudgin.platform.common.documents.WorkOrderDocument#sourceSystemLongitude
	 */
	public Double sourceSystemLongitude;
	/**
	 * @see com.kloudgin.platform.common.documents.WorkOrderDocument#sourceSystemLatitude
	 */
	public Double sourceSystemLatitude;
	public String workOrderType;
	//public WorkOrderExecutionType workOrderExecutionType;
	public String notes;
	public String supervisorId;
	public String supervisorName;
	public String opcenManagerName;
	public String projectId;
	public String projectNumber;
	public String projectCategory;
	public String assemblyItemId;
	public String assetId;
	//public String assetBomId;
	//public String bomId;
	//public String bom2Id;
	public String opListId;
	public String customerId;
	public List<WorkOrderBOMComponentDocument> bomComponents;
	public List<WorkOrderOpListComponentDocument> opListComponents;
	public String orgName;
	//public String ownerId;
	public String assignedQueue;
	public String assignedQueueId;

	public List<AttachmentDTO> workOrderAttachments;

	public String serviceFrequency;

	public ArrayList<String> frequencyDetails;
	public String billingFrequency;
	public String firstServiceDate;
	public String serviceStartDate;
	public String serviceEndDate;

	public String masterWorkOrderId;
	public String contractId;
	public String contractNumber;

	public String areaManagerId;
	public String areaManagerName;

	public String refContractId;
	public String refContractNumber;
	public String refProjectId;
	public String refProjectNumber;

	public Double unitPrice;
	public Double quantity;
	public ContractType billingType;
	public Double estHoursPerVisit;
	public Integer estResourcesPerVisit;
	public String manualAssignmentHour;
	public String referenceNumber;
	public String assetName;
	public String assetType;
	// Completion,Incompletion,Cancellation transaction document
	public WorkOrderTransactionDocument transactionDocument;

	public String isWORecurring;
	public String contractOrJobDescription;
	public List<String> coAssignedCrewId;
	public String priceListName;
	public String priceListId;
	public String billingOrgId;
	public String billingOrgName;

	public String lineOfBusiness;
	public String contractLineId;
	public String vendorId;
	public String vendorName;

	public Boolean holdPayment;
	public String holdPaymentRemarks;

	public String closeReason;
	public String assignedCrewName;
	public String billingContactName;
	public String billingContactId;
	public Double billingAmount;
	public String subSite;
	public String customerLead;
	public String billingLocationName;
	public String invoiceFlag;
	public String paymentOrgName;
	public String payToTerms;
	public String payToLineDescription;
	public String paymentType;
	public String paymentAmount;
	public String payToPriceListName;
	public String payToUnitPrice;
	public String payToQuantity;
	public String payToContactName;
	public String payToLocationName;
	public String paymentFlag;
	public String paymentTerms;

	public String assetCategory;
	public String contractName;
	public String customerLeadId;
	public String salesRepName;
	public String salesRepId;
	public String performedBy;
	public Double pricePerVisit;
	public String projectName;
	public Integer noOfVisits;
	public String customerReferenceNumber;
	public String roomNo;
	public String floor;
	public String building;
	//public String draftBucket;
	public String invoiceNotes;
	public String fileURL;
	public Integer serviceFrequencyRepeatEvery;
	public String remarks;
	public String meterNumber;
	public String backFlowTester;
	public String backFlowTestKitNumber;
	public String backFlowTestDate;
	public String backFlowTestResult;
	public String approvalStatus;
	public String approvedOrRejectedBy;
	public String approvalComments;
	public String backFlowTestFormURL;
	public String backFlowTestReportURL;
	public String servicePointNumber;
	public String assetNumber;
	public String workOrderBatchId;
	public String latestNotificationEventStatus;
	public String isAssetGroup;//added by basha for maximo
	public String assetGroupName;
	public String assetGroupDescription;

	public String status_description;
	public String reportdate;
	public String safetyIns;
	public String pmnum;

	public String subStatus;
	
	public String invoiceGroup;
	public AssetWorkType assetWorkType;
	public String breakDownTime;
	public String failureCode;
	public String originalDueDate;
	//public WorkOrderSubStatus internalSubStatus;
	public List<String> getCoAssignedCrewId() {
		return coAssignedCrewId;
	}

	public void setCoAssignedCrewId(List<String> coAssignedCrewId) {
		this.coAssignedCrewId = coAssignedCrewId;
	}

	public WorkOrderDocument() {
	}

	public WorkOrderDocument(BaseDocument doc) {
		super(doc);
	}

	public String getSourceWorkOrderId() {
		return this.sourceWorkOrderId;
	}

	public void setSourceWorkOrderId(String id) {
		this.sourceWorkOrderId = id;
	}

	public String getSourceWorkOrderType() {
		return this.sourceWorkOrderType;
	}

	public void setSourceWorkOrderType(String type) {
		this.sourceWorkOrderType = type;
	}

	public String getActivityTypeId() {
		return this.activityTypeId;
	}

	public void setActivityTypeId(String id) {
		this.activityTypeId = id;
	}

	public String getPriority() {
		return this.priority;
	}

	public void setPriority(String pri) {
		this.priority = pri;
	}

	/*
	 * public String getWorkOrderStatus() { return this.workOrderStatus; }
	 * 
	 * public void setWorkOrderStatus(String status) { this.workOrderStatus =
	 * status; }
	 */

	public String getPremiseNumber() {
		return this.premiseNumber;
	}

	public void setPremiseNumber(String premiseNumber) {
		this.premiseNumber = premiseNumber;
	}

	public String getDistrictHierarchyId() {
		return this.districtHierarchyId;
	}

	public void setDistrictHierarchyId(String distId) {
		this.districtHierarchyId = distId;
	}

	public String getMeterReadingInstructions() {
		return this.meterReadingInstructions;
	}

	public void setMeterReadingInstructions(String str) {
		this.meterReadingInstructions = str;
	}

	public String getEarliestStartDate() {
		return this.earliestStartDate;
	}

	public void setEarliestStartDate(String date) {
		this.earliestStartDate = date;
	}

	public String getDueDate() {
		return this.dueDate;
	}

	public void setDueDate(String date) {
		this.dueDate = date;
	}

	public String getAppointmentStartDate() {
		return this.appointmentStartDate;
	}

	public void setAppointmentStartDate(String date) {
		this.appointmentStartDate = date;
	}

	public String getAppointmentFinishDate() {
		return this.appointmentFinishDate;
	}

	public void setAppointmentFinishDate(String date) {
		this.appointmentFinishDate = date;
	}

	public String getSourceOrderRemarks() {
		return this.sourceOrderRemarks;
	}

	public void setSourceOrderRemarks(String remarks) {
		this.sourceOrderRemarks = remarks;
	}

	public String getAssignedCrewId() {
		return this.assignedCrewId;
	}

	public void setAssignedCrewId(String crewId) {
		this.assignedCrewId = crewId;
	}

	public String getScheduledTravelStartDate() {
		return this.scheduledTravelStartDate;
	}

	public void setScheduledTravelStartDate(String date) {
		this.scheduledTravelStartDate = date;
	}

	public String getScheduledTravelEndDate() {
		return this.scheduledTravelEndDate;
	}

	public void setScheduledTravelEndDate(String date) {
		this.scheduledTravelEndDate = date;
	}

	public String getScheduledActivityStartDate() {
		return this.scheduledActivityStartDate;
	}

	public void setScheduledActivityStartDate(String date) {
		this.scheduledActivityStartDate = date;
	}

	public String getScheduledActivityEndDate() {
		return this.scheduledActivityEndDate;
	}

	public void setScheduledActivityEndDate(String date) {
		this.scheduledActivityEndDate = date;
	}

	public String getCompletionDate() {
		return this.completionDate;
	}

	public void setCompletionDate(String date) {
		this.completionDate = date;
	}

	public String getCloseDate() {
		return this.closeDate;
	}

	public void setCloseDate(String date) {
		this.closeDate = date;
	}

	public String getSchedulingArea() {
		return this.schedulingArea;
	}

	public void setSchedulingArea(String area) {
		this.schedulingArea = area;
	}

	public String getEmergencyAcknowledgeTime() {
		return this.emergencyAcknowledgeTime;
	}

	public void setEmergencyAcknowledgeTime(String emergencyAcknowledgeTime) {
		this.emergencyAcknowledgeTime = emergencyAcknowledgeTime;
	}

	public String getCustomerAccountId() {
		return this.customerAccountId;
	}

	public void setCustomerAccountId(String customerAccountId) {
		this.customerAccountId = customerAccountId;
	}

	public String getCustomerName() {
		return this.customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerLocationId() {
		return this.customerLocationId;
	}

	public void setCustomerLocationId(String locId) {
		this.customerLocationId = locId;
	}

	public String getBillingLocationId() {
		return this.billingLocationId;
	}

	public void setBillingLocationId(String locId) {
		this.billingLocationId = locId;
	}

	public String getShippingLocationId() {
		return this.shippingLocationId;
	}

	public void setShippingLocationId(String locId) {
		this.shippingLocationId = locId;
	}

	public String getPrimaryCustomerPhone() {
		return this.primaryCustomerPhone;
	}

	public void setPrimaryCustomerPhone(String phone) {
		this.primaryCustomerPhone = phone;
	}

	public String getCustomerPhone2() {
		return this.customerPhone2;
	}

	public void setCustomerPhone2(String phone) {
		this.customerPhone2 = phone;
	}

	public String getCustomerPhone3() {
		return this.customerPhone3;
	}

	public void setCustomerPhone3(String phone) {
		this.customerPhone3 = phone;
	}

	public String getRequestDescription() {
		return this.requestDescription;
	}

	public void setRequestDescription(String desc) {
		this.requestDescription = desc;
	}

	public String getPremiseLocationId() {
		return this.premiseLocationId;
	}

	public void setPremiseLocationId(String id) {
		this.premiseLocationId = id;
	}

	public String getPremisePhoneNumber() {
		return this.premisePhoneNumber;
	}

	public void setPremisePhoneNumber(String phone) {
		this.premisePhoneNumber = phone;
	}

	public String getPremiseDescriptionCode() {
		return this.premiseDescriptionCode;
	}

	public void setPremiseDescriptionCode(String code) {
		this.premiseDescriptionCode = code;
	}

	public String getPremiseEntranceInstructionCode() {
		return this.premiseEntranceInstructionCode;
	}

	public void setPremiseEntranceInstructionCode(String code) {
		this.premiseEntranceInstructionCode = code;
	}

	public String getServicePointId() {
		return this.servicePointId;
	}

	public void setServicePointId(String id) {
		this.servicePointId = id;
	}

	public String getServicePointTypeCode() {
		return this.servicePointTypeCode;
	}

	public void setServicePointTypeCode(String code) {
		this.servicePointTypeCode = code;
	}

	public String getServicePointDisconnectLocationCode() {
		return this.servicePointDisconnectLocationCode;
	}

	public void setServicePointDisconnectLocationCode(String code) {
		this.servicePointDisconnectLocationCode = code;
	}

	public String getLifeSupport() {
		return this.lifeSupport;
	}

	public void setLifeSupport(String lifeSupport) {
		this.lifeSupport = lifeSupport;
	}

	public String getEspServiceAgreement() {
		return this.espServiceAgreement;
	}

	public void setEspServiceAgreement(String espServiceAgreement) {
		this.espServiceAgreement = espServiceAgreement;
	}

	public String getEstimateReadFlag() {
		return this.estimateReadFlag;
	}

	public void setEstimateReadFlag(String estimateReadFlag) {
		this.estimateReadFlag = estimateReadFlag;
	}

	public String getMeterDescription() {
		return this.meterDescription;
	}

	public void setMeterDescription(String meterDescription) {
		this.meterDescription = meterDescription;
	}

	public String getMeterStatusCode() {
		return this.meterStatusCode;
	}

	public void setMeterStatusCode(String meterStatusCode) {
		this.meterStatusCode = meterStatusCode;
	}

	public String getMeterManufacturer() {
		return this.meterManufacturer;
	}

	public void setMeterManufacturer(String meterManufacturer) {
		this.meterManufacturer = meterManufacturer;
	}

	public String getMeterType() {
		return this.meterType;
	}

	public void setMeterType(String meterType) {
		this.meterType = meterType;
	}

	public String getMeterSize() {
		return this.meterSize;
	}

	public void setMeterSize(String meterSize) {
		this.meterSize = meterSize;
	}

	public String getMeterLocation() {
		return this.meterLocation;
	}

	public void setMeterLocation(String meterLocation) {
		this.meterLocation = meterLocation;
	}

	public String getMeterCycle() {
		return this.meterCycle;
	}

	public void setMeterCycle(String meterCycle) {
		this.meterCycle = meterCycle;
	}

	public String getAmrNumber() {
		return this.amrNumber;
	}

	public void setAmrNumber(String amrNumber) {
		this.amrNumber = amrNumber;
	}

	public String getAmrManufacturerCode() {
		return this.amrManufacturerCode;
	}

	public void setAmrManufacturerCode(String amrManufacturerCode) {
		this.amrManufacturerCode = amrManufacturerCode;
	}

	public String getAmrModelCode() {
		return this.amrModelCode;
	}

	public void setAmrModelCode(String amrModelCode) {
		this.amrModelCode = amrModelCode;
	}

	public String getAmrFlag() {
		return this.amrFlag;
	}

	public void setAmrFlag(String amrFlag) {
		this.amrFlag = amrFlag;
	}

	public String getReadRowNumber() {
		return this.readRowNumber;
	}

	public void setReadRowNumber(String readRownNumber) {
		this.readRowNumber = readRownNumber;
	}

	public String getReadUseCode() {
		return this.readUseCode;
	}

	public void setReadUseCode(String readUseCode) {
		this.readUseCode = readUseCode;
	}

	public String getReadTypeCode() {
		return this.readTypeCode;
	}

	public void setReadTypeCode(String readTypeCode) {
		this.readTypeCode = readTypeCode;
	}

	public Long getLastReading() {
		return this.lastReading;
	}

	public void setLastReading(Long lastReading) {
		this.lastReading = lastReading;
	}

	public String getLastReadDate() {
		return this.lastReadDate;
	}

	public void setLastReadDate(String lastReadDate) {
		this.lastReadDate = lastReadDate;
	}

	public Long getMultiplier() {
		return this.multiplier;
	}

	public void setMultiplier(Long multiplier) {
		this.multiplier = multiplier;
	}

	public Integer getNumberOfDigits() {
		return this.numberOfDigits;
	}

	public void setNumberOfDigits(Integer numberOfDigits) {
		this.numberOfDigits = numberOfDigits;
	}

	public String getReadingAmrNumber() {
		return this.readingAmrNumber;
	}

	public void setReadingAmrNumber(String readingAmrNumber) {
		this.readingAmrNumber = readingAmrNumber;
	}

	public Long getUpperReadingLimit() {
		return this.upperReadingLimit;
	}

	public void setUpperReadingLimit(Long upperReadingLimit) {
		this.upperReadingLimit = upperReadingLimit;
	}

	public Long getLowerReadingLimit() {
		return this.lowerReadingLimit;
	}

	public void setLowerReadingLimit(Long lowerReadingLimit) {
		this.lowerReadingLimit = lowerReadingLimit;
	}

}
