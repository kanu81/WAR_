package com.es.surfbi.util;

import com.fcs.surfbi.generic.ws.client.dto.Config;

public class ResourceURLs {
	
	public static String defaultTimeZone = "America/Los_Angeles";
	public static final String organizations = "organization";
	public static String INTERNAL_SERVER_ERROR = "Internal Server Error";
	public static final String PROMPT_DELIMITER="::`::";
	public static Integer defaultFSMTenant = 303;
	public static Integer limit500 = 500;
	public static String profileUrl = "https://cuatmobile.kloudgin.com/ESCloud/";
	public static String contact = "contact";
	public static String customerpremises = "customerpremises";
	public static final String costGuardAPIPath = "KGCGOutbound/api/idicg";
	public static final String costGuardDrop = costGuardAPIPath+"/drop";
	public static final String costGuardDropStatus = costGuardAPIPath+"/dropstatus";
	public static final String costGuardInstall = costGuardAPIPath+"/install";
	public static final String costGuardInstallStatus = costGuardAPIPath+"/installstatus";
	public static final String costGuardBreakFixCreateJournal = costGuardAPIPath+"/breakfix/createJournal";
	public static final String costGuardBreakFixTicket = costGuardAPIPath+"/breakfix/ticket";
	public static final String costGuardInstallDatetTime= costGuardAPIPath+"/install/installdatetime";
	public static String errorlog = "errorlog";
	public static String auditlog = "auditlog";
	public static String updateWorkOrder = "workorderv3/#workorder#";
	public static String getCrewDetails = "crew/#crew#/";
	public static final String additionalMinutes = "businessservices/addmintues";
	public static String customer = "customer";
	public static String profile = "user/userinfo";
	public static String userInfo = "user/userinfo";
	public static String crew = "crew";
	public static String vehicleusagelog = "vehicleusagelog";
	public static String getCrewAssigments = "crew/assignment";
	public static String crewResAssoc = "crewResourceAssociation";
	public static String crewAssignment = "crew/#crew#/assignment";
	public static String createHeartBeatInfo="businessservices/heartbeat";
	public static String updateHeartBeatInfo = "crew/heartbeat";
	public static String resourceQuery = "{\"filterBy\": { \"collaborationIdList.adUserId\": \"#ADUsername#\" ,\"tenantId\":#tenantId#}}";
	public static String resource = "person";
	public static String getCrewResAssocByUserName = "crewResourceAssociation/resourceName/#userName#";
	public static String crewTimelog = "crew/timelog";
	public static String crewSummary = "crew/#crew#/status";
	public static String crewSummaryForSupervisorDashboard = "crew/#crew#/statuslastreceived";
	public static final String DWB_DELIMITER="::`::";
	public static String capacityAllocation = "capacityallocation";
	public static String getHeartBeat = "crew/heartbeat" ;
	public static String plan = "crew/#crew#/plan" ;
	public static String timeCard = "timecard";
	public static String getCrews = "crew";
	public static String crewAssignmentBulk = "crew/assignment";
	public static String authrole = "user/authrole";
	public static String crewResource = "crewResourceAssociation/crewResources";
	public static String resourceDetails = "person/#personId#";
	public static String crewsSummaryForSupervisorDashboard = "crew/statuslastreceived/getList";
	public static String workorder = "workorder";
	public static String workorderv3 = "workorderv3";
	public static String masterWorkorder = "masterworkorder";
	public static String WORKORDER_GETLIST = "workorder/getList";
	public static String getWorkOrderBOMComponent = "workorderv2/#workorder#/bom";
	public static String planorganization = "planorganization";
	public static String activitytype = "activitytype";
	public static final String asset = "asset";
	public static String notificationsHistory = "notificationshistory";
	public static final String first_notice = "1st Notice";
	public static final String second_notice = "2nd Notice";
	public static final String shutoff_notice = "Shutoff Notice";
	public static Integer limitCount = 500;
	public static String workorderTransaction = "workorder/transaction";


	
	
	public static Integer getTenantId(Config config){
		Integer tenantId = defaultFSMTenant;
		if(config != null && config.getExternalTenant() != null && !"".equalsIgnoreCase(config.getExternalTenant()) ){
			try{
				tenantId = Integer.parseInt(config.getExternalTenant());
			}catch(Exception e){
				e.printStackTrace();
				tenantId = defaultFSMTenant;
			}
		}
		return tenantId;
	}
}
