package com.es.surfbi.util;

import java.util.ArrayList;
import java.util.List;

public class ProjectionsList {

	public static List<String> woProjectionList = new ArrayList<String>() {{
		add("id");
		add("sourceWorkOrderId");
		add("maintenanceScheduleId");
		add("maintenanceScheduleBasis");
		add("maintenanceScheduleNumber");
		add("vehicleId");
		add("assetType");
		add("maintenanceStatus");
		add("sourceWorkOrderType");
		add("workOrderExecutionType");
		add("activityTypeId");
		add("priority");
		add("projectId");
		add("workOrderStatus");
		add("subStatus");
		add("internalSubStatus");
		add("dueDate");
		add("appointmentStartDate");
		add("appointmentFinishDate");
		add("sourceOrderRemarks");
		add("assignedCrewId");
		add("scheduledTravelStartDate");
		add("scheduledTravelEndDate");
		add("scheduledActivityStartDate");
		add("scheduledActivityEndDate");
		add("customerAccountId");
		add("customerName");
		add("customerType");
		add("customerLocationId");
		add("customerLocation");
		add("vendorName");

		add("lastUpdateDate");

		add("customerLocation.address1");
		add("customerLocation.address2");
		add("customerLocation.city");
		add("customerLocation.zip");
		add("customerLocation.state");
		add("customerLocation.country");

		add("billingLocationId");
		add("billingLocation");
		add("shippingLocationId");
		add("shippingLocation");
		add("completionDate");
		add("primaryCustomerPhone");
		add("requestDescription");
		add("premiseNumber");
		add("premiseLocationId");
		add("premisePhoneNumber");
		add("premiseDescriptionCode");
		add("premiseEntranceInstructionCode");
		add("parentWorkOrderId");
		add("orgId");
		add("orgName");
		add("workOrderType");
		add("logicalPriority");
		add("actualActivityStartDate");
		add("customerId");
		add("crewName");
		add("actualActivityEndDate");
		add("actualTravelEndDate");
		add("actualTravelStartDate");
		add("caseNumber");
		add("premiseThreatCode");
		add("qualifiedPremiseAddress");
		add("spendingLimit");
		add("spendingLimitCurrency");
		add("appointmentType");
		add("invoiceId");
		add("caseId");
		add("customerAddress");
		add("workOrderSubType");
		add("workOrderSubType1");
		add("estimatedTimeUnit");
		add("estimatedTimeToComplete");
		add("purchaseOrders");
		add("instructions");
		add("notes");
		add("surveyId");
		add("premiseContactName");
		add("surveyName");
		add("surveyId");
		add("earliestStartDate");
		add("serviceFrequency");
		add("frequencyDetails");
		add("firstServiceDate");
		add("serviceStartDate");
		add("serviceEndDate");
		add("contractId");
		add("contractNumber");
		add("invoiceId");
		add("invoiceNumber");
		add("invoiceGenerated");
		add("refContractId");
		add("refContractNumber");
		add("refProjectId");
		add("refProjectNumber");
		add("billingFrequency");

		add("coAssignedCrewId");
		add("isCoAssigned");

		add("estHoursPerVisit");
		add("estResourcesPerVisit");
		add("manualAssignmentHour");

		add("areaManagerId");
		add("areaManagerName");
		add("caseId");
		add("userDefined.caseName");

		add("assetId");
		add("assetName");
		add("workOrderSubType");
		add("workOrderSubType1");
		add("parentWorkOrderId");
		add("parentSourceWorkOrderId");
		add("userDefined.parentWorkOrderName");
		add("userDefined.refContractNumber-Desc");
		add("firmToCrew");
		add("firmed");
		add("firmedDate");

		add("billingType");
		add("unitPrice");
		add("quantity");

		add("masterWorkOrderId");
		add("referenceNumber");

		add("billingOrgName");
		add("billingOrgId");
		add("priceListName");
		add("userDefined.salesSOP");
		add("userDefined.invoiceNotes");
		add("userDefined.paymentTerms");
		add("userDefined.customerSite");
		add("userDefined.customerSiteName");
		add("userDefined.customerSubSites");
		add("userDefined.contract");
		add("userDefined.frequency");
		add("userDefined.frequencyDetails");
		add("userDefined.noOfVisits");
		//add("userDefined.quantity");
		add("userDefined.UOM");
		//add("userDefined.unitPrice");
		add("userDefined.pricePerVisit");
		add("userDefined.totalWOPrice");
		//add("userDefined.billingType");
		add("userDefined.billingFrequency");
		add("userDefined.contractNumber");
		add("billingAmount");
		add("serviceFrequency");
		add("salesRepId");
		add("salesRepName");
		add("billingContactName");
		add("billingContactId");

		add("fileURL");
		add("invoiceFlag");
		add("createDate");
		add("createdBy");
		add("cancellationReasons");
		add("remarks");
		add("preferredScheduleDate");
		add("appointmentDate");
		add("userDefined.appointmentTime");
		add("districtHierarchy");
		add("userDefined.assetType");
		add("userDefined.vehicleId");
		add("userDefined.sourceVehicleId");
		add("userDefined.premiseType");
		add("lineOfBusiness");
		add("paymentOrgName");
		add("payToLocationName");
		add("payToContactName");
		add("payToLineDescription");
		add("paymentAmount");
		add("serviceFrequencyRepeatEvery");
		add("priceListId");
		add("priceListName");
		add("lastUpdatedBy");
		add("closeReason");
		add("closeReason");
		add("closeDate");
		add("backFlowTestFormURL");
		add("backFlowTestReportURL");
		add("servicePointId");
		add("backFlowTester");
		add("backFlowTestKitNumber");
		add("backFlowTestDate");
		add("backFlowTestResult");
		add("approvedOrRejectedBy");
		add("approvalStatus");
		add("approvalComments");
		add("servicePointNumber");
		add("backFlowEventStatus");
		add("assetIds");
		add("maintenanceScheduleNumber");
		add("maintenanceLineId");
		add("maintenanceScheduleId");
		add("maintenanceScheduleLineNumber");
		add("assetMeterReading");
		add("orgCategory");
		add("assetWorkType");
		add("maintenanceScheduleBasis");
		
	}};
	public static List<String> Vendor360AgreementsProjectionList = new ArrayList<String>() {{
		add("id");
		add("vendorId");
		add("vendorName");
		add("contractNumber");
		add("lineOfBusiness");
		add("startDate");
		add("endDate");
		add("customerId");
		add("customerName");
//		add("contractAmount");
//		add("userDefined.marginPercentage");
//		add("userDefined.agreementTotalAmount");
//		add("userDefined.contractTotalAmount");
	}};
	public static List<String> SnowAgreementsProjectionList = new ArrayList<String>() {{
		add("id");
		add("vendorId");
		add("vendorName");
		add("contractNumber");
		add("lineOfBusiness");
		add("customerId");
		add("customerName");
		add("referenceContractId");
		add("referenceContractNumber");
		add("billingOrgId");
		add("billingOrgName");
	}};
	public static List<String> ProjectionListForContractAmount = new ArrayList<String>() {{
		add("id");
		add("billingAmount");
		add("billingFrequency");
		add("firstBillingDate");
		add("billingFrequencyRepeatEvery");
		add("billingFrequencyDetails");
		add("serviceEndDate");
		add("billingOccurences");
	}};

	public static List<String> exeWOProjectionList = new ArrayList<String>() {{
		add("id");
		add("sourceWorkOrderId");
		add("sourceWorkOrderType");
		add("workOrderExecutionType");
		add("activityTypeId");
		add("priority");
		add("projectId");
		add("workOrderStatus");
		add("subStatus");
		add("internalSubStatus");
		add("dueDate");
		add("appointmentStartDate");
		add("appointmentFinishDate");
		add("sourceOrderRemarks");
		add("assignedCrewId");
		add("orgCategory");
		add("assetWorkType");
		 /*add("scheduledTravelStartDate");
		 add("scheduledTravelEndDate");
		 add("scheduledActivityStartDate");
		 add("scheduledActivityEndDate");
		 add("customerAccountId");*/
		add("customerName");
		 /*add("customerType");
		 add("customerLocationId");*/
		add("customerLocation");

		add("lastUpdateDate");
		add("scheduledActivityStartDate");
		add("customerLocation.address1");
		add("customerLocation.address2");
		add("customerLocation.city");
		add("customerLocation.zip");
		add("customerLocation.state");
		add("customerLocation.country");
		 
		/* add("billingLocationId");
		 add("billingLocation");
		 add("shippingLocationId");
		 add("shippingLocation");
		 add("completionDate");
		 add("primaryCustomerPhone");*/
		add("requestDescription");
		/* add("premiseNumber");
		 add("premiseLocationId");
		 add("premisePhoneNumber");*/
		add("premiseDescriptionCode");
		add("premiseEntranceInstructionCode");
		//add("parentWorkOrderId");
		add("orgId");
		add("orgName");
		//add("workOrderType");
		add("logicalPriority");
		//add("actualActivityStartDate");
		add("customerId");
		//add("crewName");
		 /*add("actualActivityEndDate");
		 add("actualTravelEndDate");
		 add("actualTravelStartDate");
		 add("caseNumber");*/
		add("premiseThreatCode");
		add("qualifiedPremiseAddress");
		add("caseNumber");
		 /*add("spendingLimit");
		 add("spendingLimitCurrency");
		 add("appointmentType");
		 add("invoiceId");
		 add("caseId");*/
		add("customerAddress");
		add("workOrderSubType");
		add("workOrderSubType1");
		 /*add("estimatedTimeUnit");
		 add("estimatedTimeToComplete");
		 add("purchaseOrders");*/
		add("instructions");
		add("notes");
		 /*add("surveyId");
		 add("premiseContactName");
		 add("surveyName");
		 add("surveyId");*/
		add("earliestStartDate");
		add("serviceFrequency");
		add("frequencyDetails");
		add("firstServiceDate");
		add("serviceStartDate");
		add("serviceEndDate");
		add("contractId");
		add("contractNumber");

		add("refContractId");
		add("refContractNumber");
		add("refProjectId");
		add("refProjectNumber");
		add("billingFrequency");

		add("estHoursPerVisit");
		add("estResourcesPerVisit");
		add("manualAssignmentHour");
		 
		 /*add("areaManagerId");
		 add("areaManagerName");*/

		add("firmToCrew");
		add("firmed");
		add("firmedDate");
		add("vendorName");

		add("masterWorkOrderId");
		add("referenceNumber");
		add("priceListName");
		add("userDefined.salesSOP");
		add("invoiceNotes");
		add("paymentTerms");
		add("userDefined.frequency");
		add("userDefined.frequencyDetails");
		add("userDefined.noOfVisits");
		add("salesRepId");
		add("salesRepName");

		add("fileURL");
		add("invoiceFlag");
		add("invoiceId");
		add("invoiceNumber");

		add("assetName");
		add("assetId");
		add("assetIds");
		add("preferredScheduleDate");
		add("appointmentDate");
		add("userDefined.appointmentTime");
		add("districtHierarchy");
		add("caseId");
		add("userDefined.caseName");
		add("closeDate");
		add("closeReason");
		add("maintenanceScheduleId");
		add("maintenanceScheduleBasis");
		add("maintenanceScheduleNumber");
		add("maintenanceScheduleLineNumber");
		add("createdBy");
		add("createDate");//coAssignedCrewId
		add("coAssignedCrewId");
		add("priceListId");
		add("priceListName");
		add("lastUpdatedBy");
		add("backFlowTestFormURL");
		add("backFlowTestReportURL");
		add("servicePointId");
		add("backFlowTester");
		add("backFlowTestKitNumber");
		add("backFlowTestDate");
		add("backFlowTestResult");
		add("approvedOrRejectedBy");
		add("approvalStatus");
		add("approvalComments");
		add("servicePointNumber");
		add("maintenanceScheduleNumber");
		add("maintenanceLineId");
		add("maintenanceScheduleId");
		add("assetMeterReading");

	}};

	public static List<String> C360WoProjectionList = new ArrayList<String>() {{
		add("id");
		add("sourceWorkOrderId");
		add("sourceWorkOrderType");
		add("activityTypeId");
		add("workOrderStatus");
		add("customerName");
		add("createDate");
		add("customerId");
		add("requestDescription");
		add("earliestStartDate");
		add("orgId");
		add("assetName");
		add("premiseDescriptionCode");
		add("userDefined.customerSiteName");
		add("crewName");
		add("customerAddress");

	}};

	public static List<String> Asset360WoProjectionList = new ArrayList<String>() {{
		add("id");
		add("sourceWorkOrderId");
		add("sourceWorkOrderType");
		add("workOrderStatus");
		add("createDate");
		add("orgId");
		add("assetName");
		add("completionDate");
		add("assetId");
		add("requestDescription");
		add("earliestStartDate");
		add("customerName");
		add("premiseDescriptionCode");
		add("dueDate");
		add("orgName");
		add("premiseLocationId");
		add("backFlowTestFormURL");
		add("backFlowTestReportURL");
		add("closeDate");
		add("address");
		add("servicePointId");

	}};

	public static List<String> Site360WoProjectionList = new ArrayList<String>() {{
		add("id");
		add("sourceWorkOrderId");
		add("sourceWorkOrderType");
		add("workOrderStatus");
		add("createDate");
		add("orgId");
		add("assetName");
		add("completionDate");
		add("customerLocationId");
		add("requestDescription");
		add("earliestStartDate");

	}};

	public static List<String> C360InvoiceProjectionList = new ArrayList<String>() {{
		add("id");
		add("invoiceNumber");
		add("invoiceDate");
		add("customerName");
		add("customerId");
		add("invoiceStatus");
		add("invoiceAmount");

	}};
	public static List<String> C360AssetInstallBaseProjectionList = new ArrayList<String>() {{
		add("customerName");
		add("customerId");
		add("installLocation");
		add("assetId");
		add("effectiveStartDate");
		add("effectiveEndDate");
		add("isCurrent");
		add("id");
		add("assetName");
		add("customerSiteId");
		add("customerSiteName");
		add("locationHierarchyDesc");

	}};
	public static List<String> Asset360ProjectionList = new ArrayList<String>() {{
		add("id");
		add("assetNumber");
		add("assetName");
		add("serialNumber");
		add("underWarranty");
		add("modelNumber");
		add("manufacturer");

		add("assetCategory1");

	}};
	public static List<String> C360CustomerPremiseProjectionList = new ArrayList<String>() {{
		add("id");
		add("customerName");
		add("customerId");
		add("premiseName");
		add("premiseAddress");
		// add("active");
		add("contactName");
		add("contactName1");
		add("premiseNumber");
		add("contactId1");
		add("premiseLocation");

	}};
	public static List<String> Site360CustomerPremiseProjectionList = new ArrayList<String>() {{
		add("id");
		add("customerName");
		add("customerId");
		add("premiseName");


	}};

	public static List<String> appointmentSlotList = new ArrayList<String>() {{
		add("arrivalDate");
		add("departureDate");
		add("departureTime");
		add("arrivalTime");
		add("slotDuration");
		add("arrivalTimeInMillis");
	}};

	public static List<String> getPOProjectionList = new ArrayList<String>() {{
		add("poLines");
		add("vendorId");
		add("orgId");
		add("vendorLocation");
		add("caseNumber");
		add("caseId");
		add("effectiveStartDate");
		add("fileURL");
		add("id");
		add("poStatus");
		add("orgName");
		add("totalPOAmountCurrency");
		add("vendorName");
		add("deleted");
		add("dateRaised");
		add("workOrderNumber");
		add("totalPOAmount");
		add("workOrderId");
		add("poNumber");
		add("vendorAddress");
		add("remarks");
		add("customerPremiseName");
		add("procureOrgName");
		//add("remarks");
	}};

	public static List<String> getVendorProjectionList = new ArrayList<String>() {{
		add("primaryVendorPhone");
		add("vendorName");
		add("id");
		add("hasCatalog");
		add("vendorPhone2");
		add("vendorLocation");
		add("sourceVendorId");
		add("accountNumber");
		add("termName");
		add("vendorType");
		add("userDefined.fobShipPoint");
	}};
	public static List<String> getParentVendorProjectionList = new ArrayList<String>() {{
		add("vendorName");
		add("id");
	}};

	public static List<String> woIdsProjectionList = new ArrayList<String>() {{
		add("id");
		add("completionDate");
		add("invoiceId");
		add("caseId");
		add("orgId");
		add("sourceWorkOrderType");
	}};

	public static List<String> woListToGenInvoiceProjectionList = new ArrayList<String>() {{
		add("id");
		add("sourceWorkOrderId");
		add("sourceWorkOrderType");
		add("activityTypeId");
		add("priority");
		add("sourceOrderRemarks");
		add("assignedCrewId");
		add("customerAccountId");
		add("customerName");
		add("customerLocation");
		add("completionDate");
		add("primaryCustomerPhone");
		add("requestDescription");
		add("premisePhoneNumber");
		add("workOrderType");
		add("workOrderExecutionType");
		add("logicalPriority");
		add("actualActivityStartDate");
		add("customerId");
		add("crewName");
		add("actualActivityEndDate");
		add("actualTravelEndDate");
		add("actualTravelStartDate");
		add("caseNumber");
		add("premiseThreatCode");
		add("qualifiedPremiseAddress");
		add("spendingLimit");
		add("spendingLimitCurrency");
		add("appointmentType");
		add("invoiceId");
		add("caseId");
		add("customerAddress");
		add("workOrderSubType");
		add("workOrderSubType1");
		add("instructions");
		add("notes");
		add("surveyId");
		add("premiseContactName");
		add("orgId");
		add("actualActivityCompletionTime");
		add("quotationId");
		add("premiseDescriptionCode");
	}};

	public static List<String> customerProjectionList = new ArrayList<String>() {{
		add("id");
		add("customerName");
		add("customerAddress");
		add("customerContactName");
		add("customerContactName");
		add("customerType");
		add("customerCategory");
		add("active");
		add("customerRepName");
		add("customerRepId");
		add("sourceSystem");
		add("billingLocations");
		add("sourceCustomerId");
		add("parentCustomerId");
		add("parentCustomerName");
		add("parentSourceCustomerId");
		add("primaryCustomerPhone");
		add("creditLimit");
		add("sourceCustomerAccountId");
		add("customerAccountNumber");
		add("createDate");
		add("lastUpdateDate");
		add("createdBy");
		add("lastUpdatedBy");
		add("siteCount");


	}};

	public static List<String> planOrgProjectionList = new ArrayList<String>() {{
		add("id");
		add("orgId");
		add("timeZone");
		add("planId");

	}};

	public static List<String> poProjectionList = new ArrayList<String>() {{
		add("id");
		add("poNumber");
		add("vendorName");
		add("approvedDate");
		add("customerName");
		add("totalPOAmount");
		add("poStatus");
		add("caseId");
		add("projectName");
		add("workOrderNumber");
		add("customerPremiseName");
		add("customerPremiseId");
		add("orgId");
		add("orgName");
		add("projectId");
		add("requestDescription");
		add("dateRaised");
		add("fileURL");
		add("needByDate");
		add("poType");
		add("contractId");
		add("contractLineId");
		add("createDate");
		add("createdBy");
		add("isPosted");
		add("workOrderId");
		add("billingOrgId");
		add("billingOrgName");
		add("invoiceOnReceive");
		add("invoiceNumber");
		add("lineOfBusiness");
		add("customerLead");
		add("customerLeadId");
		add("customerRepName");
		add("customerRepId");
		add("customerTermName");

	}};

	public static List<String> invcProjectionList = new ArrayList<String>() {{
		add("id");
		add("invoiceNumber");
		add("sourceInvoiceId");
		add("customerName");
		add("customerId");
		add("invoiceAmount");
		add("invoiceStatus");
		add("invoiceDate");
		add("contractNumber");
		add("contractId");
		add("workOrderId");
		add("sourceWorkOrderId");
		add("billToLocationId");
		add("billToContactId");
		add("shipToLocationId");
		add("shipToContactId");
		add("sourceProjectId");
		add("invoiceLocation");
		add("userDefined.salesRepReviewComplete");
		add("fileURL");
		add("poId");
		add("poNumber");
		add("vendorName");
		add("createDate");
		add("createdBy");
		add("approvedDate");
		add("cancellationReason");
		add("vendorId");
		add("lineOfBusiness");
		add("billingOrgId");
		add("approvedBy");
		add("billingOrgName");
		add("customerLead");
		add("customerLeadId");
		add("dueDate");
		add("workOrderNumber");
		add("workOrderId");
		add("lastUpdatedBy");
		add("lastUpdateDate");

	}};
	public static List<String> ctsProjectionList = new ArrayList<String>() {{
		add("id");
		add("contractNumber");
		add("contractType");
		add("customerName");
		add("description");
		add("endDate");
		add("renewedFromContractId");
		add("startDate");
		add("contractStatus");
		add("salesChannel");
		add("billingOrgId");
		add("billingOrgName");
//				   add("userDefined.location");
	}};
	public static List<String> contractsProjectionList = new ArrayList<String>() {{
		add("id");
		add("contractNumber");
		add("contractType");
		add("customerName");
		add("customerId");
		add("description");
		add("endDate");
		add("renewedFromContractId");
		add("startDate");
		add("lineOfBusiness");
		add("contractStatus");
		add("userDefined.type");
		add("userDefined.location");
		add("customerReferenceNumber");
		add("userDefined.serviceCustomerAddress");
		add("billingAtHeaderLevel");
		add("billingAtLineLevel");
		add("billingAmount");
		add("billingFrequency");
		add("firstBillingDate");
		add("createDate");
		add("createdBy");
		add("lastUpdatedBy");
		add("contractAmount");
		add("billingFrequencyRepeatEvery");
		add("billingFrequencyDetails");
		add("billingOrgId");
		add("billingOrgName");
		add("userDefined.CPIPercentage");
		add("userDefined.numberOfYears");
		add("vendorId");
		add("vendorName");
		add("marginPercentage");
		add("marginAmount");
		add("vendorReferenceNumber");
		add("userDefined.vendorAddress");
		add("userDefined.vendorPaymentTerms");
		add("paymentTerms");
		add("customerLead");
		add("customerLeadId");
		add("salesRepName");
		add("salesRepId");
		add("referenceContractNumber");
		add("referenceContractId");
		add("contractDocumentUrl");
		add("userDefined");
		add("userDefined.approvalOrRejectionNotes");
		add("userDefined.agreementTotalAmount");
		add("userDefined.contractTotalAmount");
		add("userDefined.bidNumber");
		add("userDefined.bidId");
		add("userDefined.invoiceLineDescription");
		add("userDefined.printActivityList");
		add("userDefined.cancellationDate");
		add("userDefined.cancellationRemarks");
		add("userDefined.serviceChannelWorkOrderNumber");
		add("lastUpdateDate");
		add("salesOrderNumber");
		add("priceListId");
		add("priceListName");
	}};

	public static List<String> cslactivityProjectionList = new ArrayList<String>() {{
		add("id");
		add("siteName");
		add("subSites");
		add("activityTypeName");
		add("serviceFrequency");
		add("serviceFrequencyRepeatEvery");
		add("frequencyDetails");
		add("firstServiceDate");
		add("billingAmount");
		add("firstBillingDate");
		add("totalLinePrice");
		add("lineStatus");
		add("remarks");
		add("serviceType");
		add("contractId");
		add("billingFrequency");
		add("userDefined.orgName");
	}};

	public static List<String> cslconsumableProjectionList = new ArrayList<String>() {{
		add("id");
		add("siteName");
		add("itemName");
		add("quantity");
		add("UOM");
		add("serviceFrequency");
		add("serviceFrequencyRepeatEvery");
		add("firstServiceDate");
		add("frequencyDetails");
		add("vendorName");
		add("remarks");
		add("billingFrequency");
		add("firstBillingDate");
		add("lineStatus");
		add("poFlag");
		add("contractId");
		add("serviceType");
	}};

	public static List<String> invoicePOProjectionList = new ArrayList<String>() {{
		add("id");
		add("workOrderId");
		add("poNumber");
	}};

	public static List<String> WOTransProjectionList = new ArrayList<String>() {{
		add("id");
		add("workOrderId");
		add("remarks");
		add("cancellationReasons");
		add("completionReasons");
	}};

	public static List<String> invoiceWOProjectionList = new ArrayList<String>() {{
		add("id");
		add("sourceWorkOrderId");
		add("refContractId");
		add("refContractNumber");
		add("contractId");
		add("contractNumber");
		add("invoiceId");
	}};
	public static List<String> WOInvoiceProjectionList = new ArrayList<String>() {{
		add("id");
		add("invoiceNumber");
		add("invoiceAmount");
	}};

	public static List<String> invoiceProjectProjectionList = new ArrayList<String>() {{
		add("id");
		add("sourceProjectId");
		add("projectDescription");
		add("contractId");
		add("contractName");
	}};
	public static List<String> invoiceContactsProjectionList = new ArrayList<String>() {{
		add("id");
		add("companyName");
		add("shortName");
		add("firstName");
		add("lastName");
		add("phone1");
	}};

	public static List<String> invoiceLocationsProjectionList = new ArrayList<String>() {{
		add("id");
		add("address1");
		add("address2");
		add("city");
		add("state");
		add("country");
		add("zip");
	}};
	public static List<String> locationsProjectionList = new ArrayList<String>() {{
		add("id");
		add("masterAddress");
		add("label");
		add("address1");
		add("address2");
		add("city");
		add("state");
		add("country");
		add("zip");
	}};
	public static List<String> invoiceLocationLabelProjectionList = new ArrayList<String>() {{
		add("id");
		add("label");
	}};

	public static List<String> wotimeCard = new ArrayList<String>() {{
		add("id");
		add("createDate");
		add("resourceId");
		add("workOrderId");
		add("logType");
		add("startTime");
		add("endTime");
		add("userDefined.approvedDate");
		add("userDefined.approvedBy");
		add("userDefined.adjstartTime");
		add("userDefined.adjendTime");
		add("userDefined.timeCardStatus");



		add("resourceName");
		add("projectId");
		add("projectNumber");
		add("projectName");
		add("sourceWorkOrderId");

	}};
	public static List<String> woid = new ArrayList<String>() {{
		add("id");
		add("sourceWorkOrderId");
		add("projectId");

	}};
	public static List<String> resid = new ArrayList<String>() {{
		add("id");
	}};

	public static List<String> projname = new ArrayList<String>() {{
		add("id");
		add("projectName");
	}};
	/*public static List<String> futureSchedulingPlanList = new ArrayList<String>() {{
         add("scheduledTravelStartDate");
         add("scheduledActivityEndDate");
         add("originalScheduledTravelStartDate");
         add("originalScheduledActivityEndDate");
         add("workOrderStatus");
         add("workType");
         add("crewStatus");
         add("crewStatus.crewLocation");
         add("crewStatus.crewLocation.label");

         add("customerName");
         add("sourceWorkOrderType");
         add("sourceWorkOrderId");
         add("workOrderId");
         add("id");
    }};*/
	public static List<String> planOrganizationsProjectionList = new ArrayList<String>() {{
		add("id");
		add("orgId");
		add("timeZone");
	}};

	public static  List<String> organizationsProjectionList = new ArrayList<String>(){{
		add("orgName");
		add("_id");
		add("id");

	}};
	public static  List<String> itemKitProjectionList = new ArrayList<String>(){{
		add("id");
		add("itemName");
	}};

	public static  List<String> substituteItemProjectionList = new ArrayList<String>(){{
		add("id");
		add("itemName");
	}};

	public static  List<String> itemProjectionListforOnHandSubInv = new ArrayList<String>(){{
		add("itemUOM");
		add("itemName");
		add("isLotControlled");
		add("isSerialControlled");
		add("itemUnitCost");
	}};

	public static  List<String> itemProjectionListforPurchaseItem = new ArrayList<String>(){{
		add("itemName");
		add("_id");
		add("id");
		add("isPurchaseItem");
		add("itemUOM");
		add("itemUnitCost");
		add("itemSubType");
		add("description");
	}};

	public static  List<String> itemProjectionListforSalesItem = new ArrayList<String>(){{
		add("itemName");
		add("_id");
		add("id");
		add("isSalesItem");
	}};

	public static  List<String> timeCardSegmentValues = new ArrayList<String>(){{
		add("segment1");
		add("segment2");
		add("segment3");
		add("segment4");
	}};


	public static  List<String> itemProjectionList = new ArrayList<String>(){{
		add("itemCode");
		add("itemName");
		add("_id");
		add("id");
		add("description");
		add("itemUOM");

	}};

	public static  List<String> itemsProjectionList = new ArrayList<String>(){{
		add("itemCode");
		add("itemNumber");
		add("_id");
		add("id");
		add("itemDescription");
		add("description");
		add("itemUOM");
		add("itemType");
		add("orgId");
		add("isHazardous");
		add("isLotControlled");
		add("isSerialControlled");
		add("itemName");
		add("PODescription");
		add("itemSubType");
	}};
	public static  List<String> locatorProjectionList = new ArrayList<String>(){{
		add("locatorName");
		add("_id");
		add("id");
	}};

	public static  List<String> inventorItemsProjectionList = new ArrayList<String>(){{
		add("_id");
		add("id");
		add("itemName");
		add("isInventoryItem");
		add("itemUOM");
		add("description");
	}};

	public static  List<String> inventorEquipmentsProjectionList = new ArrayList<String>(){{
		add("_id");
		add("id");
		add("itemName");
	}};
	public static List<String> manualAssignmentList = new ArrayList<String>() {
		{
			add("id");
			add("sourceWorkOrderId");
			add("sourceWorkOrderType");
			add("customerName");
			add("customerAddress");
			add("assignedCrewId");
			add("orgId");
			add("assignedCrewName");
			add("coAssignedCrewId");
			add("scheduledActivityStartDate");
			add("workOrderStatus");
		}
	};

	public static List<String> resourceProjectionList = new ArrayList<String>() {
		{
			add("_id");
			add("id");
			add("userName");
		}
	};
	public static List<String> projectProjectionList = new ArrayList<String>() {
		{
			add("_id");
			add("id");
			add("projectName");
		}
	};
	public static List<String> WoProjectionList = new ArrayList<String>() {
		{
			add("_id");
			add("id");
			add("sourceWorkOrderId");
		}
	};

	public static List<String> planOutProjection = new ArrayList<String>() {
		{
			add("scheduledTravelStartDate");
			add("id");
			add("scheduledActivityEndDate");
			add("originalScheduledTravelStartDate");
			add("originalScheduledActivityEndDate");
			add("workOrderStatus");
			add("actualTravelStartDate");
			add("actualActivityEndDate");
			add("workOrderId");
			add("sourceWorkOrderId");
			add("workType");
			add("sourceWorkOrderType");
			add("crewId");
			add("assignedCrewId");
		}
	};
	public static List<String> crewAssignmentProjection1 = new ArrayList<String>() {
		{
			add("crewId");
			add("id");
			add("assignmentId");
		}
	};

	public static List<String> crewAssignmentProjection = new ArrayList<String>() {
		{
			add("crewId");
			add("id");
			add("resourceMap");
			add("resId");
			add("date");
		}
	};

	public static  List<String> vendorList = new ArrayList<String>(){{
		add("id");
		add("_id");
		add("vendorName");
	}};
	public static List<String> VendorIdProjectionList = new ArrayList<String>() {{
		add("id");
		add("sourceVendorId");
		add("vendorName");
	}};

	public static List<String> vendorProjection = new ArrayList<String>() {{
		add("id");
		add("vendorName");
		add("vendorAddress");
	}};
	public static List<String> masterWoProjectionList = new ArrayList<String>() {{
		add("id");
		add("orgId");
		add("sourceWorkOrderId");
		add("requestDescription");
		add("activityTypeId");
		add("sourceWorkOrderType");
		add("active");
		add("assignedCrewId");
		add("premiseDescriptionCode");
		add("subSite");
		add("assignedCrewName");
		add("areaManagerId");
		add("areaManagerName");
		add("notes");
		add("instructions");
		add("currentlyOpenOrderNumber");
		add("currentlyOpenWOId");
		add("lastCompletedOrderNumber");
		add("lastCompletedWOId");
		add("projectId");
		add("projectNumber");
		add("contractId");
		add("contractNumber");
		add("instructions");
		add("manualAssignmentHour");
		add("serviceFrequencyRepeatEvery");
		add("estHoursPerVisit");
		add("estResourcesPerVisit");
		add("serviceFrequency");
		add("workOrderStatus");
		add("frequencyDetails");
		add("vehicleId");
		add("serviceStartDate");
		add("serviceEndDate");
		add("firstServiceDate");
		add("nextMeterDue");
		add("nextWODueDate");
	}};
	public static List<String> woProjectionListForProject = new ArrayList<String>() {{
		add("id");
		add("orgId");
		add("sourceWorkOrderId");
		add("requestDescription");
		add("activityTypeId");
		add("sourceWorkOrderType");
		add("active");
		add("assignedCrewId");
		add("assignedCrewName");
		add("areaManagerId");
		add("areaManagerName");
		add("notes");
		add("instructions");
		add("projectId");
		add("projectNumber");
		add("contractId");
		add("contractNumber");
		add("instructions");
		add("serviceFrequency");
		add("workOrderStatus");
		add("scheduledActivityStartDate");
		add("premiseDescriptionCode");
		add("subSite");
		add("earliestStartDate");
		add("manualAssignmentHour");
	}};

	public static final List<String> METER_READINGPROJECTIONS =new ArrayList<String>() {{
		add("id");
		add("readingDate");
		add("sourceTagId");
		add("meterId");
		add("reading");
		add("UOM");

	}
	};

	public static List<String> AssetFiltersProjectionList = new ArrayList<String>() {
		{
			add("id");
			add("assetNumber");
			add("assetName");
			add("serialNumber");

		}
	};
	public static List<String> RoleProjectionList = new ArrayList<String>() {
		{
			add("id");
			add("code");
			add("description");

		}
	};
	public static List<String> getSurveyProjectionList = new ArrayList<String>() {{
		add("id");
		add("surveyName");
		add("activityTypeId");
		add("surveyDescription");
		add("activityTypeName");
		add("operationId");
		add("operationName");
		add("sourceSurveyId");
		add("questions");
		add("userDefined");
	}};

	public static List<String> getServicePointProjectionList = new ArrayList<String>() {{
		add("id");
		add("servicePointNumber");
		add("servicePointAddress");
		add("location1");
		add("location2");
		add("location3");
		add("servicePointTypeCode");
		add("sourceServicePointId");
		add("comments");
		add("userDefined");
		add("active");
		add("createdBy");
		add("lastUpdatedBy");
		add("createDate");
		add("lastUpdateDate");
		add("routeCode");
		add("cycleCode");
		add("servicePointName");
		add("criticality");
		add("costcenterId");
		add("costCenterName");
		add("workOrderGLGroupId");
		add("workOrderGLGroupName");
		add("addressId");
	}};

	public static List<String> getCustomerPremiseSPProjectionList = new ArrayList<String>() {{
		add("id");
		add("servicePointId");
		add("customerId");
		add("customerName");
		add("customerPremiseId");
		add("customerPremiseName");
		add("fromDate");
		add("toDate");
		add("userDefined");
	}};
	public static List<String> resourceAssignmentProjectionList = new ArrayList<String>() {
		{
			add("id");
			add("resourceId");
			add("assignmentType");
			add("assignmentId");
			add("certificationNumber");
			add("certificationExpiryDate");
			add("certifiedBy");

		}
	};

	public static  List<String> assetRelationshipsPRList = new ArrayList<String>(){{
		add("assetId");
		add("assetName");
		add("id");
		add("assignedToId");
		add("assignedToName");
		add("relationshipEntity");
		add("relationshipType");
		add("ownerShipPercentage");
		add("active");
	}};

	public static  List<String> tenantProjections = new ArrayList<String>(){{
		add("id");
		add("name");
		add("description");
		add("addressStyle");
		add("sessionTimeout");
		add("enableCostAccounting");
		add("isAIEnabled");
		add("aiThreadInterval");
		add("tabName");
		add("approvalNotificationTypes");
		add("udaDualMaintenance");
		add("entityRowLimits");
		//add("skipEntityFieldsOnUpdate");
		add("defaultRowLimit");
		add("enableSMSService");
		add("enableEmailService");
		add("globalSearchMaxRecordsDisplay");
		add("enableDataSecurity");
		add("enableLandedCostCalculationAtLineLevel");
		//add("globalSearchEntitiesList");

		//Inventory/Purchase
		add("enableAutomaticPOCreation");
		add("enableAutomaticInventoryOnHandsBackup");
		add("daystoGeneratePOs");
		add("noOfDaysAllowedForBDT");
		add("lastInventoryHistoryBatchRunDate");
		add("usePrimaryQtyForStoreLedger");

		//Integration
		add("lastHadoopArchiveDate");
		add("integrationServerURL");
		add("integrationStatusUpdateAPI");
		add("integrationOrderCompletionAPI");
		add("integrationMeterValidationAPI");
		add("integrationCreateNewTaskAPI");
		add("olapUserName");
		add("olapPassword");
		add("olapExtKey");
		add("enableOAFields");

		//FSM
		add("enableAutomaticWOCreation");
		add("splitMultiDayWOs");
		add("showCustomerNameInAlertsAndExceptions");
		add("childWOIdDelimiter");
		add("isEnableWorkOrderHistory");
		add("createFirstChildJobOnApprove");
		add("blockTravelTimeInQuota");
		add("lwPrtyBlockBy");
		add("hideCrewCalendarInDC");
		add("hideOrgHierarchyInDC");
		add("clockOutPrevTimeLogEntry");
		add("createTimeCardsAutomatically");
		add("workTypes");
		add("isTruckBasedInventory");
		add("availabilityThreshold");
		add("enableAutomaticExceptionCounting");
		add("heartBeatIntervalForCrewLocHistory");
		add("workOrderProjListForCrewLocHistory");

		//Contract/Billing
		add("autoCreateProjectForApprovedContract");
		add("salesRatePriceListName");
		add("daystoGenerateWOs");
		add("enableAutomaticInvoicing");
		add("enableExceptionsSummary");
		add("enablePnL");
		add("enableLaborAccounting");
		add("laborAccountingRule");
		add("showOrderDetails");
		add("daysAheadtoGenerateAPInvoice");
		add("autoApproveFixedFeeInvoice");
		add("recurringInvoiceHookClassName");
		add("recurringInvoicePreHookMethodName");
		add("recurringInvoicePostHookMethodName");
		add("enableGroupChildforAdhocWorkInvoice");
		add("enableServiceContractValidations");
		add("invoiceHeaderGroupForContracts");
		add("invoiceLineGrainForContracts");
		add("invoiceHeaderGroupForAdhocWorkOrders");
		add("invoiceLineGrainForAdhocWorkOrders");
		add("glEntriesMaxRetryCount");
		add("noOfDaysToRetainData");
		add("reviewRequiredContractInvoicingBillingTypes");
		add("reviewRequiredAdhocWOInvoicingBillingTypes");
		
		//EAM
		add("pmOdometerThresholdInMiles");
		// asset location hierarchy level
		add("capacityBuildHorizon");
		add("defaultResourceCalendarId");
		add("defaultAssetCalendarId");
		add("alertUser");
		add("alertUserPassword");
		add("showDescriptionInDropdown");
		add("enableGLPostingForACR");
		add("maxOnlineQueryRecords");
		add("maxDownloadableRecords");
		add("generateGLAfterWoCompletion");
		add("generateGLForLabor");
		add("geoServiceProvider");
		add("maxLocationHierarchyLevel");
		add("maxAllowedSplitsForWorkOder");
		//CS0048108 || PM-542 : Aero - Asset: Manufacturer model and make dropdown changes
		add("isMakeModelHierarchyEnabled");
	}};


	public static List<String> serviceCycleProjectionList = new ArrayList<String>() {{
		add("id");
		add("cycleNumber");
		add("sourceCycleId");
		add("cycleCode");
		add("cycleDate");
		add("description");
		add("downloadDate");
		add("scheduledReadDate");
		add("active");
		add("createdBy");
		add("createDate");
		add("lastUpdateDate");
		add("lastUpdatedBy");
	}};

	public static List<String> serviceRouteProjectionList = new ArrayList<String>() {{
		add("id");
		add("routeNumber");
		add("routeCode");
		add("routeType");
		add("description");
		add("cycleCode");
		add("active");
		add("createdBy");
		add("createDate");
		add("lastUpdateDate");
		add("lastUpdatedBy");
	}};

	public static List<String> workOrderBatchProjectionList = new ArrayList<String>() {{
		add("id");
		add("batchId");
		add("orgId");
		add("orgName");
		add("cycleCode");
		add("active");
		add("routeCode");
		add("batchStatus");
		add("plannedCloseDate");
		add("actualCloseDate");
		add("openOrdersCount");
		add("closedOrdersCount");
		add("completedOrdersPercentage");

	}};

	public static List<String> workOrderStagingProjectionList = new ArrayList<String>() {{
		add("id");
		add("sourceWorkOrderId");
		add("assetId");
		add("assetNumber");
		add("customerId");
		add("customerName");
		add("workOrderBatchId");
		add("servicePointId");
		add("userDefined.assetSerialNumber");
		add("userDefined.address");
	}};

	public static List<String> workPlans = new ArrayList<String>() {{
		add("id");
		add("workPlanId");
		add("sourceWorkPlanId");
		add("active");
		add("workPlanName");
		add("workPlanNumber");
		add("activityTypeId");
		add("activityTypeCode");
		add("assetCategoryId");
		add("assetCategorySourceCode");
		//add("assetCategory");
		add("surveyMap");
		add("createdBy");
		add("lastUpdatedBy");
		add("createDate");
		add("lastUpdateDate");
	}};

	public static List<String> workPlanEstimates = new ArrayList<String>() {{
		add("id");
		add("workPlanId");
		add("active");
		add("estimateNumber");
		add("estimateType");
		add("businessRoleId");
		add("businessRoleName");
		add("resourceCategoryId");
		add("resourceCategoryName");
		add("itemId");
		add("itemName");
		add("itemGroup");
		add("quantity");
		add("UOM");
		add("extendedAmount");
		add("unitCost");
		add("remarks");
		add("sequence");
		add("itemDescription");
		add("numberOfResources");
		add("userDefined.itemCode");
		add("quantityUOM");
		add("numberOfItems");
		add("assetItemName");
		add("assetItemId");
		add("sourceWorkPlanId");
		add("requiredForScheduling");
	}};

	public static List<String> workPlanInstructions = new ArrayList<String>() {{
		add("id");
		add("workPlanId");
		add("workPlanName");
		add("workPlanInstructionNumber");
		add("instructionType");
		add("instructions");
		add("fileURL");
		add("navigateLink");
		add("navigateDashboardId");
		add("navigateDashboardName");
		add("navigatePageId");
		add("navigatePageName");
		add("sequence");
		add("active");
	}};

	public static List<String> workOrderEstimates = new ArrayList<String>() {{
		add("id");
		add("workOrderId");
		add("workOrderType");
		add("sourceWorkOrderId");
		add("activityTypeId");
		add("activityTypeCode");
		add("estimateType");
		add("businessRoleId");
		add("businessRoleName");
		add("resourceCategoryId");
		add("resourceCategoryName");
		add("itemId");
		add("itemName");
        add("userDefined.itemCode");
        add("itemGroup");
		add("quantity");
		add("UOM");
		add("extendedAmount");
		add("estimateNumber");
		add("unitCost");
		add("remarks");
		add("sequence");
		add("itemDescription");
		add("numberOfResources");
		add("active");
	}};

	public static List<String> workOrderInstructions = new ArrayList<String>() {{
		add("id");
		add("workOrderId");
		add("sourceWorkOrderId");
		add("instructionType");
		add("instructions");
		add("fileURL");
		add("navigateLink");
		add("navigateDashboardId");
		add("navigateDashboardName");
		add("navigatePageId");
		add("navigatePageName");
		add("sequence");
		add("active");
	}};

	public static List<String> assignedSurveyInfo = new ArrayList<String>() {{
		add("id");
		add("workOrderId");
		add("sourceWorkOrderId");
		add("activityTypeId");
		add("activityTypeName");
		add("surveyName");
		add("surveyId");
		add("isMandatory");
		add("active");
		add("sequence");
	}};

	public static List<String> surveyResponse = new ArrayList<String>() {{
		add("id");
		add("workOrderId");
		add("sourceWorkOrderId");
		add("activityTypeId");
		add("activityTypeName");
		add("surveyName");
		add("surveyId");
		add("assetId");
		add("assetName");
		add("active");
	}};

	public static List<String> assetBatchTransactionPro = new ArrayList<String>() {{
		add("id");
		add("batchId");
		add("transactionType");
		add("transactionDate");
		add("referenceNumber");
		add("batchStatus");
		add("toAssetStatus");
		add("toInternalStatus");
		add("toEntity");
		add("toEntityId");
		add("active");
		add("toEntityName");
		add("toEntityType");
		add("toEntityParentId");
		add("toEntityParentName");
		add("sourceWorkOrderId");
		add("workOrderId");
		add("createDate");
		add("createdBy");
		add("lastUpdateDate");
		add("lastUpdatedBy");
	}};
	
	public static List<String> completedWoProjectList = new ArrayList<String>() {
		{
			add("id");
			add("sourceWorkOrderId");
			add("masterWorkOrderId");
			add("completionDate");
		}
	};
	public static List<String> premiseProjectionList = new ArrayList<String>() {
		{
			add("id");
			add("_id");
			add("customerId");
			
		}
	};
	
	public static List<String> assetHistoryProjectionList = new ArrayList<String>() {
		{
			add("id");
			add("_id");
			add("sourceWorkOrderId");
			add("customerName");
			add("dueDate");
			add("completionDate");
			add("orgCategory");
			add("sourceWorkOrderType");
			add("maintenanceLineId");
			add("maintenanceScheduleLineNumber");
			add("customerAddress");
			add("closeReason");
			add("assignedCrewName");
			
		}
	};
	public static List<String> exeWOProjectionListexeWOProjectionList;
}

