package com.es.surfbi.documents;

import java.util.ArrayList;
import java.util.HashMap;

import com.es.surfbi.enums.WorkType;



public class ResourcePersonDocument extends BaseDocument {

	public String getCrewId() {
		return crewId;
	}

	public void setCrewId(String crewId) {
		this.crewId = crewId;
	}

	public String userName;
	public String firstName;
	public String lastName;
	public String middleName;
	public String primaryContactNumber;
	public String secondaryContactNumber;
	public String emailId;
	public String jobCode;
	public String position;
	public HashMap<String, String> collaborationIdList;
	public String hiringDate;
	public String terminationDate;
	public String status;
	public String sourceResourceId;
	public Double efficiency;
	public String homeLocationId;
	public String startLocationId;
	public String endLocationId;
	public String shiftCalendarTemplateId;
	public String crewId;
	public String orgId;
	public String empId;
	public String assignedDepotId;
	public ArrayList<String> assignedRoles;
	public ArrayList<String> activityTypeExclusions;
	public String resourceRatePerHour;
	public ArrayList<String> assignedCrewIds;
	public ArrayList<String> assignedOrgIds;
	public String defaultMaterialAccount;
	public String defaultResourceAccount;
	public String defaultOverheadAccount;

	public String resourceId;
	public String departmentId;
	public String profileImage;
	public ArrayList<String> assignedSkills;
	public String resourceCategory;
	public Boolean isContractEmployee;
	public String backFlowDefaultTestKitNo;
	public String showInTestersList;
	
	public String calendarEventId;
    public WorkType workType;
    public String fromTime;
    public String toTime;
    public String date;

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getName() {
		String employeeName = "";
		employeeName += lastName + ", " + firstName;

		return employeeName;
	}

}
