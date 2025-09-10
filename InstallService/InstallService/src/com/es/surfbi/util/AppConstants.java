package com.es.surfbi.util;

public interface AppConstants {
	int IDI_WORKITEMSTATUSID_COMPLETED=3;
	String METER_NAME = "meterName";
	String SPLIT_DELIMETER = "#";
	String EMPTY_STRING = "";
	String METER_ID = "meterId";
	String ASSET_NAME = "assetName";
	String QUERY_APPENDER = "?query=";
	String JSON_LIST = "list";
	String TAG_NAME = "tagName";
	String METER_VALUE = "readingValue";
	Integer METER_HISTORY_LIMIT = 200;
	String FROM_DATE = "fromDate";
	String TO_DATE = "toDate";
	String ISO_MAX_TIME = "T24:59:59";
	String ISO_T_DELIMETER = "T";
	String HYPEN = "-";
	String MSG = "msg";
	
	/*
	 * Dynamic Writeback properties
	 */
	String DW_GROUP = "group";
	String DW_QUESTION_ID = "questionId";
	String DW_LABLE_NAME = "lableName";
	String DW_LABLE_VALUE = "lableValue";
	String DW_CONTROL_TYPE = "controlType";
	String DW_MANDATORY = "mandatory";
	String DW_EDITABLE = "editable";
	String DW_HIDDEN = "hidden";
	String DW_OPTIONS = "options";
	String NO = "N";
	String YES = "Y";
	String CONTROL_TYPE_LABLE = "label";
	String CONTROL_TYPE_DROPDOWN = "Dropdown";
	String LAST_UPDATED_DATE = "lastUpdateDate";
	String DESC_ORDER = "DESC_ORDER";
	String DW_SPLIT_OPERATOR = "@@";
	String METHOT_POST = "POST";
	String METHOD_PUT="PUT";
	String DW_CUSTOM_ATTR_SHIFT_STATUS = "customAttributeShiftStatus";
	String SHIFT_NOT_STARTED = "Shift not started";
	String NOT_AVAILABLE = "N/A";
	
	/*
	 * Dynamic Writeback Lables
	 */
	String LABLE_NAME_RESOURCE_NAME = "Resource Name";
	String LABLE_NAME_CREW = "Crew";
	String LABLE_NAME_SHIFT_STATUS = "Shift Status";
	String LABLE_NAME_WO_NUMBER = "Current WorkOrder Number";
	String LABLE_NAME_WO_DESC = "Current Workorder Description";
	String LABLE_NAME_WO_STATUS = "Current Workorder Status";
	String LABLE_NAME_WO_ID = "WorkOrder Id";
	String LABLE_NAME_CREW_ID = "Crew Id";
	String LABLE_NAME_CURRENT_ADDRESS = "Current Address";
	
	/*
	 * Mange Shift Properties
	 */
	String MANAGE_SHIFT_SHIFT_STATUS = "shiftStatus";
	String MANAGE_SHIFT_WO_NUMBER = "woNumber";
	String MANAGE_SHIFT_WO_DESC = "currentWODescription";
	String MANAGE_SHIFT_WO_STATUS = "currentWOStatus";
	String MANAGE_SHIFT_WO_ID = "workOrderId";
	String MANAGE_SHIFT_CREW_ID = "crewId";
	String MANAGE_SHIFT_RESOURCE_ID = "resourceId";
	String MANAGE_SHIFT_CURRENT_ADDRESS = "customerAddress";
	String MANAGE_SHIFT_TECH_USER_NAME = "techUserName";
	String MANAGE_SHIFT_CREW_NAME = "crewName";
	String MANAGE_SHIFT_RESOURCE_NAME = "resourceName";
	String MANAGE_SHIFT_IS_MULTI_CREW = "isMultiCrew";
	String SHIFT_ENDED = "Shift Ended";
	String IS_MULTI_CREW_START = "ismultiCrewStart";
	String IS_SINGLE_CREW_START = "isSingleCrewStart";
	
	/*
	 * crew Tasks
	 */
	String TASKS_CUSTOMER_NAME = "customerName";
	String TASKS_CREW_ID = "crewId";
	String DEMAND_ID = "demandId";
	String TASKS_WORK_TYPE = "workType";
	String TASKS_CREW_FO_STATUS = "crewFOStatus";
	String TASKS_RESOURCE_ID = "resourceId";
	String TASKS_TASK_ID = "taskId";
	String TASKS_TASK = "task";
	String TASKS_SERVICE_ACTIVITY = "serviceActivity";
	String TASKS_TASK_STATUS = "taskStatus";
	String TASKS_SCHEDULED_TRAVEL_DATE = "ScheduledTravelDate";
	String TASKS_PLAN_ID = "planId";
	String TASKS_START_END = "startAndEnd";
	String TASKS_CUSTOMER_NAME_ADDRESS = "customerNameAddress";
	String TASKS_RESOURCE_NAME = "resourceName";
	String TASKS_CREW_NAME = "crewName";
	String TASKS_SOURCE_WO_TYPE = "sourceWorkOrderType";
	String SEPERATOR = " - ";
	String WORK_ORDER_ID = "workOrderId";
	String CLOCK_ACTIVITY = "Clock Activity";
	String CLOCK_TRAVEL = "Clock Travel";
	String CLOCK_ACTIVITY_FIELD = "clockActivity";
	String CLOCK_TRAVEL_FIELD = "clockTravel";
	String TASKS_CUSTOMER_ADDRESS = "customerAddress";
	
	String START_ACTIVITY = "Start Activity";
	String START_TRAVEL = "Start Travel";
	String ABORT = "Abort";
	String END_ACTIVITY = "End ACTIVITY";
	String ON_HOLD = "OnHold";
	String START_ACTIVITY_FIELD = "startActivity";
	String START_TRAVEL_FIELD = "startTravel";
	String ON_HOLD_FIELD = "onHold";
	String ABORT_FIELD = "abort";
	String END_ACTIVITY_FIELD = "endActivity";
	String SEPERATOR_COMA = ",";
	String TASKS_DESCRIPTION = "description";
	String ORG_NAME = "orgName";
	String ORGANIZATION = "Organization";
	String SOURCE_WO_ID = "sourceWorkOrderId";
	String TRANSACTION_TYPE = "transactionType";
	String TRANSACTION_TYPE_COMPLETED = "COMPLETION";
	String TRANSACTION_TYPE_PENDING_COMPLETION = "PENDING_COMPLETION";
	String CUST_NAME = "customerName1";
	String TYPE_BREAK = "Break";
	String REMARKS = "remarks";
	String CLOSING_REASON ="closingReason";
	String ACTION_TAKEN_CODE ="actionTakenCode";
	String ISSUE_CODE ="issueCode";
	String DW_ACTUAL_ANSWER = "actualValue";
	String IS_TASK_COMPLETE = "isTaskComplete";
	String TASK_YES = "Yes";
	String TASK_COMPLETE= "COMPLETE";
	String TASK_INCOMPLETE= "INCOMPLETE";
	String TASK_PENDING_COMPLETION= "PENDINGCOMPLETION";
	String TRANSACTION_TYPE_INCOMPLETED = "INCOMPLETION";
	String UPDATE_FAILURE_MSG = "FAILED TO SUBMIT";
	String CLOCK_OUT_TRAVEL = "Clock out Travel";
	String CLOCK_OUT_TRAVEL_FIELD = "clockOutTravel";
	String CLOCK_OUT_ACTIVITY = "Clock out Activity";
	String CLOCK_OUT_ACTIVITY_FIELD = "clockOutActivity";
	String SHIFT_TRAVEL_IN_PROGRESS = "Travel in progress";
	String SHIFT_TRAVEL_ENDED = "Travel Ended";
	String SHIFT_ACTIVITY_IN_PROGRESS = "Activity in Progress";
	String SHIFT_ACTIVITY_ENDED = "Activity Ended";
	String TASK_ENROUTE = "Enroute";
	String ABORT_REASON = "abortReason";
	String COMPLETION_REASON = "completionReasons";
	String IN_COMPLETION_REASON ="incompletionReasons";
	String START_BREAK = "Start Break";
	String START_BREAK_FIELD = "startBreak";
	String END_BREAK = "End Break";
	String END_BREAK_FIELD = "endBreak";
	String IMAGE_NAME="image";
	String QUANTITY_USED = "quantityUsed";
	
	
	String COMPLETION_DELIMITER = "_";
    String COMPLETION_TAB_NAME = "Completion";
    String SURVEY_QID_STARTS_WITH = "SRVYQID";
    String COMPLETION_QID_STARTS_WITH = "CMPLTNQID";
    String COMPLETION_WORK_ORDER_ID = "workOrderId";
    String COMPLETION_CREW_ID = "crewId";
    String COMPLETION_ASSET_ID = "assetId";
    String COMPLETION_QUESTION_TEXT = "Is Task Complete";
    String COMP_REASON_QUESTION_TEXT = "Completion Reason";
    String INCOMP_REASON_QUESTION_TEXT = "Incompletion Reason";
    String REMARKS_QUESTION_TEXT = "Remarks";
    String QUANTITY_USED_TEXT = "Quantity Used";
    String ACTION_TAKEN_QUESTION_TEXT = "Action Taken Code";
    String ISSUE_CODE_QUESTION_TEXT = "Issue Code";
    String REVIEW_QUESTION_TEXT = "Review Required ?";
    String COMPLETION_VALUE = "Yes";
    String INCOMPLETION_VALUE = "No";
	String IS_MULTI_SURVEYS = "isMultiSurveys";
	String COMPLETE_STATUS = "completeStatus";
}
