package com.es.surfbi.documents;

public class NotificationsHistoryDocument extends BaseDocument {
	public String entityType; // WorkOrder
	public String entityId;
	public String entityValue;
	public String notificationDate;
	public String eventType; // Store the Notification Name here
	public String content; // Email Content that can be stored
	public String fileURL; // PDF Link that we can store
	public String user; // comma seperated email ids in case of Multiple
	public Boolean isSent; // Flag to store whether the Notification is sent to
							// the Customer or not

	// Back Flow Specific Fields
	public String dueDateBefore; // Added to Store the Work Order's Due Date
									// before the Letter Generation - Date
									// format - yyyy-MM-dd
	public String dueDateAfter; // Added to Store the Work Order's Due Date
								// after the Letter Generation - Date format -
								// yyyy-MM-dd

	public String newDueDate;
	public String entityName;

}
