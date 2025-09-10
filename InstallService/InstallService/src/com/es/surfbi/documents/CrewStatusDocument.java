package com.es.surfbi.documents;

import com.es.surfbi.enums.AvailabilityStatus;

public class CrewStatusDocument  extends  BaseDocument {

  public String crewId;
  public String resourceId;

  public String resourceName;
  public String tenantId;
  public String currentStatus;
  public DateTemplate currentDate;
  public String currentShiftTimeLogId;
  public String currentTimeLogId;
  public String currentWorkOrderId;
  public Integer plannedTasks;
  public Integer completedTasks;
  public Long totalMileage;
  public Long totalTimeClocked;
  public Long travelTimeClocked;
  public Long activityTimeClocked;
  public LocationDocument crewLocation;
  public AvailabilityStatus availabilityStatus;
  
  public String getCurrentStatus(){
	  return (currentStatus == null ? "Shift not started": currentStatus);
  }
}
