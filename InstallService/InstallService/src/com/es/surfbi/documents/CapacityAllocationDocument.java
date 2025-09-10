package com.es.surfbi.documents;

import java.util.List;

/**
 * Created by vporeddy on 09-02-2016.
 */
public class CapacityAllocationDocument extends BaseDocument {
 
	public String orgId;
    public String orgName;
    public String activityTypeId;
    public String sourceActivityTypeCode;
    public String date; // Day in YYYY-MM-DD for sorting purposes
    public String slot;
    public Integer allottedAppointmentMins;
    public Integer bookedAppointmentMins;
    public List<ALLCapacityAllocation> allCapacityAllocation; // Nested Object, not a separate table
    public Boolean isCurrent;
    public String dateRangeStartDate;
    public Integer noOfDays;
    public String quotaType;
	public String category;
	public String operatingAreaId;
}
