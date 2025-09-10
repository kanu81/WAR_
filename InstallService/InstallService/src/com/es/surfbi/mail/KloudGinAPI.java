package com.es.surfbi.mail;

import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.json.JsonArray;
import javax.json.JsonObject;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;import org.slf4j.LoggerFactory;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import com.es.surfbi.dao.DataAccessFactory;
import com.es.surfbi.dao.IQueryConstants;
import com.es.surfbi.dao.impl.BsCrewTaskDAOImpl;
import com.es.surfbi.dao.impl.CapacityAllocationDAOImpl;
import com.es.surfbi.dao.impl.OrganizationsImpl;
import com.es.surfbi.dao.impl.WorkOrderDAOImpl;
import com.es.surfbi.documents.ContactsDocument;
import com.es.surfbi.documents.CustomerPremisesDocument;
import com.es.surfbi.documents.OrganizationDocument;
import com.es.surfbi.documents.WorkOrderDocument;
import com.es.surfbi.dto.FilterCriteria;
import com.es.surfbi.dto.FilterDTO;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.exception.ErrorCode;
import com.es.surfbi.util.APICalling;
import com.es.surfbi.util.AppConstants;
import com.es.surfbi.util.ConnectionManager;
import com.es.surfbi.util.DocumentFactory;
import com.es.surfbi.util.ESCloudException;
import com.es.surfbi.util.FSMAPIHelper;
import com.es.surfbi.util.ISODate;
import com.es.surfbi.util.Messages;
import com.es.surfbi.util.ResourceURLs;
import com.es.surfbi.util.SessionTokenHandle;
import com.fcs.surfbi.generic.ws.client.dto.Config;
import com.fcs.surfbi.generic.ws.client.dto.IntegrationLayerResponse;
import com.fcs.surfbi.generic.ws.client.dto.Request;
import com.fcs.surfbi.generic.ws.client.dto.Response;
import com.surfbi.dto.TenantDTO;


public class KloudGinAPI {
	private static final Logger mLogger = LoggerFactory.getLogger(KloudGinAPI.class);

	public static final String APPOINTMENT_ALL_DAY_SLOT_NAME = "ALL DAY";
	public static final Integer DEFAULT_APPOINTMENT_SLOT_START_HOUR = 8;
	public static final Integer DEFAULT_APPOINTMENT_SLOT_END_HOUR = 17;
	
	public static final String SQL_URL = "SQL_URL";
	public static final String SQL_USER_NAME= "SQL_USER_NAME";
	public static final String SQL_PASSWORD = "SQL_PASSWORD";
	public static final String ESCLOUD_SERVER_URL ="ESCLOUD_SERVER_URL";
	public static final String ISODateFormat = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";
	
	public static String getISODateFormat(String tenantId, String date, String inputDateFormat, String timeZone) {

        String outputDate = null;

        DateFormat inputdateFormat = new SimpleDateFormat(inputDateFormat);
        inputdateFormat.setTimeZone(TimeZone.getTimeZone(timeZone));
        try {
                Date appointmentdate = inputdateFormat.parse(date);

                String isoformat = ISODateFormat;
                DateFormat dateFormat = new SimpleDateFormat(isoformat);
                dateFormat.setTimeZone(TimeZone.getTimeZone(timeZone));

                outputDate = dateFormat.format(appointmentdate);

        } catch (Exception e) {
                mLogger.info( "Unable to Converted date ");
                outputDate = date;
                e.printStackTrace();
        }
        mLogger.info( "Converted date from " + date + " to iso format" + outputDate);
        return outputDate;
}
	
	public void cancelWorkOrder(String workOrderId,OneTimeURLDTO oneTimeURLObj){
		//String tenantName = getTenantNameFromTenantId(oneTimeURLObj.orgId +"");
		
		String tenantName = null;
		Map<String,String> tenantMap = getTenantIdNameMap();
		if(tenantMap!=null && tenantMap.containsKey(oneTimeURLObj.orgId +"")){
			tenantName = tenantMap.get(oneTimeURLObj.orgId +"");
		}
		System.out.println("tenantName ========" + tenantName);
		UserDTO userDTO = getUserDTO(tenantName);
		System.out.println("userDTO ========" + userDTO);
		mLogger.info("userDTO ==================: " + userDTO);
		Config config = new Config();
		config.setExternalTenant(userDTO.getInstallId());
		config.setUrl(userDTO.getFsmApiUrl());
		config.setTenantId(Integer.valueOf(userDTO.getInstallId()));
		config.setToken(userDTO.getToken());
		Request request = new Request();
		request.setParameter("workOrderId", workOrderId);
		
		WorkOrderDAOImpl workOrderDAOImpl = new WorkOrderDAOImpl();
		IntegrationLayerResponse resonse=	workOrderDAOImpl.cancelWorkOrder(request, config);
		if(resonse!=null && resonse.getResponseList()!=null){
			System.out.println(resonse.getResponseList().get(0).getStatusMsg());
		}
	}

	public IntegrationLayerResponse updateWOWithAppointment(Request request, Config config) {
		// {date=06-Apr-2019, slot=15:00:00 to 17:00:00,
		// workOrderId=827ca5b8c472b5ce47493bd9d08a626c, logicalPriority=P3}
		IntegrationLayerResponse response = new IntegrationLayerResponse();

		try {
			mLogger.info(">> updateWOWithAppointment-Params for updateWOWithAppointment : " + request.getParameters());

			String resource = ResourceURLs.updateWorkOrder;

			Map<String, String> filters = new HashMap<String, String>();

			String workOrderId = null;
			String date = null;
			String slot = null;
			String installDateNotes = "";
			if (request.getParameters().containsKey("workOrderId")
					&& request.getParameters().get("workOrderId") != null) {
				workOrderId = request.getParameters().get("workOrderId");
			}

			if (request.getParameters().containsKey("date") && request.getParameters().get("date") != null) {
				date = request.getParameters().get("date");
			}
			if (request.getParameters().containsKey("logicalPriority")
					&& request.getParameters().get("logicalPriority") != null) {
				filters.put("logicalPriority", request.getParameters().get("logicalPriority"));
			}

			if (request.getParameters().containsKey("slot") && request.getParameters().get("slot") != null) {
				slot = request.getParameters().get("slot");
			}
			
			if (request.getParameters().containsKey("InstallDateNotes") && request.getParameters().get("InstallDateNotes") != null) {
				installDateNotes = request.getParameters().get("InstallDateNotes");
				filters.put("installDateNotes", installDateNotes);
				
			}

			if (workOrderId != null && workOrderId.trim().length() > 0 && date != null && date.trim().length() > 0
					&& slot != null && slot.trim().length() > 0) {

				filters.put("id", workOrderId);
				filters.put("workOrderStatus", "Submitted");

				WorkOrderDocument wo = new WorkOrderDAOImpl().getWorkOrder(workOrderId, config);
				OrganizationDocument orgDoc = new OrganizationsImpl().getOrg(wo.orgId, config);
				if (orgDoc.allDayAppointmentSlotName == null || "".equals(orgDoc.allDayAppointmentSlotName))
					orgDoc.allDayAppointmentSlotName = APPOINTMENT_ALL_DAY_SLOT_NAME;
				if (orgDoc.appointmentSlotStartHour == null)
					orgDoc.appointmentSlotStartHour = DEFAULT_APPOINTMENT_SLOT_START_HOUR;
				if (orgDoc.appointmentSlotEndHour == null)
					orgDoc.appointmentSlotEndHour = DEFAULT_APPOINTMENT_SLOT_END_HOUR;
				if (slot != null && slot.equalsIgnoreCase(orgDoc.allDayAppointmentSlotName)) {
					slot = orgDoc.appointmentSlotStartHour + ":00:00 to " + orgDoc.appointmentSlotEndHour + ":00:00";
				}

				String split[] = slot.split(" to ");
				String startTime = split[0];
				String endTime = split[1];
				
				String installStartTime = "";
				String installEndTime = "";
				if (request.getParameters().containsKey("installStartTime") && request.getParameters().get("installStartTime") != null) {
					installStartTime = request.getParameters().get("installStartTime"); // 03:00 PM
					if(installStartTime != null && !installStartTime.isEmpty()) {
							startTime = getAssignedTimeFormat(installStartTime);
					}
					
				}
				if (request.getParameters().containsKey("installEndTime") && request.getParameters().get("installEndTime") != null) {
					installEndTime = request.getParameters().get("installEndTime");
					if(installEndTime != null && !installEndTime.isEmpty()) {
						endTime = getAssignedTimeFormat(installEndTime);
				}
				}
				
				mLogger.info( "ONe time url STart and End times for updating FSM: :startTime: " + startTime+"   endTime:"+endTime);
				
				String outputDate1 = ISODate.convertBetweenFormats(date, ISODate.DEFAULT_DATE_FORMAT,
						ISODate.MONTH_DAY_FORMAT);
				String outputDate = ISODate.convertBetweenFormats(date, ISODate.DEFAULT_DATE_FORMAT,
						ISODate.ISO_DATE_ONLY_FORMAT);

				String appointmentStartDate = getISODateFormat(config.getTenantId() + "",
						outputDate + "T" + startTime, ISODate.ISODateFormatCrewCalendar,orgDoc.timeZone);
				String appointmentFinishDate = getISODateFormat(config.getTenantId() + "",
						outputDate + "T" + endTime, ISODate.ISODateFormatCrewCalendar,orgDoc.timeZone);

				filters.put("appointmentStartDate", appointmentStartDate);
				filters.put("appointmentFinishDate", appointmentFinishDate);
				filters.put("appointmentDate", outputDate1);
//				filters.put("appointmentTime", startTime);
				filters.put("appointmentTime", installStartTime);
				
				mLogger.info( "ONe time url appointmentStartDate: : " + appointmentStartDate);
				
				//
				Date dueDate = ISODate.parse(appointmentStartDate, ISODate.ISODateFormatCrewCalendar, ISODate.defaultTimeZone);
				mLogger.info( "ONe time url appointmentStartDate DueDate: : " + dueDate);
				Date dueDateDayEndDate = ISODate.getDayEndWithMilliSecsZero(dueDate, ResourceURLs.defaultTimeZone);
				mLogger.info( "ONe time url appointmentStartDate dueDateDayEndDate: : " + dueDateDayEndDate);
				String  dueDateDayEndString = ISODate.toString(dueDateDayEndDate, ISODate.ISODateFormat);
				mLogger.info( "ONe time url appointmentStartDate dueDateDayEndString: : " + dueDateDayEndString);
				//filters.put("dueDate", dueDateDayEndString);
				//
				resource = resource.replace("#workorder#", workOrderId);
				config.setExternalTenant(String.valueOf(config.getTenantId()));
				String paramsPayload = DocumentFactory.getInputPayloadFromMapDirectly(filters, config, "PUT");
				mLogger.info( "paramsPayload for posting : " + paramsPayload);
				String test = config.getUrl() + resource + paramsPayload + "" + config.getTenantId() + "PUT"
						+ config.getToken();
				JsonObject jsonResponse = APICalling.callPOSTOrPUTAPI(config.getUrl() + resource, paramsPayload,
						"" + config.getTenantId(), "PUT", config.getToken());

				mLogger.info( "jsonResponse after posting : " + jsonResponse);
				
				response = DocumentFactory.parseResponseForPostRequests(jsonResponse, "" + config.getTenantId());

				if (response != null && response.getResponseList() != null) {
					Response responseDTO = response.getResponseList().get(0);

					mLogger.info( "Status Code : " + responseDTO.getStatusCode()
					+ " Message : " + responseDTO.getStatusMsg());

					if (responseDTO.getStatusCode() == 0) {
						responseDTO.setStatusMsg(Messages.getProperty("KG001", "Work Order with Appoinment Time", "successfully"));
					} else if (responseDTO.getStatusMsg() != null
							&& ResourceURLs.INTERNAL_SERVER_ERROR.equalsIgnoreCase(responseDTO.getStatusMsg())) {
						responseDTO.setStatusMsg(Messages.getProperty("KG002", "Work Order Appoinment Time"));
					}

				} else {
					Response responseDTO = new Response();
					responseDTO.setStatusCode(1);
					responseDTO.setStatusMsg(Messages.getProperty("KG002", "Work Order Appoinment Time"));

					List<Response> responseDTOList = new ArrayList<Response>();
					responseDTOList.add(responseDTO);

					response.setResponseList(responseDTOList);

				}
			} else {
				Response responseDTO = new Response();
				responseDTO.setStatusCode(1);
				responseDTO.setStatusMsg(Messages.getProperty("KG002", "Work Order Appoinment Time"));

				List<Response> responseDTOList = new ArrayList<Response>();
				responseDTOList.add(responseDTO);

				response.setResponseList(responseDTOList);
			}
		} catch (Exception e) {
			mLogger.error("Exception occurred while updating appointment : " , e);
			response = DocumentFactory.setErrorReponseForPostRequests(
					new ESCloudException("KG002", "Work Order Appoinment Time", "", ""), "" + config.getTenantId());
			e.printStackTrace();
		}
		mLogger.info( "<< updateWOWithAppointment");
		return response;
	}
	
	
	
	public String updateIDIInstallDateAndTime(String referenceNumber, String sourceWorkOrderType, String installDate,
			String installTime, Config config) {
		mLogger.info( ">>updateIDIInstallDateAndTime-CostGuard-Outbound from One time URL:"+referenceNumber);
		Integer refWONumber = null;
		if(referenceNumber!=null && !referenceNumber.isEmpty()) {
			 refWONumber = Integer.parseInt(referenceNumber);
		}
		
		String finalSuccessMsg = "";
		int woCGStatus = 0;

//		String SuccessMsgForExtInfoDrop = "";
		String errorDescription = "";
		String errorMsg = "";
		String woTitle = "";
		finalSuccessMsg = "Nomsg";
		String auditLogId = "";
		String serverEnvURL  = DataAccessFactory.instance().getProperty(ESCLOUD_SERVER_URL).replace("ESCloud/", ""); // "https://cuatmobile.kloudgin.com/"
		mLogger.info("Server url:"+serverEnvURL);
		if(serverEnvURL==null || serverEnvURL.isEmpty())
			serverEnvURL = config.getAttribute1().replace("ESCloud/", "");
		mLogger.info("Server url22:"+serverEnvURL);
		String costGuardInstallDatetTimeResource = ResourceURLs.costGuardInstallDatetTime;
		if(refWONumber != null) {
			try {
				Map<String,Object> installDateTimeMap = new HashMap<>();
				installDateTimeMap.put("refWONumber", refWONumber);
				installDateTimeMap.put("installDate", installDate);
				installDateTimeMap.put("installTime", installTime);
				String queryParam = new BsCrewTaskDAOImpl().constructQueryParam(installDateTimeMap);
				
				String successMsgForExtInfoInstallDateAndTime = APICalling.callCostGuardPOSTAPI(serverEnvURL+ costGuardInstallDatetTimeResource+"?"+ queryParam, config.getTenantId().toString(), "POST");
				mLogger.info( "Install Date and Time-status:"+successMsgForExtInfoInstallDateAndTime);
//				String SuccessMsgForExtInfoInstallDateAndTime = ModifyDropWOInCg.UpdateExtendedDataForInstallScheduleTask(refWONumber, installDate, installTime);

				if (successMsgForExtInfoInstallDateAndTime.equalsIgnoreCase("Updated")) {

					errorDescription = "Update Extended data for task 'Add Install Date and Time' for respective Drop WorkOrder and data sent to IDI CG";
					errorMsg = "Successfully Updated WorkFlow in IDI CG";
					woTitle = "Install Date and Time"; //DO NOT change the title, should be match exactly with the workflow nodes in IDI costguard
					String payload = DocumentFactory.getInputPayloadFromMap(installDateTimeMap, config, "POST");
					insertIntoStaging("WorkOrder - " + sourceWorkOrderType,
							String.valueOf(refWONumber), errorMsg, errorDescription, payload,config);
					
					
					mLogger.info(">> IDICG processing payload:"+payload);
					auditLogId = new FSMAPIHelper().callAuditLogService(serverEnvURL+ costGuardInstallDatetTimeResource, payload, "Workorder", null, "POST",
							"Workorder - POST - Outbound - "+woTitle, "KloudGin-IDI-CostGuard", 1, null, null, "Success", config);
					
					
					String installStatusResource = ResourceURLs.costGuardInstallStatus;
					Map<String,Object> installStatusMap = new HashMap<>();
					
					
					woCGStatus = AppConstants.IDI_WORKITEMSTATUSID_COMPLETED;
					
					installStatusMap.put("refWONumber", refWONumber);
					installStatusMap.put("woTitle", woTitle);
					installStatusMap.put("woCGStatus", woCGStatus);
					String statusQueryParam = new BsCrewTaskDAOImpl().constructQueryParam(installStatusMap);
					
					 finalSuccessMsg = APICalling.callCostGuardPOSTAPI(serverEnvURL+ installStatusResource+"?"+ statusQueryParam, config.getTenantId().toString(), "POST");

					 mLogger.info( "Install Date and Time-status update status status:"+finalSuccessMsg);
//					finalSuccessMsg = ModifyDropWOInCg.UpdateStatusForDropWOinCG(refWONumber, woTitle, woCgStatus);

					if (finalSuccessMsg .equalsIgnoreCase("Updated")) {

						errorDescription = "Update WorkItem Status for task 'InstallDateAndTime' for respective Drop WorkOrder and data sent to IDI CG";
						errorMsg = "Successfully Updated WorkFlow in IDI CG";
						//new ModifyDropWOInCg().insertIntoStaging("WorkOrder", String.valueOf(refWONumber), errorMsg, errorDescription);
						String statusPayload = DocumentFactory.getInputPayloadFromMap(installStatusMap, config, "POST");
						insertIntoStaging("WorkOrder - " + sourceWorkOrderType,
								String.valueOf(refWONumber), errorMsg, errorDescription,statusPayload, config);
						
						
						mLogger.info(">> IDICG processing payload:"+statusPayload);
						auditLogId = new FSMAPIHelper().callAuditLogService(serverEnvURL+ installStatusResource, statusPayload, "Workorder", null, "POST",
								"Workorder - POST - Outbound - "+woTitle, "KloudGin-IDI-CostGuard - "+woTitle, 1, null, null, "Success", config);

					} else {
						errorDescription = "Error in updation of Status for task 'InstallDateAndTime' for respective Drop WorkOrder due to '"
								+ finalSuccessMsg + "', so no data sent to IDI CG";
						errorMsg = "Error occurred while updating WorkFlow in IDI CG";
						//new ModifyDropWOInCg().insertIntoStaging("WorkOrder", String.valueOf(refWONumber), errorMsg, errorDescription);
						String statusPayload = DocumentFactory.getInputPayloadFromMap(installStatusMap, config, "POST");
						insertIntoStaging("WorkOrder - " + sourceWorkOrderType,
								String.valueOf(refWONumber), errorMsg, errorDescription, statusPayload,config);
						
						
						mLogger.info(">> IDICG processing one time url install date time payload:"+statusPayload);
						auditLogId = new FSMAPIHelper().callAuditLogService(serverEnvURL+ installStatusResource, statusPayload, "Workorder", null, "POST",
								"Workorder - POST - Outbound - One Time URL - "+woTitle, "KloudGin-IDI-CostGuard", 1, null, null, "Error", config);
						new FSMAPIHelper().callErrorLogService(statusPayload, "POST", errorMsg+" - "+errorDescription, 
								auditLogId, "Workorder", "Workorder - POST - Outbound", null, null, "KloudGin-IDI-CostGuard", config);
					}

				} else {
					errorDescription = "Update Extended data for task 'InstallDateAndTime' failed due to '"
							+ successMsgForExtInfoInstallDateAndTime
							+ "', so no data sent to IDI CG.Please contact admin for more details";
					errorMsg = "Error occurred while updating WorkFlow in IDI CG";
					//new ModifyDropWOInCg().insertIntoStaging("WorkOrder", String.valueOf(refWONumber), errorMsg, errorDescription);
					String onetimePayload = DocumentFactory.getInputPayloadFromMap(installDateTimeMap, config, "POST");
					insertIntoStaging("WorkOrder - " + sourceWorkOrderType,
							String.valueOf(refWONumber), errorMsg, errorDescription,onetimePayload, config);
					
					
					mLogger.info(">> IDICG processing install date time error payload:"+onetimePayload);
					auditLogId = new FSMAPIHelper().callAuditLogService(serverEnvURL+ costGuardInstallDatetTimeResource, onetimePayload, "Workorder", null, "POST",
							"Workorder - POST - Outbound - "+woTitle, "KloudGin-IDI-CostGuard", 1, null, null, "Error", config);
					new FSMAPIHelper().callErrorLogService(onetimePayload, "POST", errorMsg+" - "+errorDescription, 
							auditLogId, "Workorder", "Workorder - POST - Outbound - "+woTitle, null, null, "KloudGin-IDI-CostGuard", config);
				}

			} catch (Exception e) {
				e.printStackTrace();
				mLogger.error("Exception occurred while posting Install Date and time back to IDI",e);
				Map<String,Object> installDateTimeMap = new HashMap<>();
				installDateTimeMap.put("refWONumber", refWONumber);
				installDateTimeMap.put("installDate", installDate);
				installDateTimeMap.put("installTime", installTime);
				errorDescription = "Update Extended data for task 'InstallDateAndTime' failed due to '"
						+ e.getMessage()
						+ "', so no data sent to IDI CG.Please contact admin for more details";
				errorMsg = "Error occurred while updating WorkFlow in IDI CG";
				String onetimePayload = DocumentFactory.getInputPayloadFromMap(installDateTimeMap, config, "POST");
				
				insertIntoStaging("WorkOrder - " + sourceWorkOrderType,
						String.valueOf(refWONumber), errorMsg, errorDescription,onetimePayload, config);
				
				
				mLogger.info(">> IDICG processing payload:"+onetimePayload);
				auditLogId = new FSMAPIHelper().callAuditLogService(serverEnvURL+ costGuardInstallDatetTimeResource, onetimePayload, "Workorder", null, "POST",
						"Workorder - POST - Outbound - "+woTitle, "KloudGin-IDI-CostGuard", 1, null, null, "Error", config);
				new FSMAPIHelper().callErrorLogService(onetimePayload, "POST", errorMsg+" - "+errorDescription, 
						auditLogId, "Workorder", "Workorder - POST - Outbound - "+woTitle, null, null, "KloudGin-IDI-CostGuard", config);
				
				throw new ESCloudException("Exception occurred while posting Install Date and time back to IDI");
			} finally {
				mLogger.info("<< getIResourceUsage");
			}
		} else {
			mLogger.error("Reference number is null for posting install date and time to CostGuard");
		}

		mLogger.info( "<<updateIDIInstallDateAndTime:");
		return finalSuccessMsg;
	}
	
	
	private String getAssignedTimeFormat(String transactionTime) {
		mLogger.info(">> Params for getAssignedTimeFormat : " + transactionTime);
		String time =null;
		try {
			String times[] = transactionTime.split(":");
			String times2[] = null;
			Integer hours=null, mins=null;
			if(transactionTime != null && (transactionTime.contains("PM") || transactionTime.contains("pm"))) {
				int timeHrs = Integer.parseInt(transactionTime.split(":")[0]);
				if(timeHrs == 12) {
					hours = timeHrs;
				}  else {
					hours = timeHrs+12;
				}
				
			} else if(transactionTime != null && transactionTime.contains("AM") || transactionTime.contains("am")) {
				int timeHrs = Integer.parseInt(transactionTime.split(":")[0]);
				if(timeHrs == 12) {
					hours = 0;
				} else {
					hours = Integer.valueOf(times[0]);
				}
				
			}else {
				hours = Integer.valueOf(times[0]);
			}
			if(times[1] !=null && (times[1].contains("PM") || times[1].contains("AM") || times[1].contains("pm") || times[1].contains("am"))) {
				times2 = times[1].split(" ");
				if(hours == 11 && (times[1].contains("PM") || times[1].contains("pm")))
					mins = 59;
				else
					mins = Integer.valueOf(times2[0]);
					
			} else {
				mins = Integer.valueOf(times[1]);
			}
			
//			time = hours+":"+mins+":"+"00";
			time = String.format("%02d", hours)+":"+String.format("%02d", mins)+":"+"00";
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		mLogger.info( "<< Params for getAssignedTimeFormat : " + transactionTime);
		return time;
	}

	private CustomerPremisesDocument getCustomerPremises(String customerId, Config config) {

		CustomerPremisesDocument wo = null;

		try {
			String workOrderResource = ResourceURLs.customerpremises;

			FilterCriteria filterCriteria = new FilterCriteria();
			JsonArray list = null;
			FilterDTO filter = null;
			filter = new FilterDTO();
			filter.setAttribbuteName("customerId");
			filter.setOperator("EQ");
			filter.addValue(customerId);
			filterCriteria.addFilter(filter);

			String payload = DocumentFactory.getQueryParamFromCriteriaWithGroupby(filterCriteria, null, null, null,
					null, config);

			workOrderResource = workOrderResource + "?query=" + URLEncoder.encode(payload, "utf-8");
			mLogger.info( "resource " + config.getUrl() + workOrderResource);
			JsonObject output = APICalling.callGETAPI(config.getUrl() + workOrderResource, config.getTenantId() + "",
					config.getToken());

			if (output.containsKey("list")) {
				list = (JsonArray) output.get("list");

				// TenantLogger.debug(tenantId, "Json Output : "+ output);
				mLogger.info( "Number of tasks retrieved is " + list.size());
				/* Store JSON Output into wos list */

				for (int i = 0; i < list.size();) {
					JsonObject woJson = (JsonObject) list.get(i);
					wo = (CustomerPremisesDocument) DocumentFactory.createClassObjectFromJson(woJson,
							CustomerPremisesDocument.class, String.valueOf(config.getTenantId()));
					break;
				}
			} else {
				wo = (CustomerPremisesDocument) DocumentFactory.createClassObjectFromJson(output,
						CustomerPremisesDocument.class, String.valueOf(config.getTenantId()));
			}
		} catch (Exception e) {
			e.printStackTrace();
			mLogger.error("Exception occurred while getting CustomerPremisesDocument : -" + config.getUserName() + " : "
							+ e.getMessage());
			throw new ESCloudException("Exception occurred while getting CustomerPremisesDocument : -"
					+ config.getUserName() + " : " + e.getMessage());
		}
		return wo;
	}

	private List<String> getDateRange(String installId, String woZone, Connection con) {
		List<String> list = new ArrayList<>();

		String queryDate = "select date from kg_calendar_days_available where status = 'open' "
				+ "and date > CURDATE() and install_id=" + installId + " and zone=\""+woZone+"\" ORDER BY date";

		PreparedStatement pstmtDate = null;
		ResultSet rsDate = null;
		ResultSet rsRegionZone = null;
		PreparedStatement pstmtRegionZone = null;
		//String zone = "";
		List<String> dateList = new ArrayList<>();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			pstmtDate = con.prepareStatement(queryDate);
			
			mLogger.info("getDateRange query::::"+pstmtDate != null ?pstmtDate.toString():"null");
			rsDate = pstmtDate.executeQuery();
			while (rsDate.next()) {
				String formattedDate = null;
				if ((rsDate.getString("date") != null)) {
					String slotDate = rsDate.getString("date").split(" ")[0];

					java.util.Date currentDate = new java.util.Date();
					SimpleDateFormat dtf = new SimpleDateFormat("yyyy-MM-dd");

					DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
					formatter.setTimeZone(TimeZone.getTimeZone(ISODate.defaultTimeZone));
					String df44 = formatter.format(currentDate);
					java.util.Date currentDateTime = dtf.parse(df44);

					java.util.Date requestedDateTime = dtf.parse(slotDate);

					formattedDate = ISODate.convertBetweenFormats(slotDate, ISODate.ISO_DATE_ONLY_FORMAT,
							ISODate.MONTH_DAY_FORMAT);

					if (!requestedDateTime.before(currentDateTime)) {
						dateList.add(formattedDate);
					}

				}

			}
			mLogger.info("DAte List::::"+dateList);

		} catch (SQLException e) {
			mLogger.error("Unable to execute the query - getMasterConditionsDashboardPage", e);
			try {
				throw new DataAccessException(ErrorCode.ERR_EXECUTE_QUERY, e);
			} catch (DataAccessException e1) {
				e1.printStackTrace();
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				// ConnectionManager.instance().cleanUp(rs, pstmt, null);
				if (rsDate != null) {
					rsDate.close();
				}
				if (rsRegionZone != null) {
					rsRegionZone.close();
				}
				if (pstmtDate != null) {
					pstmtDate.close();
				}
				if (pstmtRegionZone != null) {
					pstmtRegionZone.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

//		if (dateList.size() >= 2) {
//		list.add(dateList.get(0));
//		list.add(dateList.get(dateList.size() - 1));
//		} else {
		list = dateList;
//		}
		return list;
	}

	/*public IntegrationLayerResponse getAppointment(Request request, Config config, Connection con) {

		IntegrationLayerResponse response = new IntegrationLayerResponse();

		// TenantLogger.info(config.getTenantId() + "", ">>
		// getAppointmentSlots");
		// TenantLogger.info(config.getTenantId() + "", "Filters for
		// updateWOWithAppointment : " + request.getParameters());
		String customerId = "";
		String workOrderId = "";
		String customerRegion = "";

		WorkOrder wo;
		if (request.getParameters().get("workOrderId") != null
				&& !"".equals(request.getParameters().get("workOrderId"))) {
			workOrderId = request.getParameters().get("workOrderId");
			wo = new WorkOrderDAOImpl().getSourceWorkOrderInfo(config.getUrl(), workOrderId, "" + config.getTenantId(),
					config);
			customerId = wo.customerId;
		} else {
			// TenantLogger.info(config.getTenantId() + "", "Work Order Id was
			// not passed.");
			return null;
		}
		// availableslots
		String appointmentslots = ResourceURLs.appointmentslots;
		String resource = null;

		Map<String, Object> filters = new HashMap<String, Object>();
		// Commenting as this also can go in the input payload
		// commentsResource = commentsResource.replace("#workorder#",
		// filters.get("workOrderId"));

		CustomerPremisesDocument customerPremisesDoc = getCustomerPremises(customerId, config);
		String queryDate = "select date " + "from kg_calendar_days_available " + "where status = 'open'  "
				+ "ORDER BY date";

		String queryRegionZone = "select zone " + "from kg_region_zone_mapping " + "where region_name = ?";
		PreparedStatement pstmtDate = null;
		ResultSet rsDate = null;
		ResultSet rsRegionZone = null;
		PreparedStatement pstmtRegionZone = null;
		String zone = "";
		List<String> dateList = new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			pstmtDate = con.prepareStatement(queryDate);
			rsDate = pstmtDate.executeQuery();
			while (rsDate.next()) {
				dateList.add(rsDate.getString("date"));

			}

			System.out.println(dateList);

			pstmtRegionZone = con.prepareStatement(queryRegionZone);
			pstmtRegionZone.setString(1, customerPremisesDoc.region);
			rsRegionZone = pstmtRegionZone.executeQuery();

			while (rsRegionZone.next()) {
				zone = rsRegionZone.getString("zone");
				System.out.println(zone);
			}

			PreparedStatement pstmt = null;
			ResultSet rst = null;
			String updateZone = "update kg_one_time_url " + "SET work_order_zone=? " + "where work_order_id=?";

			pstmt = con.prepareStatement(updateZone);

			pstmt.setString(1, zone);
			pstmt.setString(2, workOrderId);
			int count = pstmt.executeUpdate();
			System.out.println(count);
			// boolean result = false;

		}

		catch (SQLException e) {
			TenantLogger.error(new Integer("67").toString(),
					"Unable to execute the query - getMasterConditionsDashboardPage", e);
			try {
				throw new DataAccessException(ErrorCode.ERR_EXECUTE_QUERY, e);
			} catch (DataAccessException e1) {
				e1.printStackTrace();
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				// ConnectionManager.instance().cleanUp(rs, pstmt, null);
				if (rsDate != null) {
					rsDate.close();
				}
				if (rsRegionZone != null) {
					rsRegionZone.close();
				}
				if (pstmtDate != null) {
					pstmtDate.close();
				}
				if (pstmtRegionZone != null) {
					pstmtRegionZone.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		filters.put("workOrderId", workOrderId);
		filters.put("sourceWorkOrderId", wo.sourceWorkOrderId);
		filters.put("orgId", wo.orgId);
		filters.put("activityTypeId", wo.activityTypeId);
		filters.put("sourceWorkOrderType", wo.sourceWorkOrderType);
		filters.put("serviceArea", wo.serviceArea);
		// this timezone we will get from MySQL
		// filters.put("slotTimeZone", "Greenlight East Zone");
		filters.put("slotTimeZone", ResourceURLs.defaultTimeZone);
		// yyyy-mm-dd slotStartDate slotEndDate
		// filters.put("slotStartDate", "2019-03-28");
		// filters.put("slotEndDate", "2019-03-28");

		// filters.put("availabilityStartTimeTs", "28800000");

		if (request.getParameters().get("date") != null && !"".equals(request.getParameters().get("date"))
				&& request.getParameters().get("slot") != null && !"".equals(request.getParameters().get("slot"))) {

			List<Response> responseDTOs = new ArrayList<Response>();
			Response responseDTO = new Response();
			responseDTO.setResponseData("date", request.getParameters().get("date"));

			responseDTO.setResponseData("available", "1");
			responseDTO.setResponseData("slot", request.getParameters().get("slot"));
			responseDTO.setResponseData("workOrderId", workOrderId);
			responseDTO.setResponseData("caseNumber", wo.caseNumber);
			responseDTO.setResponseData("customerName", wo.customerName);
			responseDTO.setResponseData("sourceWorkOrderId", wo.sourceWorkOrderId);
			responseDTO.setResponseData("caseId", wo.caseId);
			responseDTO.setResponseData("activityTypeCode", wo.sourceWorkOrderType);
			responseDTO.setResponseData("logicalPriority",
					wo.logicalPriority == null ? "" : wo.logicalPriority.toString());

			responseDTOs.add(responseDTO);

			response.setResponseList(responseDTOs);
			TenantLogger.info(config.getTenantId() + "", "Sending back select Appointment Slot");
			return response;
		}

		JSONObject appointmentsPayLoad = DocumentFactory.getJsonFromMap(filters, config);
		try {
			resource = config.getUrl() + appointmentslots + "?query="
					+ URLEncoder.encode(appointmentsPayLoad.toString(), "UTF-8");
		} catch (UnsupportedEncodingException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		// JsonObject output =null;
		JsonObject output = APICalling.callGETAPI(resource, "" + config.getTenantId(), config.getToken());
		String output1 = "{\"list\":[{\"active\":true,\"masterRecordOverrideFlag\":false,\"userDefined\":{},\"arrivalDate\":\"2019-03-28\",\"arrivalTime\":\"12:00:00\",\"departureDate\":\"2019-03-28\",\"departureTime\":\"14:00:00\",\"slotDuration\":\"120\",\"arrivalTimeInMillis\":1552590000000}]}";
		// String output1 =
		// "{\"list\":[{\"active\":true,\"masterRecordOverrideFlag\":false,\"userDefined\":{},\"arrivalDate\":\"2019-03-27\",\"arrivalTime\":\"11:00:00\",\"departureDate\":\"2019-03-27\",\"departureTime\":\"13:00:00\",\"slotDuration\":\"120\",\"arrivalTimeInMillis\":1553709600000},{\"active\":true,\"masterRecordOverrideFlag\":false,\"userDefined\":{},\"arrivalDate\":\"2019-03-27\",\"arrivalTime\":\"11:30:00\",\"departureDate\":\"2019-03-27\",\"departureTime\":\"13:30:00\",\"slotDuration\":\"120\",\"arrivalTimeInMillis\":1553711400000},{\"active\":true,\"masterRecordOverrideFlag\":false,\"userDefined\":{},\"arrivalDate\":\"2019-03-27\",\"arrivalTime\":\"12:00:00\",\"departureDate\":\"2019-03-27\",\"departureTime\":\"14:00:00\",\"slotDuration\":\"120\",\"arrivalTimeInMillis\":1553713200000}]}";
		JsonReader jsonReader = Json.createReader(new StringReader(output1));
		output = jsonReader.readObject();
		jsonReader.close();

		// output = (JsonObject) parser.parse(output1);

		List<AppointmentSlot> slots = new ArrayList<AppointmentSlot>();
		if (output.containsKey("list")) {
			JsonArray list = (JsonArray) output.get("list");

			TenantLogger.info("" + config.getTenantId(), "Number of slots retrieved is " + list.size());
			for (int i = 0; i < list.size(); i++) {
				JsonObject slotJson = (JsonObject) list.get(i);
				AppointmentSlot slot = (AppointmentSlot) DocumentFactory.createClassObjectFromJson(slotJson,
						AppointmentSlot.class, "" + config.getTenantId());
				slots.add(slot);
			}
		} else {
			AppointmentSlot slot = (AppointmentSlot) DocumentFactory.createClassObjectFromJson(output,
					AppointmentSlot.class, "" + config.getTenantId());
			slots.add(slot);

		}

		OrganizationDocument orgDoc = new OrganizationsImpl().getOrg(wo.orgId, config);
		Map<String, List<AppointmentSlot>> daywiseSlots = new HashMap<>();
		// List<String> slotStartTimes = new ArrayList<>();
		Map<String, AppointmentSlot> uniqueAppointments = new HashMap<>();
		List<Response> responseDTOs = new ArrayList<Response>();
		if (slots != null && !slots.isEmpty()) {
			List<AppointmentSlot> appointmentSlots = slots;
			if (appointmentSlots != null && appointmentSlots.size() > 0) {
				Set<AppointmentSlot> uniqueAppointmentSlots = new HashSet<AppointmentSlot>();
				uniqueAppointmentSlots.addAll(appointmentSlots);
				appointmentSlots = new ArrayList<AppointmentSlot>(uniqueAppointmentSlots);

			}

			for (AppointmentSlot slot : appointmentSlots) {
				// slotStartTimes.add(slot.arrivalTime);
				uniqueAppointments.put(slot.arrivalTime, slot);
			}

			for (AppointmentSlot slot : slots) {
				if (daywiseSlots.containsKey(slot.arrivalDate)) {
					List<AppointmentSlot> daySlots = daywiseSlots.get(slot.arrivalDate);
					daySlots.add(slot);
					daywiseSlots.put(slot.arrivalDate, daySlots);

				} else {
					List<AppointmentSlot> daySlots = new ArrayList<>();
					daySlots.add(slot);
					daywiseSlots.put(slot.arrivalDate, daySlots);
				}
			}

		}
		SortedSet<String> keys = new TreeSet<String>(daywiseSlots.keySet());
		for (String key : keys) {

			List<AppointmentSlot> slots2 = daywiseSlots.get(key);

			List<String> slotTime = new ArrayList<>();
			for (AppointmentSlot slot : slots2) {
				slotTime.add(slot.arrivalTime);

			}
			for (String slotStatTime : uniqueAppointments.keySet()) {
				if (!slotTime.contains(slotStatTime)) {
					AppointmentSlot prevAppointmentSlot = uniqueAppointments.get(slotStatTime);
					AppointmentSlot appointmentSlot = new AppointmentSlot();
					appointmentSlot.arrivalDate = key;
					appointmentSlot.arrivalTime = prevAppointmentSlot.arrivalTime;
					appointmentSlot.departureTime = prevAppointmentSlot.departureTime;
					appointmentSlot.slot = prevAppointmentSlot.slot;
					appointmentSlot.slotPresent = false;
					slots2.add(appointmentSlot);
				}
			}
			Collections.sort(slots2, new Comparator<AppointmentSlot>() {
				@Override
				public int compare(AppointmentSlot as1, AppointmentSlot as2) {

					return as1.arrivalTime.compareTo(as2.arrivalTime);
				}
			});
			for (AppointmentSlot appSlot : slots2) {
				Response responseDTO = new Response();

				try {
					
					 * SimpleDateFormat arrivalDateInput = new
					 * SimpleDateFormat(ISODate.ISO_DATE_ONLY_FORMAT);
					 * arrivalDateInput.setTimeZone(TimeZone.getTimeZone(
					 * ResourceURLs.defaultTimeZone)); Date date =
					 * arrivalDateInput.parse(appSlot.arrivalDate);
					 * 
					 * SimpleDateFormat arrivalDateOutput = new
					 * SimpleDateFormat(ISODate.DEFAULT_DATE_FORMAT);
					 * arrivalDateOutput.setTimeZone(TimeZone.getTimeZone(
					 * ResourceURLs.defaultTimeZone));
					 * 
					 * 
					 * 
					 * responseDTO.setResponseData("date",
					 * arrivalDateOutput.format(date));
					 
					responseDTO.setResponseData("date", ISODate.convertBetweenFormats(appSlot.arrivalDate,
							ISODate.ISO_DATE_ONLY_FORMAT, ISODate.DEFAULT_DATE_FORMAT));
				} catch (Exception e) {
					TenantLogger.error("" + config.getTenantId(), "Unable to parse appointment date.");
					responseDTO.setResponseData("date", appSlot.arrivalDate);
				}
				if (appSlot.slotPresent) {
					responseDTO.setResponseData("available", "1");
				} else {
					responseDTO.setResponseData("available", "0");
				}
				// if (orgDoc != null && orgDoc.allDayAppointmentSlotName ==
				// null || "".equals(orgDoc.allDayAppointmentSlotName))
				// orgDoc.allDayAppointmentSlotName =
				// APPOINTMENT_ALL_DAY_SLOT_NAME;
				if (appSlot.slot != null && !"".equals(appSlot.slot) && orgDoc != null
						&& orgDoc.allDayAppointmentSlotName.equalsIgnoreCase(appSlot.slot))
					responseDTO.setResponseData("slot", appSlot.slot);
				else
					responseDTO.setResponseData("slot", appSlot.arrivalTime + " to " + appSlot.departureTime);
				responseDTO.setResponseData("workOrderId", workOrderId);
				responseDTO.setResponseData("caseNumber", wo.caseNumber);
				responseDTO.setResponseData("customerName", wo.customerName);
				responseDTO.setResponseData("sourceWorkOrderId", wo.sourceWorkOrderId);
				responseDTO.setResponseData("caseId", wo.caseId);
				responseDTO.setResponseData("activityTypeCode", wo.sourceWorkOrderType);
				responseDTO.setResponseData("logicalPriority",
						wo.logicalPriority == null ? "" : wo.logicalPriority.toString());

				try {

					
					 * SimpleDateFormat format1 = new
					 * SimpleDateFormat(ISODate.ISO_DATE_ONLY_FORMAT);
					 * format1.setTimeZone(TimeZone.getTimeZone(ResourceURLs.
					 * defaultTimeZone)); Date dt1 =
					 * format1.parse(appSlot.arrivalDate);
					 * 
					 * SimpleDateFormat format2 = new SimpleDateFormat("EEEE");
					 * format2.setTimeZone(TimeZone.getTimeZone(ResourceURLs.
					 * defaultTimeZone));
					 * 
					 * responseDTO.setResponseData("day", format2.format(dt1));
					 
					responseDTO.setResponseData("day",
							ISODate.convertBetweenFormats(appSlot.arrivalDate, ISODate.ISO_DATE_ONLY_FORMAT, "EEEE"));

				} catch (Exception e) {
					e.printStackTrace();
				}

				responseDTOs.add(responseDTO);
			}
		}
		response.setResponseList(responseDTOs);
		TenantLogger.info(config.getTenantId() + "", "<< getAppointmentSlots");
		return response;

	}*/

	public void saveSlotOnWorkorderUpdate(String tenantName, Connection con, Request request) {
		UserDTO userDTO = getUserDTO(tenantName);
		Config config = new Config();
		config.setExternalTenant(userDTO.getInstallId());
		config.setUrl(userDTO.getFsmApiUrl());
		config.setTenantId(Integer.valueOf(userDTO.getInstallId()));
		config.setToken(userDTO.getToken());
		updateWOWithAppointment(request, config);
	}

	private UserDTO getUserDTO(String orgName) {
		
		UserDTO userDTO = new UserDTO();
		try {
			String token =SessionTokenHandle.instance().getToken(orgName);
			userDTO.setToken(token);
			userDTO.setFsmApiUrl(DataAccessFactory.instance().getApiUrl());
			
			Map<String,String> tenantMap = getTenantNameIdMap();
			String installId = null;
			if(tenantMap!=null && tenantMap.containsKey(orgName)){
				installId = tenantMap.get(orgName);
			}
			//userDTO.setInstallId(getTenantIdFromTenantName(orgName));
			userDTO.setInstallId(installId);
			
  		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return userDTO;

	}
	
	private Boolean checkIfAvailableSlot(String key, List<String> values) {
		for(String value : values) {
			mLogger.info("Comparing Date Key " + key + " With Value " + value);
			if(key.equalsIgnoreCase(value)) {
				return true;
			}
		}
		return false;
	}
	public Boolean slotAddCheck(String slotRange) {
		
		String highTime = null;
		if(slotRange != null && slotRange.contains("-")) {
			highTime = slotRange.split("-")[0];
		}
		highTime = highTime.substring(0, highTime.length()-2) + " " + highTime.substring(highTime.length()-2 , highTime.length());
		Date date = new Date();
//		SimpleDateFormat dateFormat = new SimpleDateFormat("hh:mm aa", Locale.US);
		SimpleDateFormat dateFormat = new SimpleDateFormat("hh:mm aa");
		dateFormat.setTimeZone(TimeZone.getTimeZone(ISODate.defaultTimeZone));
		mLogger.info("Comparasion -----------" + dateFormat.format(date) + "--------" + highTime);
		
		
		
		
		
		String currentDateStr = dateFormat.format(date); 
		try {
//			mLogger.info("Ignore this, not being used!System Current Date ==" + dateFormat.parse(currentDateStr).toString() + "Given Date " + dateFormat.parse(highTime));
			
			//vj
			
			ZoneId zoneId = ZoneId.of( ISODate.defaultTimeZone) ;
			SimpleDateFormat displayFormat = new SimpleDateFormat("HH:mm");
		       SimpleDateFormat parseFormat = new SimpleDateFormat("hh:mm a");
		       java.util.Date curdate = parseFormat.parse(highTime);
		      
		       mLogger.info("Convert 12Hr to 24 Hr:"+parseFormat.format(curdate) + " = " + displayFormat.format(curdate));
			
			
			
			java.time.LocalTime timeNow = java.time.LocalTime.now(zoneId);
			java.time.LocalTime slotTime = java.time.LocalTime.parse( displayFormat.format(curdate));
			 mLogger.info(" Current Date TIme ==" + timeNow + "Given Date time " + slotTime);
			if( timeNow.isAfter( slotTime )) {
				return false;
			}
			
			//vj
			
			
			
			/*if(dateFormat.parse(currentDateStr).after(dateFormat.parse(highTime))) {
				return false;
			}*/
			
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return true;
	}

	private String getTenantNameFromTenantId(String installId){
		String tenantName = "";
		switch(installId){
			case "303":
				tenantName = "KGICS";
				break;
			case "301":
				tenantName = "UtilitiesT1";
				break;
			
			case "3007":
				tenantName = "KGICSAQUA";
				break;
			case "3008":
				tenantName = "UTILITIESAQUA";
				break;
			case "3006":
				tenantName = "KGICS2";
				break;
			case "3012":
				tenantName = "KGICSAQUILA";
				break;
			case "3011":
				tenantName = "UTILITIESAQUILA";
				break;
			case "3010":
				tenantName = "SomaGroup";
				break;
			case "3013":
				tenantName = "pasadena";
				break;

				
		}
	return tenantName;
	}
	public JSONObject getAvailableSlots(String installId, String woId, Connection con) {
		mLogger.info(">>getAvailableSlots---START");
		JSONObject jsobject = new JSONObject();
		JSONArray jsonArray = new JSONArray();
		Request request = new Request();
		Config config = new Config();
		
		
		
		String tenantName = null;
		Map<String,String> tenantMap = getTenantIdNameMap();
		if(tenantMap!=null && tenantMap.containsKey(installId)){
			tenantName = tenantMap.get(installId);
		}
		
		UserDTO userDTO = getUserDTO(tenantName);
		
		
		config.setExternalTenant(userDTO.getInstallId());
		config.setUrl(userDTO.getFsmApiUrl());
		
		config.setTenantId(Integer.valueOf(userDTO.getInstallId()));
		config.setToken(userDTO.getToken());

		WorkOrderDAOImpl wo = new WorkOrderDAOImpl();
		WorkOrderDocument woDoc = wo.getWorkOrder(woId, config);
		String orgId = woDoc.orgId;
		String woZone = woDoc.districtHierarchy.get(0).get("Zone");
		String woOperatingArea = woDoc.districtHierarchy.get(0).get("Operating Area");
		
		List<String> dateRangeList = getDateRange(installId, woZone, con);
		String fromdate = null;
		String toDate = null;
		if (dateRangeList.size() == 0) {
			jsobject.put("response", jsonArray);
			return jsobject;
		} 
		else if (dateRangeList.size()  > 0) {
			fromdate = dateRangeList.get(0);
			toDate = dateRangeList.get(dateRangeList.size() -1);
		}
		
		OrganizationDocument org = new OrganizationsImpl().getOrg(orgId, config);
		int appointmentSlotDurationInMins = 0;
		if(org != null && org.appointmentSlotDurationInMins != null) {
			appointmentSlotDurationInMins = org.appointmentSlotDurationInMins;
		}
		
		Request operatingAreaReq = new Request();
		operatingAreaReq.setParameter("orgName", woOperatingArea);
		OrganizationDocument operatingAreaDoc= getOperatingAreas(operatingAreaReq, config);

		request.setParameter("workOrderId", woId);
		request.setParameter("orgId", orgId);
		request.setParameter("fromDate", fromdate);
		request.setParameter("toDate", toDate);
		request.setParameter("operatingAreaId", operatingAreaDoc.getId());
		request.setParameter("isToLoadOneTimeURL", "Yes");
		request.setParameter("category", woDoc.activityType != null && woDoc.activityType.activityCategory!=null ? woDoc.activityType.activityCategory:"Install" );

		Map<String, List<String>> map = new TreeMap<>();
		try {
		
			IntegrationLayerResponse resp1 = new CapacityAllocationDAOImpl().getCapacityAllocationEntries(request, config);
			List<Response> responseList = resp1.getResponseList();
			for (Response res : responseList) {
				mLogger.info("REsponse data replace:"+res.getResponseData().toString().replace("=", ":"));

			}
			
			//JSONArray jsonArray = new JSONArray();
			String slot = null;
			String displaySlot = null;
			for (int i = 0; i < responseList.size(); i++) {
				String key = responseList.get(i).getResponseData().get("date"); //date:2019-06-29
				
				mLogger.info("Key Date in dates:"+key);
				
				String formttedDateKey = ISODate.convertBetweenFormats(key, ISODate.ISO_DATE_ONLY_FORMAT,
						ISODate.MONTH_DAY_FORMAT);
				mLogger.info("Formatted Date in dates:"+formttedDateKey);
				key = formttedDateKey;
				
				mLogger.info("After Formatted Date in dates:"+key);
				
				  if(!checkIfAvailableSlot(key, dateRangeList)) { continue; }
				
				int allottedAppointmentMins = 0;
				int bookedAppointmentMins = 0;
				
				if(responseList.get(i).getResponseData().get("allottedAppointmentMins") != null && !responseList.get(i).getResponseData().get("allottedAppointmentMins").isEmpty()) {
					allottedAppointmentMins = Integer.parseInt(responseList.get(i).getResponseData().get("allottedAppointmentMins"));
				} 
				
				if(responseList.get(i).getResponseData().get("bookedAppointmentMins") != null && !responseList.get(i).getResponseData().get("bookedAppointmentMins").isEmpty()) {
					bookedAppointmentMins = Integer.parseInt(responseList.get(i).getResponseData().get("bookedAppointmentMins"));
				}
				mLogger.info("*****  SLOT Before Split:"+slot);
				slot  = responseList.get(i).getResponseData().get("slot");
				
				if(slot != null && !slot.isEmpty() && slot.contains("-"))
					displaySlot = responseList.get(i).getResponseData().get("slot").split("-")[0];
				
				if(slot.equals("ALL DAY")){
					continue;
					
				}
				 
				List<String> tempList = map.get(key);
				
				mLogger.info("*****tempList"+tempList);
				
//				String today = ISODate.getCurrentDateInISOFormat(); //commented giv9ng time in PST which is not correct, should return EDT
				String today = getCurrentDateInISOFormat(ISODate.ISO_FORMAT, ISODate.defaultTimeZone);
				mLogger.info("*****today date:"+today);
//				String todayDateOnly = ISODate.convertBetweenFormats(today, ISODate.ISO_FORMAT, ISODate.ISO_DATE_ONLY_FORMAT);
//				String todayDateOnly = ISODate.convertBetweenFormats(today, ISODate.ISO_FORMAT, ISODate.MONTH_DAY_FORMAT); // giving wrong date
				String todayDateOnly = ISODate.convertFormats(today, ISODate.ISO_FORMAT, ISODate.MONTH_DAY_FORMAT);
				mLogger.info("*****todayDateOnly:"+todayDateOnly);
				
				
				if(todayDateOnly.equalsIgnoreCase(key) && !slotAddCheck(slot)) {
					continue;
				}
				mLogger.info("*****Date:"+key+ "  actual SLOT:"+slot+ ",  Display SLOT:"+displaySlot+",    Booked Mins:"+bookedAppointmentMins+",    Allotted Mins:"+allottedAppointmentMins);
				mLogger.info("appointmentSlotDurationInMins frm ORG:"+appointmentSlotDurationInMins);
				Double estimatedMins = null;
				String estimatedMinsString="";
				String [] zoneEstimatedMins=new String[3];
				Map<String,String> zoneEstimatedTime = new HashMap<String,String>();
				if(woDoc.userDefined.get("zone") != null && !woDoc.userDefined.get("zone").toString().isEmpty() && !(woDoc.userDefined.get("zone").toString().equalsIgnoreCase("Greenlight East Zone")||woDoc.userDefined.get("zone").toString().equalsIgnoreCase("Greenlight West Zone"))) {
					if(woDoc.activityType != null && woDoc.activityType.getUserDefined("tempZoneEstimatedCompletionTime") != null ) {
						Object tempMins  = woDoc.activityType.getUserDefined("tempZoneEstimatedCompletionTime");
						if(tempMins instanceof Integer) {
							Integer timeInt = (Integer)tempMins;
							estimatedMins = Double.valueOf(timeInt);
						} else if(tempMins instanceof Double) {
							estimatedMins = (Double)tempMins;
						}else if (tempMins instanceof String) {
							estimatedMinsString = (String)tempMins;
							if(estimatedMinsString!=null &&estimatedMinsString.contains(":'':") ){
								zoneEstimatedMins =	estimatedMinsString.split(":'':");
								for(String rec : zoneEstimatedMins ){
								if(rec.contains(":")){
								zoneEstimatedTime.put(rec.split(":")[0],rec.split(":")[1]);
								}											
								}
								estimatedMins=Double.parseDouble(zoneEstimatedTime.get(woDoc.userDefined.get("zone"))!=null?zoneEstimatedTime.get(woDoc.userDefined.get("zone")).toString():0+"");
							}else if(estimatedMinsString!=null && estimatedMinsString.contains(":")){
								zoneEstimatedTime.put(estimatedMinsString.split(":")[0],estimatedMinsString.split(":")[1]);	
								estimatedMins=Double.parseDouble(zoneEstimatedTime.get(woDoc.userDefined.get("zone"))!=null?zoneEstimatedTime.get(woDoc.userDefined.get("zone")).toString():0+"");
							}else if(estimatedMinsString!=null){
								estimatedMins = Double.parseDouble(estimatedMinsString);
							}
								
						}
					}
				} else {
					if(woDoc.activityType != null && woDoc.activityType.estimatedCompletionTime != null ) {
						estimatedMins = woDoc.activityType.estimatedCompletionTime;
						
					}
				}
				
				
				if (tempList == null) {
					tempList = new ArrayList<>();
					
					if(!( allottedAppointmentMins < appointmentSlotDurationInMins)) {
						mLogger.info("Adding to slot as allottedAppointmentMins is greater than org duration:"+allottedAppointmentMins+"  org:"+appointmentSlotDurationInMins);
						if(!(bookedAppointmentMins>=allottedAppointmentMins)) {
							mLogger.info("Adding to slot as bookedAppointmentMins is greater than org duration:"+allottedAppointmentMins+"  org:"+appointmentSlotDurationInMins);
							/*tempList.add(displaySlot+"::`::"+slot);
							map.put(key, tempList);*/
							if(estimatedMins != null && estimatedMins<=(allottedAppointmentMins-bookedAppointmentMins)) {
								tempList.add(displaySlot+"::`::"+slot);
								map.put(key, tempList);
							} else {
								mLogger.info("*****Estimated Completion time for the Workorder activity is greater than the allottd minutes: Estimation completion time in Minutes:"+estimatedMins+",   Allotted MInutes:"+allottedAppointmentMins);
							}
							
						} else {
							mLogger.info("*****bookedAppointmentMins for the slot:"+slot+"    is reached max allottedAppointmentMins, hence discarding showing in slots:");
						}
						
					} else {
						map.put(key, tempList);
						mLogger.info("*****Allotted mins for the slot:"+slot+"    is Zero/Empty/Null/Less than the Slot duration mins, hence discarding showing in slots:");
					}
					
				} else {
					if (!tempList.contains(displaySlot)) {
						
						if(!( allottedAppointmentMins < appointmentSlotDurationInMins)) {
							if(!(bookedAppointmentMins>=allottedAppointmentMins)) {
//								tempList.add(displaySlot+"::`::"+slot);
								if(estimatedMins != null && estimatedMins<=(allottedAppointmentMins-bookedAppointmentMins)) {
									tempList.add(displaySlot+"::`::"+slot);
								} else {
									mLogger.info("*****2Estimated Completion time for the Workorder activity is greater than the allottd minutes: Estimation completion time in Minutes:"+estimatedMins+",   Allotted MInutes:"+allottedAppointmentMins);
								}
								
							} else {
								mLogger.info("*****2bookedAppointmentMins for the slot:"+slot+"    is reached allottedAppointmentMins, hence discarding showing in slots:");
							}
							
							
						} else {
							mLogger.info("*****2Allotted mins for the slot:"+slot+"    is empty/null, hence discarding showing in slots:");
						}
					}
				}
			}
		} catch (Exception e) {
			mLogger.error("Exception occured while loading the One time url available slots", e);
		}
		
		int i = 0;
		for (String key : map.keySet()) {

			JSONObject jsobjectTemp = new JSONObject();
			jsobjectTemp.put(key, map.get(key));
			jsonArray.add(i++, jsobjectTemp);
		}

		jsobject.put("response", jsonArray);
		jsobject.put("tenantName", tenantName);		// added to pass the tenant info
		jsobject.put("installId", installId);		// added to pass the tenant info

		mLogger.info("Get available slots:json::"+jsobject.toString());

		mLogger.info(jsobject.toString());
		mLogger.info("=========================================");
		mLogger.info("Consolidated DateSlot Info Map:"+map);
		mLogger.info("<<getAvailableSlots---END");
		return jsobject;

	}

	private Map<String,String> getTenantIdNameMap() {
		Map<String,String> tenantMap = new HashMap<>();
		String tenantDetails = DataAccessFactory.instance().getTenantDetails();
		if(tenantDetails!=null){
			List<String> teantsList =  Stream.of(tenantDetails.split(":"))
				     .map(String::trim)
				     .collect(Collectors.toList());
			if(teantsList!=null && !teantsList.isEmpty()){
				for(String tenant : teantsList){
					String [] tenantArr = tenant.split(",");
					if(tenantArr!=null && tenantArr.length==2){
						tenantMap.put(tenantArr[0], tenantArr[1]);
					}
				}
			}
		}
		return tenantMap;
	}
	
	
	private Map<String,String> getTenantNameIdMap() {
		Map<String,String> tenantMap = new HashMap<>();
		String tenantDetails = DataAccessFactory.instance().getTenantDetails();
		if(tenantDetails!=null){
			List<String> teantsList =  Stream.of(tenantDetails.split(":"))
				     .map(String::trim)
				     .collect(Collectors.toList());
			if(teantsList!=null && !teantsList.isEmpty()){
				for(String tenant : teantsList){
					String [] tenantArr = tenant.split(",");
					if(tenantArr!=null && tenantArr.length==2){
						tenantMap.put(tenantArr[1], tenantArr[0]);
					}
				}
			}
		}
		return tenantMap;
	}

		
		public static String getCurrentDateInISOFormat(String dateFormat, String timeZone) {
			if(dateFormat == null)
				dateFormat = ISODate.ISO_FORMAT;
			if(timeZone == null || timeZone.isEmpty())
				timeZone = ISODate.defaultTimeZone;
			Calendar currentTime = Calendar.getInstance();
	        SimpleDateFormat dateFormatter = new SimpleDateFormat(dateFormat);
	        dateFormatter.setTimeZone(TimeZone.getTimeZone(timeZone));
	        String today = dateFormatter.format(currentTime.getTimeInMillis());
	        
		return today;
	}


		public OrganizationDocument getOperatingAreas(Request request, Config config) {
 			Map<String, String> filters = request.getParameters();
			List<OrganizationDocument> operatingAreas = new ArrayList<OrganizationDocument>();
			config.setExternalTenant(String.valueOf(config.getTenantId()));
 
			try {
				mLogger.info(">> getOperatingAreas" + filters);

				String operatingAreaResource = ResourceURLs.organizations;
				FilterCriteria filterCriteria = new FilterCriteria();
				FilterDTO filter;

				filter = new FilterDTO();
				filter.setAttribbuteName("levelCode");
				filter.setOperator("EQ");
				filter.addValue("L2");
				filterCriteria.addFilter(filter);
				
			if (!StringUtils.isEmpty(filters.get("orgName"))) {
				filter = new FilterDTO();
				filter.setAttribbuteName("orgName");
				filter.setOperator("EQ");
				filter.addValue(filters.get("orgName"));
				filterCriteria.addFilter(filter);
			}
			

				if(operatingAreaResource != null){
					String queryParam = DocumentFactory.getQueryParamFromCriteria(filterCriteria, null, config);

					if(queryParam != null && !queryParam.equals("")){
						operatingAreaResource = operatingAreaResource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
					}

					JsonObject orgoutput = APICalling.callGETAPI(config.getUrl() + operatingAreaResource, config.getTenantId() + "", config.getToken());
					JsonArray jsonArray = null;

					if(orgoutput != null && orgoutput.containsKey("list")){
						jsonArray = (JsonArray) orgoutput.get("list");
						operatingAreas = (List<OrganizationDocument>) DocumentFactory.createListOfClassObjectFromJson(jsonArray,
								OrganizationDocument.class, config.getTenantId()+"");
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
				mLogger.error( "Exception occurred while getting the operatingAreas : -"+ config.getUserName() +" : "+ e.getMessage());
				throw new ESCloudException("Exception occurred while getting the operatingAreas");
			}

			
			OrganizationDocument orgDoc = null;
			if(operatingAreas != null && !operatingAreas.isEmpty())
				orgDoc = operatingAreas.get(0);
			
			mLogger.info( "<< getOperatingAreas..");

			return orgDoc;
 		}

	private String getWorkOrderOperatingArea(String woId) {
		mLogger.info(">>>>>getWorkOrderOperatingArea:zone:::"+woId);

		String queryDate = "select zone " + "from kg_region_zone_mapping " + "where "
				+ "region_name in " + "(select  " + "work_order_region "
				+ "from kg_one_time_url " + "where work_order_id=?) ";

		PreparedStatement pstmtDate = null;
		ResultSet rsDate = null;
		ResultSet rsRegionZone = null;
		PreparedStatement pstmtRegionZone = null;
		Connection con = null;
		String zone = "";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 con = com.es.surfbi.util.ConnectionManager.instance().getConnection();
			pstmtDate = con.prepareStatement(queryDate);
			pstmtDate.setString(1, woId);
			rsDate = pstmtDate.executeQuery();
			while (rsDate.next()) {
				zone = rsDate.getString("zone");

			}
			mLogger.info("getWorkOrderOperatingArea:zone:::"+zone);

		} catch (SQLException e) {
			e.printStackTrace();
			mLogger.error("Unable to execute the query - getMasterConditionsDashboardPage", e);
			try {
				throw new DataAccessException(ErrorCode.ERR_EXECUTE_QUERY, e);
			} catch (DataAccessException e1) {
				e1.printStackTrace();
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch (DataAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				// ConnectionManager.instance().cleanUp(rs, pstmt, null);
				if (rsDate != null) {
					rsDate.close();
				}
				if (rsRegionZone != null) {
					rsRegionZone.close();
				}
				if (pstmtDate != null) {
					pstmtDate.close();
				}
				if (pstmtRegionZone != null) {
					pstmtRegionZone.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

//		if (dateList.size() >= 2) {
//		list.add(dateList.get(0));
//		list.add(dateList.get(dateList.size() - 1));
//		} else {
//		}
	
		return zone;
	}
	
	public void insertIntoStaging(String ENTITY_NAME, String ENTITY_NUMBER, String ERROR_MESSAGE, String ERROR_DESCRIPTION,String payload,Config config) {
		mLogger.info(">> Processing insertIntoStaging..START ");
		Connection con = null;
		PreparedStatement pstmt = null;
		
		try {
			/* pwd encrypt change*/
			// commented to restrict opening new con on every req
			 /*con =  ConnectionManager.instance().getConnection(config.getAttribute2(), config.getAttribute3(), 
					 SurfBIUtil.decrypt(config.getAttribute4()));*/
			Class.forName("com.mysql.cj.jdbc.Driver");
			 con = com.es.surfbi.util.ConnectionManager.instance().getConnection();
			 
			/*con = JDBCUtil.getConnection("mysql", config.getAttribute2(), config.getAttribute3(), 
					SurfBIUtil.decrypt(config.getAttribute4()), config.getTenantId()); // Conection pooling has been used
*/			
	
//			String dbUrl = "jdbc:mysql://c-uat-dev.ct4dtkgum6qd.us-west-2.rds.amazonaws.com:3306/smb_dev_customer_data";
//			
//				String userName ="kgadmin";
//				String pwd ="c55RkA9l";



			String sql = IQueryConstants.insertDataFromKgToCg;
			pstmt = con.prepareStatement(sql);
//			String tenantId = "138";
//			Integer tenantId= ResourceURLs.esCloudTenant;
			
			Integer tenantId= config.getTenantId();

			pstmt.setString(1, ENTITY_NAME);
			pstmt.setString(2, ENTITY_NUMBER);
			pstmt.setString(3, ERROR_MESSAGE);
			pstmt.setString(4, ERROR_DESCRIPTION);
			pstmt.setTimestamp(5, new java.sql.Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(6, new java.sql.Timestamp(System.currentTimeMillis()));
//			pstmt.setInt(7, Integer.parseInt(tenantId));
			pstmt.setInt(7, tenantId);
			pstmt.setString(8, payload);
			mLogger.info("Staging Query:  "+pstmt!= null ?pstmt.toString():"Null");

			int rs = pstmt.executeUpdate();
			// stmt.execute();
		} catch (Exception se) {
			se.printStackTrace();
			mLogger.info(">> Exception occured while inserting records in to insertIntoStaging: ",se);
		} finally {
			try {
				ConnectionManager.instance().cleanUp(null, pstmt, con);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		mLogger.info(">> Processing insertIntoStaging..END ");
	}

	public static void main(String[] args) throws Exception{
		
		String contextPath = "D:/KloudGin/MyProjects/GreenLight_New/GreenLight_CodeBase/InstallService/WebContent/WEB-INF/conf/InstallService.properties";		
		DataAccessFactory.instance().setContextPath(contextPath);
		
		// call initPropeties method
		DataAccessFactory.instance().initProperties();
		
		
		String attr1 = DataAccessFactory.instance().getProperty("ESCLOUD_SERVER_URL");
		String attr2 = DataAccessFactory.instance().getProperty(SQL_URL);
		String attr3 = DataAccessFactory.instance().getProperty(SQL_USER_NAME);
		String attr4 = DataAccessFactory.instance().getProperty(SQL_PASSWORD);
		mLogger.info("*****IDICG-InstallDateTime-CG-MYSQL attrs url--attr1::"+attr1+"   attr2:"+attr2+"  user:"+attr3+"   pwd:"+attr4);
		Config cgCoonfig = new Config();
		cgCoonfig.setAttribute1(attr1);
		cgCoonfig.setAttribute2(attr2);
		cgCoonfig.setAttribute3(attr3);
		cgCoonfig.setAttribute4(attr4);
		cgCoonfig.setUrl("https://gbdemo.kloudgin.com/");
		cgCoonfig.setTenantId(201);
		cgCoonfig.setUserName("gauravw");
		cgCoonfig.setToken("D83E6965F05DA6E9438CA0261ECDE5E6");
		
		
		String sts = new WorkOrderDAOImpl().updateIDIInstallDateAndTime("914187",
				"Install", "08-09-2019", "09:00 AM", cgCoonfig);
		
		
		
		
		Connection con= null;
		
		String today32 = getCurrentDateInISOFormat(ISODate.ISO_FORMAT, ISODate.defaultTimeZone);
		mLogger.info("*****today date:"+today32);
		String todayDateOnly34 = ISODate.convertFormats(today32, ISODate.ISO_FORMAT, ISODate.MONTH_DAY_FORMAT);
		String todayDateOnly23 = ISODate.convertBetweenFormats(today32, ISODate.ISO_FORMAT, ISODate.MONTH_DAY_FORMAT);
		mLogger.info("*****todayDateOnly:"+todayDateOnly23);
		
		
		String highTime = "09:00 AM";
		Date date = new Date();
//		SimpleDateFormat dateFormat = new SimpleDateFormat("hh:mm aa", Locale.US);
		SimpleDateFormat dateFormat = new SimpleDateFormat("hh:mm aa");
		dateFormat.setTimeZone(TimeZone.getTimeZone(ISODate.defaultTimeZone));
		
		String currentDateStr = dateFormat.format(date); 
		Calendar cal = Calendar.getInstance();
		
        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm aa");
        sdf.setTimeZone(TimeZone.getTimeZone(ISODate.defaultTimeZone));
        System.out.println( sdf.format(cal.getTime()) );
        
        Calendar cal2 = Calendar.getInstance();
        cal2.setTimeZone(TimeZone.getTimeZone(ISODate.defaultTimeZone));
        cal2.set(Calendar.HOUR_OF_DAY,10);
        cal2.set(Calendar.MINUTE,30);
        cal2.set(Calendar.SECOND,0);
        cal2.set(Calendar.MILLISECOND,0);

        Date wd = cal.getTime();
		
		
		try {
			Date str = dateFormat.parse(currentDateStr);
			Date str2 = dateFormat.parse(highTime);
			mLogger.info("System Current Date ==" + dateFormat.parse(currentDateStr).toString() + "Given Date " + dateFormat.parse(highTime));
			if(dateFormat.parse(currentDateStr).after(dateFormat.parse(highTime))) {
				System.out.println("ffff");
			}
			
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		/*try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");  
			 con=  DriverManager.getConnection(  
			"jdbc:mysql:// kg-dev-rds.ct4dtkgum6qd.us-west-2.rds.amazonaws.com:3306/kg_customer_greenlight","roamuat","mysqlroamuat");  
//			 con =  ConnectionManager.instance().getConnection("jdbc:mysql:// kg-dev-rds.ct4dtkgum6qd.us-west-2.rds.amazonaws.com:3306/kg_customer_greenlight", 
//					 "roamuat", "mysqlroamuat");
		}
			 catch (Exception e) {
				e.printStackTrace();
			}*/
		String ssss = "https://cuatmobile.kloudgin.com/ESCloud/";
		String gg = ssss.replace("ESCloud/", "");
			 
		
//		JSONObject slots = new KloudGinAPI().getAvailableSlots("", null, con);
		
		
		String today = ISODate.getCurrentDateInISOFormat(); //2019-08-06T14:30:00.000-0400
		String todayDateOnly = ISODate.convertBetweenFormats(today, ISODate.ISO_FORMAT, ISODate.MONTH_DAY_FORMAT);
		Date today2 = ISODate.today(ISODate.defaultTimeZone);  //Wed Aug 07 09:30:00 IST 2019 Wed Aug 07 04:00:00 UTC 2019
		String today3 =ISODate.todayAsString(ISODate.ISO_FORMAT, ISODate.defaultTimeZone); //2019-08-07T00:00:00.000-0400
		
		String ll = getCurrentDateInISOFormat(ISODate.ISO_FORMAT, ISODate.defaultTimeZone);
		
		 	Date currentDate = new Date();
	        Calendar currentTime = Calendar.getInstance();
	        SimpleDateFormat etDf = new SimpleDateFormat(ISODate.ISO_FORMAT);
	        etDf.setTimeZone( TimeZone.getTimeZone("America/New_York") );
	        String d = etDf.format(currentTime.getTimeInMillis());
	        String todayDateOnly2 = ISODate.convertBetweenFormats(d, ISODate.ISO_FORMAT, ISODate.MONTH_DAY_FORMAT);
	        System.out.println(etDf.format(currentTime.getTimeInMillis()));
		
		System.out.println("dddd:"+today);
		
		
		Date dueDate = ISODate.parse("2019-07-09T19:59:59.000-0400", ISODate.ISODateFormatCrewCalendar, ISODate.defaultTimeZone);
		mLogger.info( "ONe time url appointmentStartDate DueDate: : " + dueDate);
		Date dueDateDayEndDate = ISODate.getDayEndWithMilliSecsZero(dueDate, ResourceURLs.defaultTimeZone);
		mLogger.info( "ONe time url appointmentStartDate dueDateDayEndDate: : " + dueDateDayEndDate);
		String  dueDateDayEndString = ISODate.toString(dueDateDayEndDate, ISODate.ISODateFormat);
		mLogger.info( "ONe time url appointmentStartDate dueDateDayEndString: : " + dueDateDayEndString);

		// {"list":[{"active":true,"masterRecordOverrideFlag":false,"userDefined":{},"arrivalDate":"2019-03-14","arrivalTime":"12:00:00","departureDate":"2019-03-14","departureTime":"14:00:00","slotDuration":"120","arrivalTimeInMillis":1552590000000}]}
		KloudGinAPI kapi = new KloudGinAPI();
		// kapi.getAvailableSlots("67ED5E4BDDE10ABA1D2C594A2A63B2C0", null);
		Request request = new Request();
		Config config = new Config();
		config.setUrl("https://cdev.kloudgin.com/kloudgin-fsmapi/");
		config.setToken("6149CF5198D67EAF203B6BD404987E92");
		request.setParameter("date", "09-Apr-2019");
		request.setParameter("slot", "11:00:00 to 12:00:00");
		request.setParameter("logicalPriority", "P2");
		request.setParameter("workOrderId", "3ce633eeb9c3b8bc6922c40226ac7783");

		IntegrationLayerResponse response = kapi.updateWOWithAppointment(request, config);
//		OrganizationDocument org = kapi.getWOOperatingArea("Greenlight East Zone", config);
		Request req = new Request();
		req.setParameter("orgName", "Greenlight East Zone");
//		List<OrganizationDocument> res = kapi.getOperatingAreas(req, config);

		// List<Response> responseList = response.getResponseList();
		// for(Response res:responseList ){
		// System.out.println(res.getResponseData());
		// }

		// String xml= "<?xml version=\"1.0\" encoding=\"UTF-8\"?><response
		// status=\"ok\">"
		// + "<tokenId>lo8mdn7bientr71b5kn1kote90</tokenId> "
		// +
		// "<ax242:fsmApitokenId>DDA7B0208A61E893629EC4865000F500</ax242:fsmApitokenId>"
		// +
		// "<ax242:fsmApiUrl>https://cdev.kloudgin.com/kloudgin-fsmapi/</ax242:fsmApiUrl>
		// "
		// + "</response>";
		// DocumentBuilderFactory factory =
		// DocumentBuilderFactory.newInstance();
		// DocumentBuilder builder;
		// InputSource is;
		// try {
		// builder = factory.newDocumentBuilder();
		// is = new InputSource(new StringReader(xml));
		// org.w3c.dom.Document doc = builder.parse(is);
		// NodeList list = doc.getElementsByTagName("tokenId");
		//
		// System.out.println(list.item(0).getTextContent());
		// list = doc.getElementsByTagName("ax242:fsmApitokenId");
		// System.out.println(list.item(0).getTextContent());
		// } catch (ParserConfigurationException e) {
		// } catch (org.xml.sax.SAXException e) {
		// } catch (IOException e) {
		// }
	}
	
	public ContactsDocument getContacts(String id, String tenantName) throws ESCloudException {
		UserDTO userDTO = getUserDTO(tenantName);
		Config config = new Config();
		config.setExternalTenant(userDTO.getInstallId());
		config.setUrl(userDTO.getFsmApiUrl());
		config.setTenantId(Integer.valueOf(userDTO.getInstallId()));
		config.setToken(userDTO.getToken());
		
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
		mLogger.info( ">> getContacts");
		ContactsDocument contactsDoc = null;
		try {
			String contactsResource = ResourceURLs.contact;
			if (contactsResource != null) {
				contactsResource = contactsResource + "/" + id;
				JsonObject contactsOuput = APICalling.callGETAPI(APIUrl + contactsResource, tenantId, config.getToken());
				if(contactsOuput!=null){
					contactsDoc = (ContactsDocument) DocumentFactory.createClassObjectFromJson(contactsOuput, ContactsDocument.class, tenantId);
				}
				
			}
		} catch (Exception e) {
			e.printStackTrace();
			mLogger.error( "Exception occurred while getting the ContactsDetails: -" + id + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the ContactsDetails");
		}
		mLogger.info( "<< getContacts");
		return contactsDoc;
	}
	
	
	private String getTenantIdFromTenantName(String tennatName){
		String installId = "";
		switch(tennatName){
			case "UTILITIESAQUA":
				installId = "3008";
				break;
			case "KGICSAQUA":
				installId = "3007";
				break;
			case "KGICS2":
				installId = "3006";
				break;
			case "KGICS":
				installId = "303";
				break;
			case "UtilitiesT1":
				installId = "301";
				break;
			
			case "KGICSAQUILA":
				installId = "3012";
				break;
			
			case "UTILITIESAQUILA":
				installId ="3011";
				break;
				
			case "SomaGroup":
				installId = "3010";
				break;
				
			case "pasadena":
				installId = "3013";
				break;
		}
	return installId;
	}
}
