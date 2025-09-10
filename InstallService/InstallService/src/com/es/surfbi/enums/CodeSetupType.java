package com.es.surfbi.enums;

import java.util.ArrayList;
import java.util.Collections;

public enum CodeSetupType {

	ABORT_REASON("Abort Reason"),
	ACCESS_TYPE("Access Type"),
	ACTION_TAKEN_CODE("Action Taken Code"),
	ACTIVITY_CATEGORY("Activity Category"),
	ACTIVITY_TYPE_REMARK("Activity Type Remarks"),
	AP_TERM_NAME("AP Term Name"),
	AR_TERM_NAME("AR Term Name"),
	ASSET_STATUS("Asset Status"),
	ASSET_CATEGORY1("Asset Category"),
	//ASSET_CATEGORY2("Asset Sub Category"),
	ASSET_FINANCIAL_TYPE("Asset Financial Type"),
	ASSET_WARRANTY_TYPE("Asset Warranty Type"),
	BANDWIDTH("Bandwidth"),
	BILLING_TYPE("Billing Type"),
	BOM_CATEGORY("BOM Category"),
	BREAK_CATEGORY("Break Category"),
	CERTIFICATION_LEVEL("Certification Level"),
	COMPLETION_COMMENT("Completion Comment"),
	//COMPLETION_COMMENT("COMPLETION_COMMENT"),	
	COMPLETION_TIME_UNIT("Completion Time Unit"),
	CONTACT_TYPE("Contact Type"),
	COST_METHOD("Cost Method"),
	CUSTOM_SLA_REASON("Custom SLA Reason"),
	CUSTOMER_CATEGORY("Customer Category"),
	CUSTOMER_TYPE("Customer Type"),
	DELIVERY_LOCATION("Delivery Location"),
	DEPARTMENT("Department"),
	DISTRIBUTION_LIST("Distribution List"),
	EMAIL_DL("Email Distribution List"),
	EXPEDITE_REASON("Expedite Reason"),
	FailureCode("Failure Code"),
	HAZARDOUS_CATEGORY("Hazardous Category"),
	INCOMPLETION_COMMENT("Incompletion Comment"),
	INITIATIVE_CATEGORY("Initiative Category"),
	ISLAND("Island"),
	ISSUE_CODE("Issue Code"),
	ITEM_CATEGORY("Item Category"),
	ITEM_STATUS("Item Status"),
	ITEM_TAX_GROUP("Item Tax Group"),
	JEOP_REASON_CODE("JEOP Reason Code"),
	MISC_ESTIMATES_CLASS("Miscellaneous Estimates Class"),
	NOTE_CATEGORY("Note Category"),
	NOTE_TYPE("Note Type"),
	OVERALL_MATERIAL_STATUS("Overall Material Status"),
	OWNERSHIP_TYPE("Ownership Type"),
	PARKING_COMPANIES("Parking Companies"),
	PCAT_CODE("PCAT Code"),
	PLANT_CODE("Plant Code"),
	PRODUCT_LINE("Product Line"),
	PROJECT_CATEGORY("Project Category"),
	PROJECT_STATUS("Project Status"),
	PROJECT_TYPE("Project Type"),
	PROPERTY_TYPE("Property Type"),
	REGION("Region"),
	RELATIONSHIP_TYPE("Relationship Type"),
	RESOURCE_TASK_CATEGORY("Resource Task Category"),
	SHIPPING_METHOD("Shipping Method"),
	SOURCE_SYSTEM("Source System"),
	TAX_GROUP("Tax Group"),
	TERRITORY("Territory"),
	VEHICLE_TYPE("Vehicle Type"),
	VENDOR_TYPE("Vendor Type"),
	WAREHOUSE("Warehouse"),
	WORKORDER_PROGRESS("Workorder Progress"),
	WORKORDER_STATUS("Workorder Status"),
	EVENT_BASED_VALUES("Event Based"),
	DOCUMENT_TYPE("Document Type"),
	  DOCUMENT_CATEGORY("Document Category"),
	  DIVERSITY("Diversity"),
	VENDOR_CATEGORY("Vendor Category"),
	TIME_ZONE("Time Zone"),
	LOB("Line Of Business"),
	WORK_CATEGORY("Crew Calendar Sub Category"),
	CREW_CATEGORY("Crew Category"),
	BUILDING("Building"),
	CANCELLATION_REASON("Cancellation Reason"),
	DRAFT_BUCKET("Draft Bucket"),
	FLOOR("Floor"),
	STATUS_CODE("Status Code"),
	NUMBER_OF_YEARS("Number of Years"),
	NUMBER_OF_CREWS("Number of Crews"),
	NUMBER_OF_EMPLOYEES("Number of Employees"),
	INTERACTION_TYPE("Interaction Type"),
	EQUIPMENT_TYPE("Equipment Type"),
	SURVEY_INSTRUCTION("Survey Instruction"),
	// OPERATION_TYPE("Operation Type"),
	// APPROVAL_TYPE("Approval Type"),
	PROBLEM_TYPE("Problem Type"),
	SERVICE_TYPE("Service Type"),
	VEHICLE_MODEL("Vehicle Model"),
	VEHICLE_MAKE("Vehicle Make"),
	VEHICLE_GARAGE_CODE("Vehicle Garage Code"),
	VEHICLE_BOOM_TYPE("Vehicle Boom Type"),
	TIMECARD_SEGMENT1("Segment1"),
	TIMECARD_SEGMENT2("Segment2"),
	TIMECARD_SEGMENT3("Segment3"),
	TIMECARD_SEGMENT4("Segment4"),
	TIMECARD_SEGMENT5("Segment5"),
	WORK_ORDER_TYPE("Work Order Type"),
	CASE_STATUS("Case Status"),
	RESOURCE_CATEGORY("Resource Category"),
	PO_RETURN_REASON("PurchaseOrder Return Reason"),
	ASSET_MANUFACTURER("Asset Manufacturer"),
	ASSET_MAKE("Asset Make"),
	ASSET_MODEL("Asset Model"),
	ASSET_ORIENTATION("Asset Orientation"),
	ASSET_CLASSIFICATION("Asset Classification"),
    	ASSET_SIZE("Asset Size"),
    	ASSET_LEAD_RULE("Asset Lead Rule"),
	ASSET_RELATIONSHIPS("Asset Relationships"),
	NOTIFICATION_EVENT_TYPE("Notification Event Type"),
	WORK_ORDER_CATEGORY("Work Order Category"),
	WORKORDER_SUB_STATUS("WorkOrder Sub Status"),
	PM_CATEGORY("PM Category"),
	WEATHER_STATION_CODE("Weather Station Code"),
	WEP_CATEGORY("WEP Category");
	
	

	  private String mName;

	  private CodeSetupType(String name) {
	    this.mName = name;
	  }

	public String getName() {
		return this.mName;
	}

	public static CodeSetupType getEnum(String value) {
		CodeSetupType codeSetupType = null;
		for (CodeSetupType type : CodeSetupType.values()) {
			if (type.mName != null && value.equalsIgnoreCase(type.mName))
				codeSetupType = type;
		}
		return codeSetupType;
	}
	
	public static CodeSetupType[] getSortedValues(){ 
		int n = CodeSetupType.values().length;
		CodeSetupType[] codetypes = new CodeSetupType[n];
		ArrayList<String> list = new ArrayList<String>();
		for (CodeSetupType type : CodeSetupType.values()) {
			list.add(type.getName());
		}
		Collections.sort(list, String.CASE_INSENSITIVE_ORDER);
		for (int i = 0; i < list.size(); i++) {
			codetypes[i] = CodeSetupType.getEnum(list.get(i));
		}
		return codetypes;
	}
}
