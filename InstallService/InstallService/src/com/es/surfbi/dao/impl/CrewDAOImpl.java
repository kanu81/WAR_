package com.es.surfbi.dao.impl;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.json.JsonArray;
import javax.json.JsonObject;

import org.apache.commons.lang.StringUtils;

import com.es.surfbi.dao.ICrewDAO;
import com.es.surfbi.documents.AuthRoleDocument;
import com.es.surfbi.documents.CrewAssignmentDocument;
import com.es.surfbi.documents.CrewDocument;
import com.es.surfbi.documents.CrewHeartBeatDocument;
import com.es.surfbi.documents.CrewStatusDocument;
import com.es.surfbi.documents.CustomerDocument;
import com.es.surfbi.documents.OrganizationDocument;
import com.es.surfbi.documents.PlanOrganizationDocument;
import com.es.surfbi.documents.ResourcePersonDocument;
import com.es.surfbi.documents.TimeCardDocument;
import com.es.surfbi.documents.TimeTemplate;
import com.es.surfbi.documents.UserDocument;
import com.es.surfbi.documents.VehicleUsageLogDocument;
import com.es.surfbi.documents.WorkOrderDocument;
import com.es.surfbi.dto.CrewResourceDTO;
import com.es.surfbi.dto.FilterCriteria;
import com.es.surfbi.dto.FilterDTO;
import com.es.surfbi.util.APICalling;
import com.es.surfbi.util.DateUtils;
import com.es.surfbi.util.DocumentFactory;
import com.es.surfbi.util.ESCloudException;
import com.es.surfbi.util.ISODate;
import com.es.surfbi.util.MasterDetatilWBUtil;
import com.es.surfbi.util.Messages;
import com.es.surfbi.util.ResourceURLs;
import com.fcs.surfbi.generic.ws.client.dto.Config;
import com.fcs.surfbi.generic.ws.client.dto.IntegrationLayerResponse;
import com.fcs.surfbi.generic.ws.client.dto.Request;
import com.fcs.surfbi.generic.ws.client.dto.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.sf.json.JSONObject;

public class CrewDAOImpl implements ICrewDAO {
	private static final Logger	log	= LoggerFactory.getLogger(CrewDAOImpl.class);

	public static List<String> roleList = null;

	static {
		roleList = new ArrayList<String>();
		roleList.add("localManager"); //For maximo

	}
	// private IWorkOrderDAO workOrderDAO = new WorkOrderDAOImpl();
	// public HashMap<String, String> crewCurrentShiftTimeLogIdMap = new
	// HashMap<String, String>();

	private static String hideCurrentWorkOrderInfo = "Admin Activity Ended,Admin Activity In Progress,Shift Ended,Shift Started,Activity Ended,Shift not started,Travel to Office In Progress,Travel to Office Ended,Break In Progress,Break Ended";

	// public HashMap<String, ResourcePersonDocument> esUsernameCrewIdMap = new
	// HashMap<String, ResourcePersonDocument>();
	@Override
	public String getVehicleIdsForCrew(String crewId, Config config) throws ESCloudException {
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
		String delimetedVehicleIds = null;
		try {
			String crewResource = ResourceURLs.getCrewDetails;
			if (crewResource != null) {
				crewResource = crewResource.replace("#crew#", crewId);
				JsonObject crewOuput = APICalling.callGETAPI(APIUrl + crewResource, tenantId, config.getToken());
				JsonArray assignedVehicles = (JsonArray) crewOuput.get("assignedVehicles");
				for (int i = 0; i < assignedVehicles.size(); i++) {
					delimetedVehicleIds = delimetedVehicleIds + ":`:" + assignedVehicles.get(i).toString().replace("\"", "");
				}
			}
		} catch (Exception e) {
		log.error( "Exception occurred while getting the vehicleIds for Crew : -" + crewId + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the vehicleIds for Crew ");
		}
		if (delimetedVehicleIds == null)
			return null;
		else
			return delimetedVehicleIds.substring(3);
	}
	
	@Override
	public IntegrationLayerResponse addAdditonalTimeRequired(Request request, Config config) {
		log.info( "<< params for addAdditonalTimeRequired : " + request.getParameters());
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		try {
			Map<String, String> filters = null;
			Map<String, Object> inputParams = new HashMap<String, Object>();
			String workOrderResource = ResourceURLs.additionalMinutes;
			if(request.getJsontext()!=null)
				filters = MasterDetatilWBUtil.getMasterParams(request.getJsontext());
			else
				filters = request.getParameters();
	
			String workOrderId=null;
			String reason=null;
			String timeInMin=null;
			String finalQuery=null;
			// Showing error message if input was given in double value
			if (filters.containsKey("timeInMin") && filters.get("timeInMin") != null && !filters.get("timeInMin").equals("")) {
			    //String regex = "\\d+(\\.\\d+)*";
			    if (filters.get("timeInMin").contains(".") || filters.get("timeInMin").contains("-")) {
			    	return DocumentFactory.setErrorReponseForPostRequests(new ESCloudException(
						       "Enter the valid Minutes"), "" + config.getTenantId());
			    }
			   }	
			if(filters.containsKey("workOrderId") && filters.get("workOrderId") != null && !filters.get("workOrderId").equals(""))
				workOrderId=filters.get("workOrderId");
			if(filters.containsKey("reason") && filters.get("reason") != null && !filters.get("reason").equals(""))
				reason=filters.get("reason");
			if(filters.containsKey("timeInMin") && filters.get("timeInMin") != null && !filters.get("timeInMin").equals(""))
				timeInMin=filters.get("timeInMin");
				
			// Preparing query String 
			if(workOrderId!=null && !workOrderId.equals("") && reason!=null && !reason.equals("") && timeInMin!=null && !timeInMin.equals("")){
				finalQuery="?workOrderId="+workOrderId+"&timeInMin="+timeInMin+"&reason="+URLEncoder.encode(reason, "utf-8");
			}else if(workOrderId!=null && !workOrderId.equals("") && timeInMin!=null && !timeInMin.equals("")){
				finalQuery="?workOrderId="+workOrderId+"&timeInMin="+timeInMin;
			}else{
				return null;
			}
			String paramsPayload = DocumentFactory.getInputPayloadFromMap(inputParams, config, "POST");
			if(finalQuery != null && !finalQuery.equals("")){
				workOrderResource = workOrderResource +finalQuery;
			}
			
		log.info( "paramsPayload for posting : " + config.getUrl() + workOrderResource);
			JsonObject jsonResponse = APICalling.callPOSTOrPUTAPI(config.getUrl() + workOrderResource, paramsPayload,
					"" + config.getTenantId(), "POST", config.getToken());
			
		log.info( "jsonResponse after posting : " + jsonResponse);
			response = DocumentFactory.parseResponseForPostRequests(jsonResponse, "" + config.getTenantId());
			if (response != null && response.getResponseList() != null) 
			{
				Response responseDTO = response.getResponseList().get(0);
		log.info(
						"Status Code : " + responseDTO.getStatusCode() + " Message : " + responseDTO.getStatusMsg());
				if (responseDTO.getStatusCode() == 0) 
				{
					responseDTO.setStatusMsg("Additional time added successfully.");
					
				} else 
				{
					responseDTO.setStatusMsg("Uanble to add Additional time.");

				}
			}
			
		} catch (Exception e) {
		log.info( ">> Exception occured in addAdditonalTimeRequired : " + e.getMessage());
		}
			return response;
	}


	@Override
	public CrewDocument getCrewDetails(String crewId, Config config) throws ESCloudException {
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
		log.info( ">> getCrewDetails " + crewId);
		CrewDocument crewDoc = null;
		try {
			String crewResource = ResourceURLs.getCrewDetails;
			if (crewResource != null) {
				crewResource = crewResource.replace("#crew#", crewId);
				JsonObject crewOuput = APICalling.callGETAPI(APIUrl + crewResource, tenantId, config.getToken());
				crewDoc = (CrewDocument) DocumentFactory.createClassObjectFromJson(crewOuput, CrewDocument.class, tenantId);
			}
		} catch (Exception e) {
			e.printStackTrace();
		log.error( "Exception occurred while getting the CrewDetails: -" + crewId + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the CrewDetails");
		}
		log.info( "<< getCrewDetails");
		return crewDoc;
	}

	@Override
	public IntegrationLayerResponse getCustomerLeads(Request request, Config config) throws ESCloudException {
		return getLeads(request, config, "customerLeads");
	}

	@Override
	public IntegrationLayerResponse getDirectorOfOperations(Request request, Config config) throws ESCloudException {
		return getLeads(request, config, "Dir Of Operations");
	}

	@Override
	public IntegrationLayerResponse getSitePerformanceOwners(Request request, Config config) throws ESCloudException {
		return getLeads(request, config, "SPO");
	}

	@Override
	public IntegrationLayerResponse getRegionalOwners(Request request, Config config) throws ESCloudException {
		return getLeads(request, config, "RPO");
	}

	public IntegrationLayerResponse getLeads(Request request, Config config, String type) {
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		CustomerDocument customerDocument = null;
		Map<String, String> filters = request.getParameters();
		log.info( ">> getReps : " + filters);

		log.info( ">> getLeads for search craitrai: " + request.getSerachCriteria());
		try {
			String resource = ResourceURLs.customer;
			String repName = null;
			String repId = null;
			if ("SalesRep".equalsIgnoreCase(type)) {

				request.setParameter("assignedRoleIds", "BusinessDevelopmentRep");
			}
			if ("customerLeads".equalsIgnoreCase(type)) {

				request.setParameter("assignedRoleIds", "CustomerLead");
			}
			if ("Dir Of Operations".equalsIgnoreCase(type)) {

				request.setParameter("assignedRoleIds", "DirectorOfOperations");
			}
			if ("RPO".equalsIgnoreCase(type)) {

				request.setParameter("assignedRoleIds", "RegionalPerformanceOwner");
			}
			if ("SPO".equalsIgnoreCase(type)) {

				request.setParameter("assignedRoleIds", "SitePerformanceOwner");
			}
			if (filters.containsKey("customerId") && filters.get("customerId") != null && !"".equals(filters.get("customerId"))) {
				resource = resource + "/" + filters.remove("customerId");
				List<String> projection = new ArrayList<String>();
				projection.add("userDefined.celRepId");
				projection.add("userDefined.celRepName");
				projection.add("userDefined.customerLead");
				projection.add("userDefined.customerLeadId");
				projection.add("customerRepName");
				projection.add("customerRepId");
				Map<String, String> sortBy = new HashMap<String, String>();
				sortBy.put("value", "ASC_ORDER");

				JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());

				customerDocument = (CustomerDocument) DocumentFactory.createClassObjectFromJson(output, CustomerDocument.class, config.getTenantId()
						+ "");
				if ("SalesRep".equalsIgnoreCase(type)) {
					repName = customerDocument.customerRepName;
					repId = customerDocument.customerRepId;
				} else if ("CELRep".equalsIgnoreCase(type)) {
					Map<String, Object> userDefined = customerDocument.userDefined;
					if (userDefined != null) {
						if (userDefined.get("celRepId") != null)
							repId = (String) userDefined.get("celRepId");
						if (userDefined.get("celRepName") != null)
							repName = (String) userDefined.get("celRepName");
					}
				} else if ("customerLeads".equalsIgnoreCase(type)) {
					Map<String, Object> userDefined = customerDocument.userDefined;
					if (userDefined != null) {
						if (userDefined.get("customerLeadId") != null)
							repId = (String) userDefined.get("customerLeadId");
						if (userDefined.get("customerLead") != null)
							repName = (String) userDefined.get("customerLead");
					}
				}
			}

			// TODO Show all the Users for now, In each impl, the logic to
			// filter the sales rep list needs to be added
			// request.setParameter("jobCode", "Sales");
			response.setResponseList(parseForUsers(getUsers(request, config, true), config, repName, repId));
		} catch (Exception e) {
			e.printStackTrace();
		log.error( "Exception occurred while getting the SalesReps : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the SalesReps");
		}
		log.info( "<< getSalesReps");
		return response;
	}

	private List<Response> parseForUsers(List<UserDocument> crews, Config config, String repName, String repId) {

		Response responseDTO = null;
		List<Response> responseDTOs = new ArrayList<Response>();
		if (!StringUtils.isEmpty(repName)) {
			responseDTO = new Response();
			responseDTO.setResponseData("_id", repId);
			responseDTO.setResponseData("resourceName", repName);
			responseDTO.setResponseData("rpoResourceName", repName);
			responseDTO.setResponseData("customerLeadResourceName", repName);

			responseDTOs.add(responseDTO);
		}
		Map<String, String> filters = new HashMap<String, String>();
		Map<String, ResourcePersonDocument> resourceDTOs = getResourcesMap(filters, config);

		if (crews != null && crews.size() > 0) {
			UserDocument customerCrew = null;
			for (UserDocument crew : crews) {
				if ((crew.active == true && (repName == null || !repName.equalsIgnoreCase(crew.getName()))) && resourceDTOs != null
						&& resourceDTOs.containsKey(crew.resourceId)) {
					responseDTO = new Response();

					ResourcePersonDocument presondoc = null;
					responseDTO.setResponseData("_id", crew.resourceId);
					presondoc = resourceDTOs.get(crew.resourceId);
					responseDTO.setResponseData("resourceName", presondoc.firstName + " " + presondoc.lastName);
					responseDTO.setResponseData("rpoResourceName", presondoc.firstName + " " + presondoc.lastName);
					responseDTO.setResponseData("customerLeadResourceName", presondoc.firstName + " " + presondoc.lastName);
					responseDTO.setResponseData("userName", presondoc.userName);
		log.info(
							">> The Crew ResourcePersonDocuments Wo Defaulting  @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@: " + crew.getName());

					responseDTO.setResponseData("salesRepName", crew.firstName + " " + crew.lastName);
					responseDTO.setResponseData("customerLead", crew.firstName + " " + crew.lastName);

					responseDTOs.add(responseDTO);
				} else {
					customerCrew = crew;
		log.info( ">> The Crew Customer Lead  : " + customerCrew.userName);
				}
			}
			if (customerCrew != null && resourceDTOs != null && resourceDTOs.containsKey(customerCrew.resourceId)) {
				// setting customer based sales rep
				responseDTO = new Response();
				ResourcePersonDocument presondoc = null;
				responseDTO.setResponseData("_id", customerCrew.resourceId);
				presondoc = resourceDTOs.get(customerCrew.resourceId);
				responseDTO.setResponseData("resourceName", presondoc.firstName + " " + presondoc.lastName);
				responseDTO.setResponseData("rpoResourceName", presondoc.firstName + " " + presondoc.lastName);
				responseDTO.setResponseData("customerLeadResourceName", presondoc.firstName + " " + presondoc.lastName);
		log.info(
						">> The Crew ResourcePersonDocuments Wo Defaulting  @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@: " + customerCrew.getName());
				responseDTO.setResponseData("salesRepName", customerCrew.firstName + " " + customerCrew.lastName);
				responseDTO.setResponseData("customerLead", customerCrew.firstName + " " + customerCrew.lastName);

				responseDTOs.add(0, responseDTO);
			}
		}
		return responseDTOs;

	}

	@SuppressWarnings("unchecked")
	@Override
	public List<UserDocument> getUsers(Request request, Config config, boolean skipLoggedInUser) {
		List<UserDocument> users = new ArrayList<UserDocument>();
		log.info( ">> getUsers");
		try {
			Map<String, String> filters = request.getParameters();
			String sourceSystem = ResourceURLs.userInfo;
			if (sourceSystem != null) {
				FilterCriteria filterCriteria = new FilterCriteria();
				FilterDTO filter = new FilterDTO();
				filter.setAttribbuteName("active");
				filter.setOperator("EQ");
				filter.addValue(true);
				filterCriteria.addFilter(filter);
				if (filters.containsKey("assignedRoleIds") && filters.get("assignedRoleIds") != null) {
					filter = new FilterDTO();
					filter.setAttribbuteName("assignedRoleIds");
					filter.setOperator("EQ_CASE_INSENSITIVE");
					filter.addValue(filters.get("assignedRoleIds"));
					filterCriteria.addFilter(filter);
				}

				if (request.getSerachCriteria() != null && request.getSerachCriteria().trim().length() > 0) {
					filter = new FilterDTO();
					filter.setAttribbuteName("firstName");
					filter.setOperator("EQ_PATTERN");
					filter.addValue(request.getSerachCriteria().toLowerCase().trim());
					filterCriteria.addFilter(filter);
				}
				if (filters.containsKey("resourceId") && filters.get("resourceId") != null) {
					filter = new FilterDTO();
					filter.setAttribbuteName("resourceId");
					filter.setOperator("IN");
					filter.addValue(filters.get("resourceId"));
					filterCriteria.addFilter(filter);
				}

				if (!skipLoggedInUser) {
					filter = new FilterDTO();
					filter.setAttribbuteName("userName");
					filter.setOperator("EQ_CASE_INSENSITIVE");
					filter.addValue(config.getUserName());
					filterCriteria.addFilter(filter);
				}

				String queryParam = DocumentFactory.getQueryParamFromCriteria(filterCriteria, null, config);
		log.info( "" + queryParam);
				if (queryParam != null && !queryParam.equals("")) {
					sourceSystem = sourceSystem + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject sourceOutput = APICalling.callGETAPI(config.getUrl() + sourceSystem, config.getTenantId() + "",
						config.getToken());
				if (sourceOutput != null && sourceOutput.containsKey("list")) {
					JsonArray list = (JsonArray) sourceOutput.get("list");
					users = (List<UserDocument>) DocumentFactory.createListOfClassObjectFromJson(list, UserDocument.class, config.getTenantId() + "");

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		log.error(
					"Exception occurred while getting the getUsers : -" + config.getUserName() + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getUsers");
		}
		log.info( "<< getUsers");
		return users;
	}

	public CrewDocument getCrewDetailsFromName(String crewName, Config config) throws ESCloudException {
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
		log.info( ">> getCrewDetailsFromName");
		CrewDocument crewDoc = null;
		try {
			String crewResource = ResourceURLs.crew;

			Map<String, String> filters = new HashMap<String, String>();
			filters.put("crewName", crewName);

			String queryParam = DocumentFactory.getQueryParamFromMap(filters, null, config);

			if (queryParam != null && !queryParam.equals("")) {
				crewResource = crewResource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
			}
			JsonObject crewOuput = APICalling.callGETAPI(APIUrl + crewResource, tenantId, config.getToken());

			JsonArray list = (JsonArray) crewOuput.get("list");
			if (list != null && list.size() > 0) {
				JsonObject resourceJson = (JsonObject) list.get(0);
				crewDoc = (CrewDocument) DocumentFactory.createClassObjectFromJson(resourceJson, CrewDocument.class, config.getTenantId() + "");
			}
		} catch (Exception e) {
		log.error( "Exception occurred while getting the CrewDetails: -" + crewName + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the CrewDetails");
		}
		log.info( "<< getCrewDetailsFromName");
		return crewDoc;
	}

	@SuppressWarnings("unchecked")
	public String getVehicleAssignmentsForCrew(String crewId, Config config) throws ESCloudException {
		String delimetedVehicleIds = null;
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
		try {
			String crewResource = ResourceURLs.getCrewAssigments;
			if (crewResource != null) {
				// crewResource = crewResource.replace("#crew#", crewId);
				Map<String, String> filtersMap = new HashMap<String, String>();
				filtersMap.put("crewId", crewId);
				filtersMap.put("assignmentType", "VEHICLE");
				String queryParam = DocumentFactory.getQueryParamFromMap(filtersMap, null, config);
				if (queryParam != null && !queryParam.equals("")) {
					crewResource = crewResource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject crewOuput = APICalling.callGETAPI(APIUrl + crewResource, tenantId, config.getToken());
				if (crewOuput != null && crewOuput.containsKey("list")) {
					JsonArray list = (JsonArray) crewOuput.get("list");
					List<CrewAssignmentDocument> crewAssignmentDocs = (List<CrewAssignmentDocument>) DocumentFactory.createListOfClassObjectFromJson(
							list, CrewAssignmentDocument.class, config.getTenantId() + "");
					for (CrewAssignmentDocument assignementDoc : crewAssignmentDocs) {
						delimetedVehicleIds = delimetedVehicleIds + ":`:" + assignementDoc.assignmentId;
					}
				}
			}
		} catch (Exception e) {
		log.error( "Exception occurred while getting the vehicleIds for Crew : -" + crewId + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the vehicleIds for Crew ");
		}
		if (delimetedVehicleIds == null)
			return null;
		else
			return delimetedVehicleIds.substring(3);
	}

	public String getCrewsCurrentVehicle(String crewId, Config config) throws ESCloudException {
		String vehicleId = null;
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
		try {
			String vehicleusagelogResource = ResourceURLs.vehicleusagelog;
			if (vehicleusagelogResource != null) {
				// crewResource = crewResource.replace("#crew#", crewId);
				Map<String, String> filtersMap = new HashMap<String, String>();
				filtersMap.put("crewId", crewId);
				Map<String, String> sortByMap = new HashMap<String, String>();
				sortByMap.put("transactionDate", "DESC_ORDER");
				String queryParam = DocumentFactory.getQueryParamFromMap(filtersMap, sortByMap, config);
				if (queryParam != null && !queryParam.equals("")) {
					vehicleusagelogResource = vehicleusagelogResource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject crewOuput = APICalling.callGETAPI(APIUrl + vehicleusagelogResource, tenantId, config.getToken());
				JsonArray list = (JsonArray) crewOuput.get("list");
				VehicleUsageLogDocument vechielUsageLog = null;
				JsonObject json = null;
				if (list.size() > 0)
					json = list.getJsonObject(0);
				vechielUsageLog = (VehicleUsageLogDocument) DocumentFactory.createClassObjectFromJson(json, VehicleUsageLogDocument.class, tenantId);
				vehicleId = vechielUsageLog.vehicleId;
			}
		} catch (Exception e) {
		log.error( "Exception occurred while getting the vehicleIds for Crew : -" + crewId + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the vehicleIds for Crew ");
		}
		return vehicleId;
	}

	@SuppressWarnings("unchecked")
	public List<String> getResourceAssignmentsForCrew(String crewId, Config config) throws ESCloudException {
		List<String> resourceIds = new ArrayList<String>();
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
		try {
			String crewResource = ResourceURLs.getCrewAssigments;
			if (crewResource != null) {
				// crewResource = crewResource.replace("#crew#", crewId);
				Map<String, String> filtersMap = new HashMap<String, String>();
				filtersMap.put("crewId", crewId);
				filtersMap.put("assignmentType", "RESOURCE");
				String queryParam = DocumentFactory.getQueryParamFromMap(filtersMap, null, config);
				if (queryParam != null && !queryParam.equals("")) {
					crewResource = crewResource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject crewOuput = APICalling.callGETAPI(APIUrl + crewResource, tenantId, config.getToken());
				if (crewOuput != null && crewOuput.containsKey("list")) {
					JsonArray list = (JsonArray) crewOuput.get("list");
					List<CrewAssignmentDocument> crewAssignDocs = (List<CrewAssignmentDocument>) DocumentFactory.createListOfClassObjectFromJson(
							list, CrewAssignmentDocument.class, config.getTenantId() + "");
					for (CrewAssignmentDocument assignementDoc : crewAssignDocs) {
						resourceIds.add(assignementDoc.assignmentId);
					}
				}
			}
		} catch (Exception e) {
		log.error( "Exception occurred while getting the vehicleIds for Crew : -" + crewId + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the vehicleIds for Crew ");
		}
		return resourceIds;
	}

	@SuppressWarnings("unchecked")
	/*public Map<String, ResourcePersonDocument> getResourcesForCrewOnADay(String crewId, String date, Config config) {
		Map<String, ResourcePersonDocument> resourceDTOs = new HashMap<String, ResourcePersonDocument>();
		Set<String> resIds = new HashSet<String>();

		FilterCriteria resourceFilter = new FilterCriteria();
		List<FilterDTO> filterDTOs = new ArrayList<FilterDTO>();

		FilterDTO dateDTO = new FilterDTO();
		dateDTO.setAttribbuteName("date");
		dateDTO.setOperator("IN");
		dateDTO.addValue(date);

		FilterDTO crewDTO = new FilterDTO();
		crewDTO.setAttribbuteName("crewId");
		crewDTO.setOperator("IN");
		crewDTO.addValue(crewId);

		filterDTOs.add(dateDTO);
		filterDTOs.add(crewDTO);

		resourceFilter.setFilters(filterDTOs);

		String crResource = ResourceURLs.crewResAssoc;

		String json = DocumentFactory.getQueryParamFromCriteria(resourceFilter, null, config);
		try {

			if (json != null) {
				crResource = crResource + "?query=" + URLEncoder.encode(json, "utf-8");
			}

			JsonObject planOutput = APICalling.callGETAPI(config.getUrl() + crResource, "" + config.getTenantId(), config.getToken());
			if (planOutput != null && planOutput.containsKey("list")) {
				JsonArray planlist = (JsonArray) planOutput.get("list");
				List<CrewResourceDTO> crewResourceDocs = (List<CrewResourceDTO>) DocumentFactory.createListOfClassObjectFromJson(planlist,
						CrewResourceDTO.class, config.getTenantId() + "");
		log.info( "Number of tasks retrieved is " + planlist.size());

				for (CrewResourceDTO cr : crewResourceDocs) {
					if (cr.crewId != null && cr.resourceMap != null && cr.resourceMap.size() > 0 && cr.date != null) {
						ArrayList<HashMap<String, String>> resources = cr.resourceMap;

						for (HashMap<String, String> resMap : resources) {
							if (resMap != null && resMap.containsKey("resId")) {
								resIds.add(resMap.get("resId"));
							}

						}
					}

				}
			}

			if (resIds == null || resIds.size() == 0) {
				String crewAssignmentResource = ResourceURLs.crewAssignment;
				crewAssignmentResource = crewAssignmentResource.replace("#crew#", crewId);

				Map<String, String> crewFilters = new HashMap<String, String>();
				crewFilters.put("assignmentType", "RESOURCE");

				String crjson = DocumentFactory.getQueryParamFromMap(crewFilters, null, config);

				if (crjson != null) {
					crewAssignmentResource = crewAssignmentResource + "?query=" + URLEncoder.encode(crjson, "utf-8");
				}

				JsonObject resOutput = APICalling.callGETAPI(config.getUrl() + crewAssignmentResource, "" + config.getTenantId(),
						config.getToken());
				if (resOutput.containsKey("resources")) {
					JsonArray planlist = (JsonArray) resOutput.get("resources");
					List<CrewAssignment> assignments = (List<CrewAssignment>) DocumentFactory.createListOfClassObjectFromJson(planlist, CrewAssignment.class,
							config.getTenantId() + "");
					for (CrewAssignment crewAssignment:assignments) {
						resIds.add(crewAssignment.assignmentId);
					}
				}

			}

			if (resIds != null && resIds.size() > 0) {
				String buf = null;
				for (String res : resIds) {
					if (buf == null || buf.isEmpty())
						buf = res;
					else
						buf = buf + ":`:" + res;
				}
				Map<String, String> resFilters = new HashMap<String, String>();
				resFilters.put("id", buf);
				resourceDTOs = new CrewDAOImpl().getResourcesMap(resFilters, config);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resourceDTOs;
	}
*/
	public static void main(String[] args) {
		Request request = new Request();
		request.setParameter("_id", "944de6159eafa136c907f0feae6ec760");
		request.setParameter("userName", "channa");
		Config config = new Config();
		config.setUrl("https://goldenbuilddev.kloudgin.com/kloudgin-fsmapi/");
		config.setUserName("nshaik");
		config.setTenantId(69);
		config.setToken("A9B685BFD9524F59A255DDEB7F977ACF");
	
		new CrewDAOImpl().getResources(request, config);
	}

	@Override
	public List<String> getResourceIdsForCrew(String crewId, Config config) throws ESCloudException {
		List<String> resourceIds = new ArrayList<String>();
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
		try {
			String crewResource = ResourceURLs.getCrewDetails;
			if (crewResource != null) {
				crewResource = crewResource.replace("#crew#", crewId);
				JsonObject crewOuput = APICalling.callGETAPI(APIUrl + crewResource, tenantId, config.getToken());
				JsonArray assignedResources = (JsonArray) crewOuput.get("assignedResources");
				for (int i = 0; i < assignedResources.size(); i++) {
					resourceIds.add(assignedResources.get(i).toString().replace("\"", ""));
				}
			}
		} catch (Exception e) {
		log.error( "Exception occurred while getting the vehicleIds for Crew : -" + crewId + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the vehicleIds for Crew ");
		}
		return resourceIds;
	}

	@Override
	public Response updateHeartBeatInfo(Config config, String latitude, String longitude, String APIUrl) throws ESCloudException {
		log.info( ">> updateHeartBeatInfo");
		Response responseDTO = new Response();
		try {
			Map<String, Object> paramsMap = new HashMap<String, Object>();
			paramsMap.put("resourceName", config.getUserName());
			paramsMap.put("deviceId", "0");
			Map<String, Object> crewLocation = new HashMap<String, Object>();
			paramsMap.put("crewLocation", crewLocation);
			if (latitude == null || latitude.equals("(null)")) {
				crewLocation.put("latitude", "");
				crewLocation.put("longitude", "");
			} else {
				crewLocation.put("latitude", latitude);
				crewLocation.put("longitude", longitude);
			}
			/*
			 * String inputPayload =
			 * DocumentFactory.getInputPayloadFromMap(paramsMap, config,
			 * "POST");
			 */
			/*
			 * JsonObject output=APICalling.callPOSTOrPUTAPI( config.getUrl() +
			 * ResourceURLs.createHeartBeatInfo + AppConstants.QUERY_APPENDER +
			 * inputPayload, "", "" + config.getTenantId(),
			 * AppConstants.METHOT_POST, config.getToken());
			 */
			JsonObject output = DocumentFactory.callPOSTAPIWithQuery1(paramsMap, ResourceURLs.createHeartBeatInfo, config);

			if ("\"OK\"".equalsIgnoreCase(output.get("status").toString())) {
				responseDTO.setStatusCode(0);
			} else {
				responseDTO.setStatusCode(1);
			}
			JsonArray msgs = (JsonArray) output.get("msg");
			JsonObject msg = (JsonObject) msgs.get(0);
			responseDTO.setStatusMsg(msg.get("details").toString());

		log.info( "Status Code : " + responseDTO.getStatusCode() + " Message : " + responseDTO.getStatusMsg());
			if (responseDTO.getStatusCode() == 0) {
				//responseDTO.setStatusMsg("Heart beat updated successfully");
			}
		} catch (Exception e) {
		log.error(
					"Exception occurred in updateHeartBeatInfo : -" + config.getUserName() + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred in updateHeartBeatInfo");
		}
		log.info( "<< updateHeartBeatInfo");
		return responseDTO;
	}

	@Override
	public Response updateHeartBeatInfo(String crewId, Config config, String latitude, String longitude, String APIUrl) throws ESCloudException {
		log.info( ">> updateHeartBeatInfo");
		Response responseDTO = new Response();
		try {
			String updateHeartBeatInfo = ResourceURLs.updateHeartBeatInfo;
			if (updateHeartBeatInfo != null && crewId != null) {

				// updateHeartBeatInfo = updateHeartBeatInfo.replace("#crew#",
				// crewId); // Commenting as this can also go in the payload

				// Constructing the jsonPayload for POST - using the Map<String,
				// Object> , as the jsonPayload is of hierarchical structure
				Map<String, Object> paramsMap = new HashMap<String, Object>();
				paramsMap.put("crewId", crewId);
				paramsMap.put("deviceId", "0");
				Map<String, Object> crewLocation = new HashMap<String, Object>();
				paramsMap.put("crewLocation", crewLocation);
				if (latitude == null || latitude.equals("(null)")) {
					crewLocation.put("latitude", "");
					crewLocation.put("longitude", "");
				} else {
					crewLocation.put("latitude", latitude);
					crewLocation.put("longitude", longitude);
				}
				String inputPayload = DocumentFactory.getInputPayloadFromMap(paramsMap, config, "POST");
				JsonObject ouput = APICalling.callPOSTOrPUTAPI(APIUrl + updateHeartBeatInfo, inputPayload, "" + config.getTenantId(), "POST",
						config.getToken());
				if ("\"OK\"".equalsIgnoreCase(ouput.get("status").toString())) {
					responseDTO.setStatusCode(0);
				} else {
					responseDTO.setStatusCode(1);
				}
				JsonArray msgs = (JsonArray) ouput.get("msg");
				JsonObject msg = (JsonObject) msgs.get(0);
				responseDTO.setStatusMsg(msg.get("details").toString());

		log.info(
						"Status Code : " + responseDTO.getStatusCode() + " Message : " + responseDTO.getStatusMsg());
				if (responseDTO.getStatusCode() == 0) {
					responseDTO.setStatusMsg(Messages.getProperty("KG007", "Heart Beat","successfully",""));
				} else {
					responseDTO.setStatusMsg(Messages.getProperty("KG010", "Heart Beat","",""));
				}
			} else {
				throw new ESCloudException("Mandatory params to update Heartbeat are not available ");
			}
		} catch (Exception e) {
		log.error( "Exception occurred in updateHeartBeatInfo : -" + crewId + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred in updateHeartBeatInfo");
		}
		log.info( "<< updateHeartBeatInfo");
		return responseDTO;
	}

	/*
	 * public Response updateHeartBeatInfo(Config config, String latitude,
	 * String longitude) throws ESCloudException { String tenantId =
	 * config.getTenantId()+""; log.info(tenantId+"",
	 * ">> updateHeartBeatInfoWithConfig"); Response responseDTO = new
	 * Response(); try{ String updateHeartBeatInfo =
	 * ResourceURLs.updateHeartBeatInfo; if(updateHeartBeatInfo != null &&
	 * latitude != null && longitude != null){
	 * 
	 * //updateHeartBeatInfo = updateHeartBeatInfo.replace("#crew#", crewId); //
	 * Commenting as this can also go in the payload ResourcePersonDocument
	 * person = getResourceDetailsForESUsername(config); responseDTO =
	 * updateHeartBeatInfo(person.crewId, tenantId, latitude, longitude,
	 * config.getUrl()); }else{ throw new ESCloudException(
	 * "updateHeartBeatInfoWithConfig : Mandatory params to update Heartbeat are not available "
	 * ); } }catch (Exception e) { log.error(tenantId,
	 * "Exception occurred in updateHeartBeatInfoWithConfig : -"+
	 * config.getUserName() +" : "+ e.getMessage()); throw new
	 * ESCloudException("Exception occurred in updateHeartBeatInfoWithConfig");
	 * } log.info(tenantId+"", "<< updateHeartBeatInfoWithConfig");
	 * return responseDTO; }
	 */
	@Override
	public ResourcePersonDocument getCrewResourceAssociationDetailsForESUsername(Config config) throws ESCloudException {
		ResourcePersonDocument person = null;
		log.info( ">> getResourceDetailsForESUsername");
		try {
			String crewResource = ResourceURLs.resourceQuery;
			if (crewResource != null) {
				crewResource = crewResource.replace("#ADUsername#", config.getUserName());
				String tenantId = ResourceURLs.getTenantId(config) + "";
				if (config.getExternalTenant() != null)
					tenantId = config.getExternalTenant();
				crewResource = crewResource.replace("#tenantId#", tenantId);
				JsonObject crewOuput = APICalling.callGETAPI(
						config.getUrl() + ResourceURLs.resource + "?query=" + URLEncoder.encode(crewResource, "utf-8"), config.getTenantId() + "",
						config.getToken());
				JsonArray list = (JsonArray) crewOuput.get("list");

				JsonObject resourceJson = (JsonObject) list.get(0);
				person = (ResourcePersonDocument) DocumentFactory.createClassObjectFromJson(resourceJson, ResourcePersonDocument.class,
						config.getTenantId() + "");
				if ((person.crewId == null || person.crewId.trim().length() == 0) && person.assignedCrewIds != null
						&& person.assignedCrewIds.size() > 0) {
					person.crewId = person.assignedCrewIds.get(0);
				}

			}
			crewResource = ResourceURLs.getCrewResAssocByUserName;
			if (crewResource != null) {
				crewResource = crewResource.replace("#userName#", person.userName);
				crewResource = crewResource + "?tenantId="  + "&timeZone=" + ISODate.defaultTimeZone;
				JsonObject crewOuput = APICalling.callGETAPI(config.getUrl() + crewResource, config.getTenantId() + "", config.getToken());
				// JsonArray list = (JsonArray) crewOuput.get("list");
				// JsonObject jObj = list.getJsonObject(0);
				// String str = jObj.toString();
				String test = (String) crewOuput.get("list").toString();
				// String test1[] = test.substring(1,
				// test.length()-1).split(",");
				test = test.substring(2, test.length() - 2);
				test = test.replace("\\", "");
				JsonObject json = (JsonObject) DocumentFactory.createJsonFromString(test, config.getTenantId() + "");

				// JsonObject resourceJson = (JsonObject)json.get(0);
				// person = (ResourcePersonDocument)
				// DocumentFactory.createClassObjectFromJson(resourceJson,
				// ResourcePersonDocument.class, config.getTenantId()+"");
				if (person != null && json != null && json.containsKey("crewId") && json.containsKey("resourceId")) {
					person.crewId = json.getString("crewId");
					person.resourceId = json.getString("resourceId");
					person.id = json.getString("resourceId");
				}
				// person.crewId = "5ba17c5b6dd2205a55a2442612e959b0";
				// person.resourceId = "39088066db52b1829f531f94f612f922";

			}
		} catch (Exception e) {
			e.printStackTrace();
		log.error(
					"Exception occurred while getting the Resource details for the es user : -" + config.getUserName() + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the Resource details for the es user ");
		}
		log.info( "<< getResourceDetailsForESUsername");

		return person;
	}

	@Override
	public ResourcePersonDocument getResourceDetailsForESUsername(Config config) throws ESCloudException {
		ResourcePersonDocument resourcePersonDocument = new ResourcePersonDocument();
		log.info( ">> getResourceDetailsForESUsername");
		try {
			String crewResource = ResourceURLs.resourceQuery;
			if (crewResource != null) {
				crewResource = crewResource.replace("#ADUsername#", config.getUserName());
				String tenantId = ResourceURLs.getTenantId(config) + "";
				if (config.getExternalTenant() != null)
					tenantId = config.getExternalTenant();
				crewResource = crewResource.replace("#tenantId#", tenantId);
				JsonObject crewOuput = APICalling.callGETAPI(
						config.getUrl() + ResourceURLs.resource + "?query=" + URLEncoder.encode(crewResource, "utf-8"), config.getTenantId() + "",
						config.getToken());
				JsonArray list = (JsonArray) crewOuput.get("list");
				if (list != null && list.size() > 0) {
					JsonObject resourceJson = (JsonObject) list.get(0);
					if (resourceJson != null)
						resourcePersonDocument = (ResourcePersonDocument) DocumentFactory.createClassObjectFromJson(resourceJson,
								ResourcePersonDocument.class, config.getTenantId() + "");
					if ((resourcePersonDocument.crewId == null || resourcePersonDocument.crewId.trim().length() == 0)
							&& resourcePersonDocument.assignedCrewIds != null && resourcePersonDocument.assignedCrewIds.size() > 0) {
						resourcePersonDocument.crewId = resourcePersonDocument.assignedCrewIds.get(0);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		log.error(
					"Exception occurred while getting the Resource details for the es user : -" + config.getUserName() + " : " + e.getMessage());
			// throw new
			// ESCloudException("Exception occurred while getting the Resource details for the es user ");
		}
		log.info( "<< getResourceDetailsForESUsername");

		return resourcePersonDocument;
	}

	@Override
	// Set the Appropriare logType in the request.getParameters() Map
	public JsonArray getCrewTimeLogRecords(Map<String, String> filters, Map<String, String> sortBy, Config config) throws ESCloudException {
		JsonArray list = null;
		// String APIUrl = config.getUrl();
		// String tenantId = ""+config.getTenantId();
		try {
			String timeLogResource = ResourceURLs.crewTimelog;
			if (timeLogResource != null) {
				// timeLogResource = timeLogResource.replace("#crew#",
				// filters.get("crewId")); // Commenting as crewId can also go
				// in the input payload
				// Construct the query Payload
				String resource = config.getUrl() + timeLogResource;
				String queryParam = DocumentFactory.getQueryParamFromMap(filters, sortBy, config);
				if (queryParam != null && !queryParam.equals("")) {
					resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject jsonResponse = APICalling.callGETAPI(resource, "" + config.getTenantId(), config.getToken());
				// 3. End date the previous shifts that are open
				if (jsonResponse.containsKey("list"))
					list = jsonResponse.getJsonArray("list");
			}
		} catch (Exception e) {
		log.error( "Exception occurred in getCrewTimeLogRecords: " + e.getMessage());
			e.printStackTrace();
			throw new ESCloudException("Exception occurred in getCrewTimeLogRecords : " + e.getMessage());
		}

		return list;
	}

	/*
	 * private IntegrationLayerResponse endOpenTimeLogs(Map<String, String>
	 * filters, String tenantId) { IntegrationLayerResponse response = null;
	 * try{ log.info(tenantId, ">> endOpenTimeLogs"); String
	 * crewTimeLog = ResourceURLs.crewTimelog; if(crewTimeLog != null){ //
	 * crewTimeLog = crewTimeLog.replace("#crew#", filters.get("crewId")); //
	 * Commenting as crewId can also go in the input payload
	 * 
	 * // Construct the input Payload Map<String, Object> inputParams = new
	 * HashMap<String, Object>(); Map<String, String> crewLocationMap = new
	 * HashMap<String, String>(); crewLocationMap.put("latitude",
	 * filters.remove("latitude")); crewLocationMap.put("longitude",
	 * filters.remove("longitude"));
	 * 
	 * inputParams.putAll(filters);
	 * 
	 * inputParams.put("crewLocation", crewLocationMap);
	 * inputParams.put("endTime", ISODate.nowAsString());
	 * 
	 * String paramsPayload =
	 * DocumentFactory.getInputPayloadFromMap(inputParams, tenantId); JsonObject
	 * jsonResponse =
	 * APICalling.callPOSTOrPUTAPI(ResourceURLs.APIUrl+crewTimeLog,
	 * paramsPayload, tenantId, "PUT"); response =
	 * DocumentFactory.parseResponseForPostRequests(jsonResponse, tenantId); }
	 * }catch (Exception e) { log.error(tenantId,
	 * "Exception occurred in endOpenTimeLogs" + e.getMessage()); response =
	 * DocumentFactory.setErrorReponseForPostRequests(e, tenantId);
	 * e.printStackTrace(); } log.info(tenantId, "<< endOpenTimeLogs");
	 * return response; }
	 */

	@Override
	public IntegrationLayerResponse postOrPutCrewTimeLog(Map<String, String> filters, Config config, String requestMethod, String APIUrl) {
		IntegrationLayerResponse response = null;
		String tenantId = "" + config.getTenantId();
		try {
		log.info( ">> postOrPutCrewTimeLog");
			String crewTimeLog = ResourceURLs.crewTimelog;
			if (crewTimeLog != null) {
				// crewTimeLog = crewTimeLog.replace("#crew#",
				// filters.get("crewId")); // Commenting as crewId can also go
				// in the input payload

				// Construct the input Payload
		log.info( "Filters for the Input Payload : " + filters);
				Map<String, Object> inputParams = new HashMap<String, Object>();

				if ("PUT".equalsIgnoreCase(requestMethod)) {
					crewTimeLog = crewTimeLog + "/" + filters.remove("id");
				}
				if (filters.containsKey("latitude") && filters.get("latitude") != null && !filters.get("latitude").equals("")
						&& !filters.get("latitude").equals("(null)")) {
					Map<String, String> crewLocationMap = new HashMap<String, String>();
		log.info( "updating the lat and long " + filters.get("latitude") + "" + filters.get("longitude"));
					crewLocationMap.put("latitude", filters.remove("latitude"));
					crewLocationMap.put("longitude", filters.remove("longitude"));
					inputParams.put("crewLocation", crewLocationMap);
				} else {
					filters.remove("latitude");
					filters.remove("longitude");
				}

				inputParams.putAll(filters);
		log.info( "Constructing the Input Payload for : " + inputParams);

				String paramsPayload = DocumentFactory.getInputPayloadFromMap(inputParams, config, requestMethod);
		log.info( "Input Payload : " + paramsPayload);
				JsonObject jsonResponse = APICalling.callPOSTOrPUTAPI(APIUrl + crewTimeLog, paramsPayload, tenantId, requestMethod,
						config.getToken());
				response = DocumentFactory.parseResponseForPostRequests(jsonResponse, tenantId);
			}
		} catch (Exception e) {
		log.error( "Exception occurred in postOrPutCrewTimeLog" + e.getMessage());
			response = DocumentFactory.setErrorReponseForPostRequests(new ESCloudException("KG010", "time log event", "", ""),
					"" + config.getTenantId());
			e.printStackTrace();
		}
		log.info( "<< postOrPutCrewTimeLog");
		return response;
	}

/*	@Override
	public IntegrationLayerResponse getTodaySummary(Request request, Config config) throws ESCloudException {
		
		 * 1. Get the crewId for the es username 2. Call the summary API and get
		 * currentStatus, currentShiftTimeLogId and currentWorkOrderId
		 
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		List<Response> responseList = new ArrayList<Response>();
		Response responseDTO = new Response();
		responseList.add(responseDTO);
		response.setResponseList(responseList);

		if (request != null && config != null) {
			ResourcePersonDocument person = getCrewResourceAssociationDetailsForESUsername(config);
			WorkOrder currentWorkOrder = null;
			if (person != null) {
				CrewStatusDocument crewStatus = getSummaryForCrew(person.crewId, config);
				if (crewStatus == null || crewStatus.currentStatus == null || "Shift not Started".equalsIgnoreCase(crewStatus.currentStatus)) {
					crewStatus.currentStatus = "Shift not started";
					responseDTO.setResponseData("currentStatus", "Shift not started");
					responseDTO.setResponseData("workOrderNumber", "NA");
					responseDTO.setResponseData("currentWorkOrderId", "NA");
					responseDTO.setResponseData("description", "NA");
					responseDTO.setResponseData("workOrderStatus", "NA");
				} else {
					responseDTO.setResponseData("currentStatus", crewStatus.currentStatus);

		log.info( "Current Status : " + crewStatus.currentStatus);
					if (hideCurrentWorkOrderInfo.contains(crewStatus.currentStatus)) {
						responseDTO.setResponseData("workOrderNumber", "NA");
						responseDTO.setResponseData("currentWorkOrderId", "NA");
						responseDTO.setResponseData("description", "NA");
						responseDTO.setResponseData("workOrderStatus", "NA");
					} else if (crewStatus.currentWorkOrderId != null) {
						// Get the WOrk Order Details
						Request woDetailsRequest = new Request();
						Map<String, String> wofilters = new HashMap<String, String>();
						wofilters.put("workOrderId", crewStatus.currentWorkOrderId);
						// filters.put("workOrderStatus",
						// "Dispatched:`:Enroute:`:OnSite:`:InProgress:`:EnrouteDelayed:`:OnSiteDelayed:`:PendingCompletion");
						// //"Dispatched", "Enroute" , "OnSite"
						woDetailsRequest.setParameters(wofilters);
						List<WorkOrder> workOrders = DataAccessFactory.instance().getWorkOrderDAO()
								.getWorkOrders("taskDetails", woDetailsRequest, config);
						if (workOrders != null && workOrders.size() > 0) {
							currentWorkOrder = workOrders.get(0);
							responseDTO.setResponseData("workOrderNumber", currentWorkOrder.sourceWorkOrderId);
							responseDTO.setResponseData("currentWorkOrderId", currentWorkOrder.getWorkOrderId());
							responseDTO.setResponseData("description", (currentWorkOrder.getDescription() == null || "".equals(currentWorkOrder
									.getDescription().trim())) ? currentWorkOrder.sourceWorkOrderType : currentWorkOrder.sourceWorkOrderType + " - "
									+ currentWorkOrder.getDescription());
							responseDTO.setResponseData("workOrderStatus", currentWorkOrder.workOrderStatus);
						}

					}
				}
			}
		}
		return response;
	}*/

	@Override
	public CrewStatusDocument getSummaryForCrew(String crewId, Config config) throws ESCloudException {
		CrewStatusDocument crewStatus = null;
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
		try {
			JsonArray list = null;
			String crewSummaryResource = ResourceURLs.crewSummary;
			if (crewSummaryResource != null) {
				crewSummaryResource = crewSummaryResource.replace("#crew#", crewId);
				String resource = APIUrl + crewSummaryResource;
				JsonObject jsonResponse = APICalling.callGETAPI(resource, tenantId, config.getToken());
				if (jsonResponse != null) {
					// log.debug(tenantId,
					// "Json Response for summary API : "+ jsonResponse);
					if (jsonResponse.containsKey("list")) {
						list = jsonResponse.getJsonArray("list");
						if (list.size() > 0) {
							JsonObject crewStatusJson = list.getJsonObject(0);
							crewStatus = (CrewStatusDocument) DocumentFactory.createClassObjectFromJson(crewStatusJson, CrewStatusDocument.class,
									tenantId);
						}
					} else {
						crewStatus = (CrewStatusDocument) DocumentFactory.createClassObjectFromJson(jsonResponse, CrewStatusDocument.class, tenantId);
					}

				} else {
		log.error( "getSummaryForCrew : No results found for the given search criteria - crewId :" + crewId);
					// throw new
					// ESCloudException("getSummaryForCrew : No results found for the given search criteria - crewId :"
					// + crewId);
				}

			}
		} catch (Exception e) {
		log.error( "Exception occurred in getSummaryForCrew" + e.getMessage());
			e.printStackTrace();
			throw new ESCloudException("Exception occurred in getSummaryForCrew" + e.getMessage());
		}
		return crewStatus;
	}

	@Override
	public CrewStatusDocument getSummaryForCrewForSupervisorDashboard(String crewId, Config config) throws ESCloudException {
		CrewStatusDocument crewStatus = null;
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
		try {
			JsonArray list = null;
			String crewSummaryResource = ResourceURLs.crewSummaryForSupervisorDashboard;
			if (crewSummaryResource != null) {
				crewSummaryResource = crewSummaryResource.replace("#crew#", crewId);
				String resource = APIUrl + crewSummaryResource;
				JsonObject jsonResponse = APICalling.callGETAPI(resource, tenantId, config.getToken());
				if (jsonResponse != null) {
					if (jsonResponse.containsKey("list")) {
						list = jsonResponse.getJsonArray("list");
						if (list!=null && list.size() > 0) {
							JsonObject crewStatusJson = list.getJsonObject(0);
							crewStatus = (CrewStatusDocument) DocumentFactory.createClassObjectFromJson(crewStatusJson, CrewStatusDocument.class,
									tenantId);
						}
					} else {
						crewStatus = (CrewStatusDocument) DocumentFactory.createClassObjectFromJson(jsonResponse, CrewStatusDocument.class, tenantId);
					}

				} else {
		log.error( "getSummaryForCrew : No results found for the given search criteria - crewId :" + crewId);
				}
			}
		} catch (Exception e) {
		log.error( "Exception occurred in getSummaryForCrew" + e.getMessage());
			e.printStackTrace();
			throw new ESCloudException("Exception occurred in getSummaryForCrew" + e.getMessage());
		}
		return crewStatus;
	}
	
	/*
	 * private SummaryDTO getTimeLogCalculations(SummaryDTO summaryDTO, String
	 * crewId, String tenantId) throws ESCloudException{ JsonArray list = null;
	 * String timeLogResource = ResourceURLs.crewTimelog; if(timeLogResource !=
	 * null){ 1. Get the CrewId 2. Get the time log with filters crewId and
	 * startTime as currentDate
	 * 
	 * FilterCriteria filterCriteria = new FilterCriteria(); FilterDTO filter =
	 * new FilterDTO(); filter.setAttribbuteName("crewId");
	 * filter.setOperator("EQ"); filter.addValue(crewId);
	 * 
	 * filter = new FilterDTO(); filter.setAttribbuteName("startTime");
	 * filter.setOperator("GTE");
	 * filter.addValue(ISODate.getCurrentDateInISOFormat());
	 * 
	 * // timeLogResource = timeLogResource.replace("#crew#",
	 * filters.get("crewId")); // Commenting as crewId can also go in the input
	 * payload // Construct the query Payload String resource =
	 * ResourceURLs.APIUrl+timeLogResource; String queryParam =
	 * filterCriteria.toString(); if(queryParam != null &&
	 * !queryParam.equals("")){ resource = resource +
	 * "?query="+URLEncoder.encode(queryParam); } JsonObject jsonResponse =
	 * APICalling.callGETAPI(resource, tenantId); // 3. End date the previous
	 * shifts that are open list = jsonResponse.getJsonArray("list");
	 * 
	 * WorkOrderTimeLogDocument wo = null; List<WorkOrderTimeLogDocument> wos =
	 * new ArrayList<WorkOrderTimeLogDocument>(); double activityTime = 0;
	 * double travelTime = 0; double shiftTime = 0; double totalMileage = 0; for
	 * (int i = 0; i < list.size(); i++) { JsonObject woJson = (JsonObject)
	 * list.get(i); wo = (WorkOrderTimeLogDocument)
	 * DocumentFactory.createClassObjectFromJson(woJson,
	 * WorkOrderTimeLogDocument.class, tenantId);
	 * if(CrewTransactionType.SHIFT.equals(wo.logType)){
	 * 
	 * } wos.add(wo); } } return summaryDTO; }
	 */

	/*
	 * private SummaryDTO getTimeLogCalculations(SummaryDTO summaryDTO, String
	 * crewId, Config config) throws ESCloudException{ JsonArray list = null;
	 * String timeLogResource = ResourceURLs.crewTimelog; if(timeLogResource !=
	 * null){ 1. Get the CrewId 2. Get the time log with filters crewId and
	 * startTime as currentDate
	 * 
	 * Map<String, String > filters = new HashMap<String, String>();
	 * filters.put("shiftTimeLogId", summaryDTO.getCurrentShiftTimeLogId());
	 * list = getCrewTimeLogRecords(filters, null, config);
	 * WorkOrderTimeLogDocument wo = null; Long activityTime = new Long(0); Long
	 * travelTime = new Long(0); Long shiftTime = new Long(0); Long totalMiles =
	 * new Long(0); for (int i = 0; i < list.size(); i++) { JsonObject woJson =
	 * (JsonObject) list.get(i); wo = (WorkOrderTimeLogDocument)
	 * DocumentFactory.createClassObjectFromJson(woJson,
	 * WorkOrderTimeLogDocument.class, config.getTenantId()+"");
	 * if(CrewLogType.SHIFT.equals(wo.logType)){
	 * 
	 * }else if(CrewLogType.TRAVEL.equals(wo.logType) ||
	 * CrewLogType.OFFICE_TRAVEL.equals(wo.logType)){ if(wo.endOdometerReading
	 * != null && wo.startOdometerReading != null) totalMiles = totalMiles +
	 * wo.endOdometerReading - wo.startOdometerReading; travelTime = travelTime
	 * + ISODate.getTimeDifferenceBetweenDates(wo.startTime, getEndTime(wo),
	 * "millis"); }else if(CrewLogType.ACTIVITY.equals(wo.logType)){
	 * activityTime = activityTime +
	 * ISODate.getTimeDifferenceBetweenDates(wo.startTime, getEndTime(wo),
	 * "millis"); } } // Get the Shift Details filters = new HashMap<String,
	 * String>(); filters.put("id", summaryDTO.getCurrentShiftTimeLogId()); list
	 * = getCrewTimeLogRecords(filters, null, config); for (int i = 0; i <
	 * list.size(); i++) { JsonObject woJson = (JsonObject) list.get(i); wo =
	 * (WorkOrderTimeLogDocument)
	 * DocumentFactory.createClassObjectFromJson(woJson,
	 * WorkOrderTimeLogDocument.class, config.getTenantId()+"");
	 * if(CrewLogType.SHIFT.equals(wo.logType)){ shiftTime = shiftTime +
	 * ISODate.getTimeDifferenceBetweenDates(wo.startTime, getEndTime(wo),
	 * "millis"); if(wo.startTime != null){
	 * summaryDTO.setCurrentShiftStartTime(ISODate.convertFormat(wo.startTime,
	 * ISODate.MONTH_DAY_FORMAT_TIME_SLASH_SECS, config.getTenantId()+"")); } }
	 * 
	 * }
	 * summaryDTO.setTotalActivityTime(ISODate.convertMillisIntoHoursAndMinutes
	 * (activityTime));
	 * summaryDTO.setTotalShiftTime(ISODate.convertMillisIntoHoursAndMinutes
	 * (shiftTime));
	 * summaryDTO.setTotalTravelTime(ISODate.convertMillisIntoHoursAndMinutes
	 * (travelTime)); summaryDTO.setTotalMileage(totalMiles.toString());
	 * 
	 * } return summaryDTO; }
	 */

	/*
	 * private String getEndTime(WorkOrderTimeLogDocument wo){ if(wo.endTime ==
	 * null || "".equalsIgnoreCase(wo.endTime)) return ISODate.nowAsString();
	 * else return wo.endTime; }
	 */

	@Override
	public IntegrationLayerResponse updateHeartBeatInfo(Request request, Config config) throws ESCloudException {
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		try {
			String crewId = getResourceDetailsForESUsername(config).crewId;
			Response responseDTO = updateHeartBeatInfo(config, request.getCurrentLat(), request.getCurrentLong(), config.getUrl());
			List<Response> responseList = new ArrayList<Response>();
			responseList.add(responseDTO);
			response.setResponseList(responseList);
		} catch (Exception e) {
		log.error( "Exception occurred in updating the heartbeatInfo : " + e.getMessage());
			throw new ESCloudException("Exception occurred in updating the heartbeatInfo");
		}

		return response;
	}

	/*
	 * @Override public IntegrationLayerResponse updateHeartBeatInfo(Request
	 * request, Config config) throws ESCloudException{ IntegrationLayerResponse
	 * response = new IntegrationLayerResponse(); try { Response
	 * responseDTO=updateHeartBeatInfo(config, request.getCurrentLat(),
	 * request.getCurrentLong(), config.getUrl()); List<Response> responseList =
	 * new ArrayList<Response>(); responseList.add(responseDTO);
	 * response.setResponseList(responseList); }catch (Exception e) {
	 * log.error(""+config.getTenantId(),
	 * "Exception occurred in updating the heartbeatInfo : "+e.getMessage());
	 * throw new
	 * ESCloudException("Exception occurred in updating the heartbeatInfo"); }
	 * return response;
	 * 
	 * }
	 */

	/*
	 * private WorkOrderTimeLogDocument getStartOdometerReading(String
	 * currentShifTimeLogId, Config config, String crewId) throws
	 * ESCloudException{ WorkOrderTimeLogDocument woTimeLog = null; try{
	 * Map<String, String> filters = new HashMap<String, String>();
	 * filters.put("endTime", ""); filters.put("shiftTimeLogId",
	 * currentShifTimeLogId); filters.put("logType",
	 * CrewLogType.OFFICE_TRAVEL.toString());
	 * 
	 * Map<String, String> sortBy = new HashMap<String, String>();
	 * sortBy.put("startTime", "DESC_ORDER");
	 * 
	 * JsonArray openTravelList =
	 * DataAccessFactory.instance().getCrewDAO().getCrewTimeLogRecords
	 * (filters,sortBy, config); if(openTravelList != null &&
	 * openTravelList.size() > 0){ // 3c. If Present end date all those records.
	 * woTimeLog = (WorkOrderTimeLogDocument)
	 * DocumentFactory.createClassObjectFromJson
	 * (openTravelList.getJsonObject(0), WorkOrderTimeLogDocument.class,
	 * ""+config.getTenantId()); } }catch (Exception e) { throw new
	 * ESCloudException
	 * ("Exception occurred while getting the start odometer reading"); } return
	 * woTimeLog; }
	 */

	@Override
	public void setCurrentLatAndLong(Request request) throws ESCloudException {
		if (request != null) {
			if (request.getParameters() != null && request.getParameters().get("latitudeAndLongitude") != null
					&& !request.getParameters().get("latitudeAndLongitude").equals("")) {
				String latAndLong = request.getParameters().remove("latitudeAndLongitude");
				int commaIndex = latAndLong.indexOf(",");
				if (commaIndex != -1) {
					request.setCurrentLat(latAndLong.substring(0, commaIndex));
					request.setCurrentLong(latAndLong.substring(commaIndex + 1));
				}
			}
		}
	}

	public IntegrationLayerResponse updateCrewVehicleAssignment(Map<String, String> filters, Config config, String requestMethod, String APIUrl) {
		IntegrationLayerResponse response = null;
		try {
		log.info( ">> updateCrewVehicleAssignment");
			String crewTimeLog = ResourceURLs.getCrewAssigments;
			if (crewTimeLog != null) {
				// crewTimeLog = crewTimeLog.replace("#crew#",
				// filters.get("crewId")); // Commenting as crewId can also go
				// in the input payload

				// Construct the input Payload
		log.info( "Filters for the Input Payload : " + filters);
				Map<String, Object> inputParams = new HashMap<String, Object>();

				if (filters.containsKey("latitude") && filters.get("latitude") != null && !filters.get("latitude").equals("")) {
					Map<String, String> crewLocationMap = new HashMap<String, String>();
		log.info(
							"updating the lat and long " + filters.get("latitude") + "" + filters.get("longitude"));
					crewLocationMap.put("latitude", filters.remove("latitude"));
					crewLocationMap.put("longitude", filters.remove("longitude"));
					inputParams.put("crewLocation", crewLocationMap);
				}

				inputParams.putAll(filters);
		log.info( "Constructing the Input Payload for : " + inputParams);

				String paramsPayload = DocumentFactory.getInputPayloadFromMap(inputParams, config, requestMethod);
		log.info( "Input Payload : " + paramsPayload);
				JsonObject jsonResponse = APICalling.callPOSTOrPUTAPI(APIUrl + crewTimeLog, paramsPayload, "" + config.getTenantId(), requestMethod,
						config.getToken());
				response = DocumentFactory.parseResponseForPostRequests(jsonResponse, "" + config.getTenantId());
			}
		} catch (Exception e) {
			log.error("" + config.getTenantId(), "Exception occurred in postOrPutCrewTimeLog" + e.getMessage());//KG010
			response = DocumentFactory.setErrorReponseForPostRequests(new ESCloudException("KG010", "time log event", "", ""),
					"" + config.getTenantId());
			e.printStackTrace();
		}
		log.info( "<< postOrPutCrewTimeLog");
		return response;
	}

	@Override
	public IntegrationLayerResponse getResources(Request request, Config config) throws ESCloudException {

		IntegrationLayerResponse response = new IntegrationLayerResponse();
		response.setResponseList(parseForResources(getResourceDTOs(request, config, false), "" + config.getTenantId()));
		return response;

	}

	@Override
	public IntegrationLayerResponse getActiveResources(Request request, Config config) throws ESCloudException {

		IntegrationLayerResponse response = new IntegrationLayerResponse();
		response.setResponseList(parseForResources(getResourceDTOs(request, config, true), "" + config.getTenantId()));
		return response;

	}

	@SuppressWarnings("unchecked")
	public List<ResourcePersonDocument> getResourceDTOs(Request request, Config config, boolean onlyActive) {
		List<ResourcePersonDocument> crews = new ArrayList<ResourcePersonDocument>();
		log.info( ">> getResourceDTOs : " + request.getParameters());
		try {
			String resource = ResourceURLs.resource;
			if (resource != null) {
				Map<String, String> sortBy = new HashMap<String, String>();
				if("PromptData".equalsIgnoreCase(request.getRequestType()) || "EntityData".equalsIgnoreCase(request.getRequestType())){
					sortBy.put("userName", "ASC_ORDER");
				}else {
					sortBy.put("orgId", "ASC_ORDER");
				}
				String queryParam = "";
				Map<String, String> inputParams = new HashMap<String, String>();
				if (request.getSerachCriteria() != null && request.getSerachCriteria().trim().length() > 0) {
		log.info( ">> getSerachCriteria in Customers" + request.getSerachCriteria());
					FilterCriteria filterCriteria = new FilterCriteria();
					FilterDTO filter = new FilterDTO();

					Map<String, String> resourceParams = request.getParameters();
					String orgId = "";
					if (resourceParams != null && resourceParams.containsKey("orgId")) {
						orgId = resourceParams.remove("orgId");
					}
					if (orgId != null && orgId.trim().length() > 0) {
						filter = new FilterDTO();
						filter.setAttribbuteName("assignedOrgIds");
						filter.setOperator("IN");
						filter.addValue(orgId);
						filterCriteria.addFilter(filter);
					}
					if (resourceParams != null && resourceParams.size() > 0) {
						String[] tokens = null;
						for (Map.Entry<String, String> entry : resourceParams.entrySet()) {
							filter = new FilterDTO();
							filter.setAttribbuteName(entry.getKey());
							filter.setOperator("IN");
							if (entry.getValue() != null) {
								tokens = entry.getValue().split(ResourceURLs.PROMPT_DELIMITER);
								for (int i = 0; i < tokens.length; i++) {
									filter.addValue(tokens[i]);
								}
							} else {
								filter.addValue(entry.getValue());
							}

							filterCriteria.addFilter(filter);
						}
					}

					filter = new FilterDTO();
					filter.setAttribbuteName("userName");
					filter.setOperator("EQ_PATTERN");
					filter.addValue(request.getSerachCriteria().toLowerCase().trim());
					filterCriteria.addFilter(filter);
					
					if (onlyActive) {
						filter = new FilterDTO();
						filter.setAttribbuteName("active");
						filter.setOperator("IN");
						filter.addValue(true);
						filterCriteria.addFilter(filter);
					}

					queryParam = DocumentFactory.getQueryParamFromCriteria(filterCriteria, sortBy, null, config);
				}
				else if (request.getParameters().containsKey("_id") && request.getParameters().get("_id") != null
						&& request.getParameters().get("_id") != "" && request.getParameters().get("_id") != "null") {
					inputParams.put("_id", request.getParameters().get("_id"));
					queryParam = DocumentFactory.getQueryParamFromMap(inputParams, null, config);
				} else {
					if(request.getParameters().containsKey("resourceName") && !StringUtils.isEmpty(request.getParameters().get("resourceName"))) {
						request.getParameters().put("userName", request.getParameters().remove("resourceName"));
					}

					if (request.getParameters().containsKey("userName") && request.getParameters().get("userName") != null
							&& request.getParameters().get("userName") != "" && request.getParameters().get("userName") != "null") {
						inputParams.put("userName", request.getParameters().get("userName"));
						queryParam = DocumentFactory.getQueryParamFromMap(inputParams, null, config);
					} else if (request.getParameters().containsKey("resourceName") && request.getParameters().get("resourceName") != null
							&& request.getParameters().get("userName") != "" && request.getParameters().get("resourceName") != "null") {
						String resourceName = request.getParameters().remove("resourceName");
						String[] resources = resourceName.split(",");
						inputParams.put("lastName", resources[0].trim());
						if (resources.length > 1 && resources[1] != null)
							inputParams.put("firstName", resources[1].trim());
						queryParam = DocumentFactory.getQueryParamFromMap(inputParams, null, config);
					} else {
						Map<String, String> resourceParams = request.getParameters();
						String orgId = "";
						String crewId = "";

						if (resourceParams != null && resourceParams.containsKey("orgId")) {
							orgId = resourceParams.remove("orgId");
						}
						if (resourceParams != null && !resourceParams.isEmpty() && resourceParams.containsKey("crewId")) {
							crewId = resourceParams.remove("crewId");
						}
						FilterCriteria filterCriteria = new FilterCriteria();
						FilterDTO filter = new FilterDTO();

						// JsonArrayBuilder builder = Json.createArrayBuilder();

						if (resourceParams != null && resourceParams.size() > 0) {
							String[] tokens = null;
							for (Map.Entry<String, String> entry : resourceParams.entrySet()) {
								filter = new FilterDTO();
								filter.setAttribbuteName(entry.getKey());
								filter.setOperator("IN");
								if (entry.getValue() != null) {
									tokens = entry.getValue().split(ResourceURLs.DWB_DELIMITER);
									for (int i = 0; i < tokens.length; i++) {
										filter.addValue(tokens[i]);
									}
								} else {
									filter.addValue(entry.getValue());
								}

								filterCriteria.addFilter(filter);
							}
						}

						if (orgId != null && orgId.trim().length() > 0) {
							String[] tokens = orgId.split(ResourceURLs.DWB_DELIMITER);
							filter = new FilterDTO();
							filter.setAttribbuteName("assignedOrgIds");
							filter.setOperator("IN");
							for (int i = 0; i < tokens.length; i++) {
								filter.addValue(tokens[i]);
							}
							filterCriteria.addFilter(filter);
						}
						if (!StringUtils.isEmpty(crewId)) {
							filter = new FilterDTO();
							filter.setAttribbuteName("assignedCrewIds");
							filter.setOperator("IN");
							filter.addValue(crewId);
							filterCriteria.addFilter(filter);
						}

						if (onlyActive) {

							filter = new FilterDTO();
							filter.setAttribbuteName("active");
							filter.setOperator("IN");
							filter.addValue(true);
							filterCriteria.addFilter(filter);

						}

						queryParam = DocumentFactory.getQueryParamFromCriteria(filterCriteria, sortBy, config);
					}
				}
				if (queryParam != null && !queryParam.equals("")) {
					resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());
				if (output != null && output.containsKey("list")) {
					JsonArray list = (JsonArray) output.get("list");
					crews = (List<ResourcePersonDocument>) DocumentFactory.createListOfClassObjectFromJson(list, ResourcePersonDocument.class,
							config.getTenantId() + "");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		log.error(
					"Exception occurred while getting the resources : -" + config.getUserName() + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getResources");
		}
		log.info( "<< getResources");
		return crews;
	}

	private List<Response> parseForResources(List<ResourcePersonDocument> crews, String config) {
		return parseForResources(crews, config, null, null);
	}

	private List<Response> parseForResources(List<ResourcePersonDocument> resources, String config, String repName, String repId) {
		Response responseDTO = null;
		List<Response> responseDTOs = new ArrayList<Response>();
		if (repName != null) {
			responseDTO = new Response();
			responseDTO.setResponseData("_id", repId);
			responseDTO.setResponseData("resourceName", repName);

			responseDTOs.add(responseDTO);
		}
		if (resources != null && resources.size() > 0) {
			for (ResourcePersonDocument resource : resources) {
				if ((repName == null || !repName.equalsIgnoreCase(resource.userName))) {
					responseDTO = new Response();
					responseDTO.setResponseData("_id", resource.getId());
					//responseDTO.setResponseData("resourceName", crew.getName());
					responseDTO.setResponseData("resourceName", resource.userName);
					responseDTO.setResponseData("resourceId", resource.getId());
					responseDTO.setResponseData("orgId", resource.orgId);
					responseDTO.setResponseData("userName", resource.userName);
					responseDTO.setResponseData("sourceResourceId", resource.sourceResourceId);
					responseDTO.setResponseData("salesRepName", resource.firstName + " " + resource.lastName);
					responseDTO.setResponseData("firstName", resource.firstName == null ? "" : resource.firstName);
					responseDTO.setResponseData("lastName", resource.lastName == null ? "" : resource.lastName);
					responseDTO.setResponseData("emailId", resource.emailId == null ? "" : resource.emailId);
					responseDTO.setResponseData("primaryContactNumber", resource.primaryContactNumber == null ? ""
							: resource.primaryContactNumber);
					responseDTO.setResponseData("status", resource.active?"Active":"Inactive");
					if (!StringUtils.isEmpty(resource.hiringDate)) {
						try {
							responseDTO.setResponseData("hiringDate",
									ISODate.convertBetweenFormats(resource.hiringDate, ISODate.ISODateFormat, ISODate.MONTH_DAY_FORMAT));
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
					if (!StringUtils.isEmpty(resource.terminationDate)) {
						try {
							responseDTO.setResponseData("terminationDate",
									ISODate.convertBetweenFormats(resource.terminationDate, ISODate.ISODateFormat, ISODate.MONTH_DAY_FORMAT));
						} catch (Exception e) {
							e.printStackTrace();
						}
					}

					responseDTOs.add(responseDTO);
					
				}
			}

		}
		/*
		 * for(Response res : responseDTOs){ System.out.println(res.getResponseData());
		 * }
		 */
		return responseDTOs;
	}

	@Override
	public IntegrationLayerResponse getCrews(Request request, Config config) throws ESCloudException {

		IntegrationLayerResponse response = new IntegrationLayerResponse();
		response.setResponseList(parseForCrews(getCrewDTOs(request, config), "" + config.getTenantId()));
		return response;

	}

	@Override
	public IntegrationLayerResponse getActiveCrews(Request request, Config config) throws ESCloudException {

		IntegrationLayerResponse response = new IntegrationLayerResponse();
		response.setResponseList(parseForCrews(getActiveCrewDTOs(request, config), "" + config.getTenantId()));
		return response;

	}

	@Override
	public IntegrationLayerResponse getOnlyCrewNames(Request request, Config config) throws ESCloudException {

		IntegrationLayerResponse response = new IntegrationLayerResponse();
		response.setResponseList(parseForCrews(getOnlyCrewNamesDTOs(request, config), "" + config.getTenantId()));
		return response;

	}

	@SuppressWarnings("unchecked")
	public List<CrewDocument> getCrewDTOs(Request request, Config config) {

		List<CrewDocument> crews = new ArrayList<CrewDocument>();
		log.info( ">> getCrews3 : " + request.getParameters());
		try {
			String resource = ResourceURLs.crew;
			if (resource != null) {
				List<String> projection = new ArrayList<String>();
				projection.add("crewName");
				projection.add("orgId");
				projection.add("id");
				Map<String, String> filters = request.getParameters();

				if (filters.containsKey("orgId") && (filters.get("orgId") == null || filters.get("orgId").equals(""))) {
					filters.remove("orgId");
				}
				if (filters.containsKey("crewCategory") && (filters.get("crewCategory") == null || filters.get("crewCategory").equals(""))) {
					filters.remove("crewCategory");
				}

				FilterCriteria filterCriteria = new FilterCriteria();
				FilterDTO filter = new FilterDTO();
				for (Map.Entry<String, String> entry : filters.entrySet()) {
					filter = new FilterDTO();
					filter.setAttribbuteName(entry.getKey());
					filter.setOperator("IN");
					String value = entry.getValue();
					if (value != null && value.contains(ResourceURLs.PROMPT_DELIMITER)) {
						String split[] = value.split(ResourceURLs.PROMPT_DELIMITER);
						for (String val : split)
							filter.addValue(val);
					} else {
						filter.addValue(entry.getValue());
					}
					filterCriteria.addFilter(filter);
				}
				FilterDTO filter1 = new FilterDTO();
				filter1.setAttribbuteName("active");
				filter1.setOperator("IN");
				filter1.addValue(true);

				filterCriteria.addFilter(filter1);

				Map<String, String> sortBy = new HashMap<String, String>();
				sortBy.put("crewName", "ASC_ORDER");
				
				if(request.getSerachCriteria()!=null && request.getSerachCriteria().trim().length()>0){
					filter1 = new FilterDTO();
					filter1.setAttribbuteName("crewName");
					filter1.setOperator("EQ_PATTERN");
					filter1.addValue(request.getSerachCriteria().trim());
					filterCriteria.addFilter(filter1);
				}

				String queryParam = DocumentFactory.getQueryParamFromCriteria(filterCriteria, sortBy, config);
				if (queryParam != null && !queryParam.equals("")) {
					resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());

				JsonArray list = (JsonArray) output.get("list");
				if (list != null && list.size() > 0) {
					crews = (List<CrewDocument>) DocumentFactory.createListOfClassObjectFromJson(list, CrewDocument.class, "" + config.getTenantId());
				}

			}

		} catch (Exception e) {
			// e.printStackTrace();
		log.error(
					"Exception occurred while getting the getCrews : -" + config.getUserName() + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getCrews");
		}
		log.info( "<< getCrews");
		return crews;

	}

	@SuppressWarnings("unchecked")
	public List<CrewDocument> getActiveCrewDTOs(Request request, Config config) {
		List<CrewDocument> crews = new ArrayList<CrewDocument>();
		log.info( ">> getActiveCrewDTOs : " + request.getParameters());
		try {
			String resource = ResourceURLs.crew;
			if (resource != null) {
				Map<String, String> filters = request.getParameters();

				FilterCriteria filterCriteria = new FilterCriteria();
				FilterDTO filter = new FilterDTO();

				for (Map.Entry<String, String> entry : filters.entrySet()) {
					filter = new FilterDTO();
					filter.setAttribbuteName(entry.getKey());
					filter.setOperator("IN");
					String value = entry.getValue();
					if (value != null && value.contains(":`:")) {
						String split[] = value.split(":`:");
						for (String val : split)
							filter.addValue(val);
					} else {
						filter.addValue(entry.getValue());
					}
					filterCriteria.addFilter(filter);
				}

				filter = new FilterDTO();
				filter.setAttribbuteName("active");
				filter.setOperator("IN");
				filter.addValue(true);

				filterCriteria.addFilter(filter);

				String queryParam = DocumentFactory.getQueryParamFromCriteria(filterCriteria, null, config);
				if (queryParam != null && !queryParam.equals("")) {
					resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());
				if (output != null && output.containsKey("list")) {
					JsonArray list = (JsonArray) output.get("list");
					crews = (List<CrewDocument>) DocumentFactory.createListOfClassObjectFromJson(list, CrewDocument.class, config.getTenantId() + "");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		log.error(
					"Exception occurred while getting the getCrews : -" + config.getUserName() + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getCrews");
		}
		log.info( "<< getActiveCrewDTOs");
		return crews;
	}

	@SuppressWarnings("unchecked")
	public List<CrewDocument> getOnlyCrewNamesDTOs(Request request, Config config) {

		List<CrewDocument> crews = new ArrayList<CrewDocument>();
		// CrewDocument crew = null;
		log.info( ">> getCrews : " + request.getParameters());
		try {
			String resource = ResourceURLs.crew;
			if (resource != null) {
				List<String> projection = new ArrayList<String>();
				projection.add("crewName");
				projection.add("orgId");
				projection.add("_id");
				String orgFilter = null;
				Map<String, String> filters = request.getParameters();
				if (request.getParameters().containsKey("orgName") && request.getParameters().get("orgName") != null) {
					orgFilter = request.getParameters().remove("orgName");
					orgFilter = orgFilter.replace(ResourceURLs.PROMPT_DELIMITER, ":`:");
					if (orgFilter.length() > 0) {
						Map<String, String> orgFilters = new HashMap<String, String>();
						orgFilters.put("orgName", orgFilter);
						List<OrganizationDocument> orgList = new OrganizationsImpl().getOrgs(orgFilters, config);
						Map<String, String> orgNameIdMap = new HashMap<String, String>();
						if (orgList != null && orgList.size() > 0) {
							for (OrganizationDocument orgsDocument : orgList) {
								orgNameIdMap.put(orgsDocument.orgName, orgsDocument.getId());
							}
						}

						String[] orgNames = orgFilter.split(":`:");
						String orgIds = "";
						if (orgNames.length > 0) {
							for (int i = 0; i < orgNames.length; i++) {
								if ("".equalsIgnoreCase(orgIds)) {
									orgIds = orgNameIdMap.get(orgNames[i]);
								} else {
									orgIds += ":`:" + orgNameIdMap.get(orgNames[i]);
								}

							}
							filters.put("orgId", orgIds);
						}
					}
				} else if (filters.containsKey("orgName") && (filters.get("orgName") == null || filters.get("orgName").equals(""))) {
					filters.remove("orgName");
				}

				if (filters.containsKey("crewCategory") && (filters.get("crewCategory") == null || filters.get("crewCategory").equals(""))) {
					filters.remove("crewCategory");
				}

				Map<String, String> sortBy = new HashMap<String, String>();
				sortBy.put("crewName", "ASC_ORDER");

				FilterCriteria filterCriteria = new FilterCriteria();
				FilterDTO filter = new FilterDTO();
				for (Map.Entry<String, String> entry : filters.entrySet()) {
					filter = new FilterDTO();
					filter.setAttribbuteName(entry.getKey());
					filter.setOperator("IN");
					String value = entry.getValue();
					if (value != null && value.contains(ResourceURLs.PROMPT_DELIMITER)) {
						String split[] = value.split(ResourceURLs.PROMPT_DELIMITER);
						for (String val : split)
							filter.addValue(val);
					} else {
						filter.addValue(entry.getValue());
					}
					filterCriteria.addFilter(filter);
				}
				FilterDTO filter1 = new FilterDTO();
				filter1.setAttribbuteName("active");
				filter1.setOperator("IN");
				filter1.addValue(true);

				filterCriteria.addFilter(filter1);
				String queryParam = DocumentFactory.getQueryParamFromCriteria(filterCriteria, sortBy, config);
				if (queryParam != null && !queryParam.equals("")) {
					resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());
				JsonArray list = (JsonArray) output.get("list");
				if (list != null && list.size() > 0) {
					crews = (List<CrewDocument>) DocumentFactory.createListOfClassObjectFromJson(list, CrewDocument.class, "" + config.getTenantId());
				}

			}

		} catch (Exception e) {
			// e.printStackTrace();
		log.error(
					"Exception occurred while getting the getCrews : -" + config.getUserName() + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getCrews");
		}
		log.info( "<< getCrews");
		return crews;

	}

	private List<Response> parseForCrews(List<CrewDocument> crews, String config) {
		Response responseDTO = null;
		List<Response> responseDTOs = new ArrayList<Response>();
		if (crews != null && crews.size() > 0) {
			for (CrewDocument crew : crews) {
				responseDTO = new Response();

				responseDTO.setResponseData("_id", crew.getId());
				responseDTO.setResponseData("crewName", crew.crewName);
				responseDTO.setResponseData("orgId", crew.orgId != null ? crew.orgId : "");
				responseDTOs.add(responseDTO);

			}

		}
		return responseDTOs;
	}

	@SuppressWarnings("unchecked")
	@Override
	public IntegrationLayerResponse getCrewHeatBeat(Request request, Config config) throws ESCloudException {

		IntegrationLayerResponse response = new IntegrationLayerResponse();

		String crewHearBeat = ResourceURLs.getHeartBeat;
		String crewId = "";
		try {
			if (crewHearBeat != null) {
		log.info( ">> Params for getCrewHeartBeat : " + request.getParameters());
				Map<String, String> filters = new HashMap<String, String>();
				List<CrewHeartBeatDocument> crewHeartBeats = new ArrayList<CrewHeartBeatDocument>();

				// String crewId =
				// getResourceDetailsForESUsername(config).crewId;
				// filters = request.getParameters();

				if (request.getParameters() != null && request.getParameters().containsKey("crewName")) {

					String crewName = request.getParameters().get("crewName");
					String crewresource = ResourceURLs.crew;
					if (crewresource != null) {
		log.info( ">> Params for getcrewId : " + request.getParameters());
						Map<String, String> crewFilter = new HashMap<String, String>();

						crewFilter.put("crewName", crewName);

						/*
						 * Map<String, String> sortBy = new HashMap<String,
						 * String>(); sortBy.put("lastUpdateDate",
						 * "DESC_ORDER");
						 */
						String queryParam = DocumentFactory.getQueryParamFromMap(crewFilter, null, config);

						if (queryParam != null && !queryParam.equals("")) {
							crewresource = crewresource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
						}
						JsonObject crewOutput = APICalling.callGETAPI(config.getUrl() + crewresource, config.getTenantId() + "",
								config.getToken());
						if (crewOutput != null && crewOutput.containsKey("list")) {
							JsonArray list = (JsonArray) crewOutput.get("list");
							List<CrewDocument> crewDocs = (List<CrewDocument>) DocumentFactory.createListOfClassObjectFromJson(list,
									CrewDocument.class, config.getTenantId() + "");
							for (CrewDocument crewDetails : crewDocs) {
								if (crewDetails != null) {
									crewId = crewDetails.id;
								}
							}
						}
					}

				}
				filters.put("crewId", crewId);

				Map<String, String> sortBy = new HashMap<String, String>();
				sortBy.put("lastUpdateDate", "DESC_ORDER");

				String queryParam = DocumentFactory.getQueryParamFromMap(filters, sortBy, null, 800, config);

				if (queryParam != null && !queryParam.equals("")) {
					crewHearBeat = crewHearBeat + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject crewOutput = APICalling.callGETAPI(config.getUrl() + crewHearBeat, config.getTenantId() + "", config.getToken());

				if (crewOutput != null && crewOutput.containsKey("list")) {
					JsonArray list = (JsonArray) crewOutput.get("list");
					crewHeartBeats = (List<CrewHeartBeatDocument>) DocumentFactory.createListOfClassObjectFromJson(list, CrewHeartBeatDocument.class,
							config.getTenantId() + "");
		log.info( "Number of invoices retrieved is " + list.size());

				} else {
					CrewHeartBeatDocument heartBeat = (CrewHeartBeatDocument) DocumentFactory.createClassObjectFromJson(crewOutput,
							CrewHeartBeatDocument.class, config.getTenantId() + "");
					crewHeartBeats.add(heartBeat);
				}

				response.setResponseList(parseCrewHeartbeat(crewHeartBeats, config));

			}
		log.info( "<<getCrewHeartBeats");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public List<Response> parseCrewHeartbeat(List<CrewHeartBeatDocument> crewHeartBeats, Config config) {

		List<Response> responseDTOs = new ArrayList<Response>();
		Response responseDTO = new Response();
		// String crewId = getResourceDetailsForESUsername(config).crewId;
		String appendedString = null;
		// String newString =
		// "17.450627,78.381219:':17.446860,78.381219:':17.444240,78.384480:':17.441292,78.384823:':17.439327,78.386540:':17.437525,78.389115:':17.437689,78.393406:':17.436543,78.397011:':17.433922,78.399415:':17.431138,78.401990:':17.426880,78.406968:':17.424915,78.410229:':17.425570,78.418812:':17.423768,78.423962:':17.423604,78.429284:':17.425733,78.434949:':17.427863,78.443703:':17.426225,78.451428";
		if (crewHeartBeats != null) {
			for (CrewHeartBeatDocument crewHeartBeat : crewHeartBeats) {

				if (crewHeartBeat != null && crewHeartBeat.crewLocation != null && crewHeartBeat.crewLocation.latitude != null
						&& crewHeartBeat.crewLocation.longitude != null) {

					String lat = crewHeartBeat.crewLocation.latitude + "";
					String longitude = crewHeartBeat.crewLocation.longitude + "";
					String latAndLong = lat + "," + longitude;
					if (appendedString == null) {

						appendedString = latAndLong;
					} else {

						appendedString = appendedString + ":':" + latAndLong;
					}
				}
			}

			responseDTO.setResponseData("latAndLong", appendedString);
			responseDTO.setResponseData("Color", "#c7686c");
			responseDTO.setResponseData("Shape", "line");

			// responseDTO.setResponseData("crewId",crewId);
			responseDTOs.add(responseDTO);

		}

		return responseDTOs;
	}

	@SuppressWarnings("unchecked")
	@Override
	public IntegrationLayerResponse getCrewETA(Request request, Config config) throws ESCloudException {

		IntegrationLayerResponse response = new IntegrationLayerResponse();

		List<Response> responseList = new ArrayList<Response>();
		Response res = new Response();
		String source = "";
		String destination = "";
		String crewHearBeat = ResourceURLs.getHeartBeat;
		String crewId = "";
		try {
			if (crewHearBeat != null) {
		log.info( ">> Params for getCrewHeartBeat : " + request.getParameters());
				Map<String, String> filters = new HashMap<String, String>();

				// String crewId =
				// getResourceDetailsForESUsername(config).crewId;
				// filters = request.getParameters();
				// filters.put(crewId, crewId);
				if (request.getParameters() != null && request.getParameters().containsKey("crewName")) {

					String crewName = request.getParameters().get("crewName");
					String crewresource = ResourceURLs.crew;
					if (crewresource != null) {
		log.info( ">> Params for getcrewId : " + request.getParameters());
						Map<String, String> crewFilter = new HashMap<String, String>();

						crewFilter.put("crewName", crewName);

						/*
						 * Map<String, String> sortBy = new HashMap<String,
						 * String>(); sortBy.put("lastUpdateDate",
						 * "DESC_ORDER");
						 */
						String queryParam = DocumentFactory.getQueryParamFromMap(crewFilter, null, config);

						if (queryParam != null && !queryParam.equals("")) {
							crewresource = crewresource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
						}
						JsonObject crewOutput = APICalling.callGETAPI(config.getUrl() + crewresource, config.getTenantId() + "",
								config.getToken());
						if (crewOutput != null && crewOutput.containsKey("list")) {
							JsonArray list = (JsonArray) crewOutput.get("list");
							List<CrewDocument> crewDocs = (List<CrewDocument>) DocumentFactory.createListOfClassObjectFromJson(list,
									CrewDocument.class, config.getTenantId() + "");
							for (CrewDocument crewDetails : crewDocs) {
								if (crewDetails != null) {
									crewId = crewDetails.id;
								}
							}
						}
					}

				}
				filters.put("crewId", crewId);

				Map<String, String> sortBy = new HashMap<String, String>();
				sortBy.put("lastUpdateDate", "DESC_ORDER");

				String queryParam = DocumentFactory.getQueryParamFromMap(filters, sortBy, null, 100, config);

				if (queryParam != null && !queryParam.equals("")) {
					crewHearBeat = crewHearBeat + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject crewOutput = APICalling.callGETAPI(config.getUrl() + crewHearBeat, config.getTenantId() + "", config.getToken());

				if (crewOutput != null && crewOutput.containsKey("list")) {
					JsonArray list = (JsonArray) crewOutput.get("list");
					List<CrewHeartBeatDocument> crewHeartbeatDocs = (List<CrewHeartBeatDocument>) DocumentFactory.createListOfClassObjectFromJson(
							list, CrewHeartBeatDocument.class, config.getTenantId() + "");
		log.info( "Number of heartbeats retrieved is " + list.size());
					for (CrewHeartBeatDocument heartBeat : crewHeartbeatDocs) {
						if (heartBeat != null && heartBeat.crewLocation != null && heartBeat.crewLocation.latitude != null
								&& heartBeat.crewLocation.longitude != null) {
							String sourceLat = heartBeat.crewLocation.latitude + "";
							String sourceLong = heartBeat.crewLocation.longitude + "";
							source = sourceLat + "," + sourceLong;
		log.info( "source Lat long  is " + source);
							res.setResponseData("source", source);
						}
					}
				} else {
					CrewHeartBeatDocument heartBeat = (CrewHeartBeatDocument) DocumentFactory.createClassObjectFromJson(crewOutput,
							CrewHeartBeatDocument.class, config.getTenantId() + "");
					if (heartBeat != null && heartBeat.crewLocation != null && heartBeat.crewLocation.latitude != null
							&& heartBeat.crewLocation.longitude != null) {
						String sourceLat = heartBeat.crewLocation.latitude + "";
						String sourceLong = heartBeat.crewLocation.longitude + "";
						source = sourceLat + "," + sourceLong;
		log.info( "source Lat long  is " + source);
						res.setResponseData("source", source);
					}
				}

			}
		log.info( "<<getCrewHeartBeats");

			String tasksResource = null;
			Map<String, String> filters = request.getParameters();
			/*
			 * String crewId = ""; if(filters == null || filters.get("crewId")
			 * == null || "".equals(filters.get("crewId"))){ crewId =
			 * DataAccessFactory
			 * .instance().getCrewDAO().getResourceDetailsForESUsername
			 * (config).crewId; }else{ crewId = filters.remove("crewId"); }
			 */

			filters.put("workOrderStatus", "Enroute");
			// filters.put("parentWorkOrderId", null);
		log.info( "crew ID from crewDAO is : " + crewId);

			tasksResource = ResourceURLs.plan;
			tasksResource = tasksResource.replace("#crew#", crewId);

			String resource = config.getUrl() + tasksResource;
		log.info( "Tasks Resource is" + resource);

			Map<String, String> sortBy = new HashMap<String, String>();
			sortBy.put("lastUpdateDate", "DESC_ORDER");

			/* Form JSON input string from request parameters */
			// Adding the scheduled activity start date order by condition
			String json = DocumentFactory.getQueryParamFromMap(filters, sortBy, null, 1, config);

			if (json != null) {
				resource = resource + "?query=" + URLEncoder.encode(json, "utf-8");
			}

		log.info( "Resource Url : " + resource);

			/* Call KloudGin API with the constructed URL and the input JSON */

			JsonObject crewETAoutput = APICalling.callGETAPI(resource, "" + config.getTenantId(), config.getToken());

			if (crewETAoutput != null && crewETAoutput.containsKey("list")) {
				JsonArray list = (JsonArray) crewETAoutput.get("list");
		log.info( "Number of tasks retrieved is " + list.size());
				List<WorkOrderDocument> woDocs = (List<WorkOrderDocument>) DocumentFactory.createListOfClassObjectFromJson(list, WorkOrderDocument.class,
						config.getTenantId() + "");
				for (WorkOrderDocument wo : woDocs) {
					wo.crewId = crewId;
					String desLat = wo.customerLocation.latitude + "";
					String desLong = wo.customerLocation.longitude + "";
					destination = desLat + "," + desLong;
		log.info( "Destination Lat long  is " + destination);
					res.setResponseData("destination", destination);
				}

			} else {
				WorkOrderDocument wo = (WorkOrderDocument) DocumentFactory.createClassObjectFromJson(crewETAoutput, WorkOrderDocument.class, config.getTenantId() + "");
				wo.crewId = crewId;
				String desLat = wo.customerLocation.latitude + "";
				String desLong = wo.customerLocation.longitude + "";
				destination = desLat + "," + desLong;
		log.info( "Destination Lat long  is " + destination);
				res.setResponseData("destination", destination);
			}

//			String URL = "https://maps.google.com/maps?source=s_d&saddr=" + source + "&daddr=" + destination;
//			log.info(config.getTenantId() + "", "URL   is " + URL);
//			res.setResponseData("URL", URL);
			res.setResponseData("is_video", 'N' + "");

			responseList.add(res);

			response.setResponseList(responseList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	public IntegrationLayerResponse getAssignedCrews(Request request, Config config) throws ESCloudException {

		IntegrationLayerResponse response = new IntegrationLayerResponse();
		response.setResponseList(parseForAssignedCrews(getAssignedCrewDTO(request, config), "" + config.getTenantId()));
		return response;

	}

	@SuppressWarnings("unchecked")
	private List<CrewDocument> getAssignedCrewDTO(Request request, Config config) {
		List<CrewDocument> crews = new ArrayList<CrewDocument>();
		log.info( ">> getCrews");
		try {
			String resource = ResourceURLs.getCrewDetails;
			
			ResourcePersonDocument resourcePersonDocument = getResourceDetailsForESUsername(config);
			if (resource != null) {
				List<String> projection = new ArrayList<String>();
				projection.add("crewName");
				projection.add("crewId");
				projection.add("orgId");
				Map<String, String> sortBy = new HashMap<String, String>();
				sortBy.put("orgId", "ASC_ORDER");
				String queryParam = DocumentFactory.getQueryParamFromMap(request.getParameters(), null, config);
				if (queryParam != null && !queryParam.equals("")) {
					resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());
				if (output != null && output.containsKey("list")) {
					JsonArray list = (JsonArray) output.get("list");
					List<CrewDocument> crewDocs = (List<CrewDocument>) DocumentFactory.createListOfClassObjectFromJson(list, CrewDocument.class,
							config.getTenantId() + "");
					for (CrewDocument crew : crewDocs) {
						if (crew != null) {
							if (crew.supervisor == null || crew.supervisor.equals("")) {
								continue;
							}
							String crewId = "";
							if(resourcePersonDocument!=null) {
							if (resourcePersonDocument.crewId == null || resourcePersonDocument.id.equals(""))
								crewId = resourcePersonDocument.id;
							else
								crewId = resourcePersonDocument.crewId;
							}
							if (crew.supervisor != null && !crew.supervisor.equals("")) {
								if ((crew.supervisor).equals(crewId))// "4fdec947e06648b2a0c121efcd589a62"
								{
									crews.add(crew);
									break;
								}
							}
							String userName = config.getUserName();
							if ((crew.supervisor).equals(userName))// "ESPOSITO"
							{
								crews.add(crew);
							}
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		log.error(
					"Exception occurred while getting the getCrews : -" + config.getUserName() + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getCrews");
		}
		log.info( "<< getCrews");
		return crews;
	}

	private List<Response> parseForAssignedCrews(List<CrewDocument> crews, String config) {
		Response responseDTO = null;
		List<Response> responseDTOs = new ArrayList<Response>();
		if (crews != null && crews.size() > 0) {
			for (CrewDocument crew : crews) {
				responseDTO = new Response();

				responseDTO.setResponseData("crewId", crew.getId());
				responseDTO.setResponseData("crewName", crew.getCrewName());
				responseDTO.setResponseData("orgId", crew.getOrgId());
				responseDTOs.add(responseDTO);
			}

		}
		return responseDTOs;
	}

	public IntegrationLayerResponse getCrewTimeCards(Request request, Config config) throws ESCloudException {

		IntegrationLayerResponse response = new IntegrationLayerResponse();
		response.setResponseList(parseForCrewTimeCards(getCrewTimeCardsDTO(request, config), "" + config.getTenantId()));
		return response;

	}

	@SuppressWarnings("unchecked")
	public List<TimeCardDocument> getCrewTimeCardsDTO(Request request, Config config) {
		List<TimeCardDocument> timeCardDocuments = new ArrayList<TimeCardDocument>();
		log.info( ">> getCrewTimeCards");
		try {
			String resource = ResourceURLs.timeCard;
			if (resource != null) {
				Map<String, String> filters = new HashMap<String, String>();
				Map<String, String> inputparams = new HashMap<String, String>();
				List<CrewDocument> crewszz = null;
				ResourcePersonDocument resourcePersonDocument = getResourceDetailsForESUsername(config);
				String crewId = resourcePersonDocument.crewId;
				if (crewId == null || crewId.equals("")) {
					crewId = resourcePersonDocument.id;
					filters.put("supervisor", crewId);
					Request request2 = new Request();
					request2.setParameters(filters);
					crewszz = getAssignedCrewDTOs(request2, config);
				} else {
					filters.put("resourceId", crewId);
					Request request2 = new Request();
					request2.setParameters(filters);
					crewszz = getAssignedCrewDTO(request2, config);
				}

				Map<String, String> sortBy = new HashMap<String, String>();
				sortBy.put("lastUpdateDate", "DESC_ORDER");

				StringBuffer resourceNames = null;
				StringBuffer resourceIds = null;
				if (crewszz != null && crewszz.size() > 0) {
					for (CrewDocument crewdoc : crewszz) {
						if (crewdoc.supervisor != null) {
							if (resourceIds == null) {
								resourceIds = new StringBuffer();
								resourceIds.append(crewdoc.id);
							} else
								resourceIds.append(":`:" + crewdoc.id);
							if (resourceNames == null) {
								resourceNames = new StringBuffer();
								resourceNames.append(crewdoc.crewName);
							} else
								resourceNames.append(":`:" + crewdoc.crewName);
						}
					}
					if (resourceIds != null || resourceNames != null) {
						inputparams.put("resourceName", resourceNames.toString());
						inputparams.put("resourceId", resourceIds.toString());
						String queryParam = DocumentFactory.getQueryParamFromMap(inputparams, sortBy, null, config);
						if (queryParam != null && !queryParam.equals("")) {
							resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
						}
						JsonObject crewOutput = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "",
								config.getToken());
						if (crewOutput != null && crewOutput.containsKey("list")) {
							JsonArray list = (JsonArray) crewOutput.get("list");
							timeCardDocuments = (List<TimeCardDocument>) DocumentFactory.createListOfClassObjectFromJson(list,
									TimeCardDocument.class, config.getTenantId() + "");
							for (TimeCardDocument timeCardDocument : timeCardDocuments) {
								if (timeCardDocument.additionalTime == null)
									timeCardDocument.additionalTime = 0.0;
							}
						}
					}
					return timeCardDocuments;
				}

				String queryParam = DocumentFactory.getQueryParamFromMap(inputparams, sortBy, null, config);
				if (queryParam != null && !queryParam.equals("")) {
					resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject crewOuput = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());

				if (crewOuput != null && crewOuput.containsKey("list")) {
					JsonArray list = (JsonArray) crewOuput.get("list");
					timeCardDocuments = (List<TimeCardDocument>) DocumentFactory.createListOfClassObjectFromJson(list, TimeCardDocument.class,
							config.getTenantId() + "");
					for (TimeCardDocument timeCardDocument : timeCardDocuments) {
						if (timeCardDocument.additionalTime == null)
							timeCardDocument.additionalTime = 0.0;
					}
				}

			}
		} catch (Exception e) {
		log.error( "Exception occurred while getting the getCrewTimeCards : -" + config.getUserName() + " : "
					+ e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getCrewTimeCards");
		}
		log.info( "<< getCrewTimeCards");
		return timeCardDocuments;
	}

	private List<Response> parseForCrewTimeCards(List<TimeCardDocument> crews, String config) {
		Response responseDTO = null;
		List<Response> responseDTOs = new ArrayList<Response>();
		if (crews != null && crews.size() > 0) {
			for (TimeCardDocument crew : crews) {
				responseDTO = new Response();
				responseDTO.setResponseData("timecardDate", crew.timecardDate);
				responseDTO.setResponseData("resourceName", crew.resourceName);
				Map<String, Object> userDefined = crew.userDefined;
				if (userDefined != null) {
					if (userDefined.containsKey("workOrderNumber")) {
						responseDTO.setResponseData("workOrderNumber", (String) userDefined.get("workOrderNumber"));
					}
					if (userDefined.containsKey("opName")) {
						responseDTO.setResponseData("opName", (String) userDefined.get("opName"));
					}
				}
				responseDTO.setResponseData("id", crew.getId());
				responseDTO.setResponseData("systemTime", crew.systemTime);
				responseDTO.setResponseData("additionalTime", crew.additionalTime + "");
				responseDTO.setResponseData("resourceId", crew.resourceId);
				responseDTO.setResponseData("operationId", crew.opId);
				responseDTOs.add(responseDTO);
			}

		}
		return responseDTOs;
	}

	@SuppressWarnings("unchecked")
	public List<CrewDocument> getAssignedCrewDTOs(Request request, Config config) {
		List<CrewDocument> crews = new ArrayList<CrewDocument>();
		try {
			String resource = ResourceURLs.getCrews;
			if (resource != null) {
				List<String> projection = new ArrayList<String>();
				projection.add("crewName");
				projection.add("crewId");
				projection.add("orgId");
				Map<String, String> sortBy = new HashMap<String, String>();
				sortBy.put("orgId", "ASC_ORDER");
				String queryParam = DocumentFactory.getQueryParamFromMap(request.getParameters(), null, config);
				if (queryParam != null && !queryParam.equals("")) {
					resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());
				if (output != null && output.containsKey("list")) {
					JsonArray list = (JsonArray) output.get("list");
					crews = (List<CrewDocument>) DocumentFactory.createListOfClassObjectFromJson(list, CrewDocument.class, config.getTenantId() + "");

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		log.error(
					"Exception occurred while getting the getCrews : -" + config.getUserName() + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getCrews");
		}
		log.info( "<< getCrews");
		return crews;

	}

	public IntegrationLayerResponse getSupervisors(Request request, Config config) throws ESCloudException {

		IntegrationLayerResponse response = new IntegrationLayerResponse();
		response.setResponseList(parseForSupervisors(getSupervisorsDTOs(request, config), "" + config.getTenantId()));
		return response;

	}

	@SuppressWarnings("unchecked")
	public List<ResourcePersonDocument> getSupervisorsDTOs(Request request, Config config) {
		// List<ResourcePersonDocument> crews = new
		// ArrayList<ResourcePersonDocument>();
		List<ResourcePersonDocument> supervisors = new ArrayList<ResourcePersonDocument>();
		Map<String, ResourcePersonDocument> resourcePersonDocsMap = new HashMap<String, ResourcePersonDocument>();
		List<UserDocument> supervisor = new ArrayList<UserDocument>();
		log.info( ">> getSupervisorsDTOs params :" + request.getParameters());
		try {
			String resource = ResourceURLs.resource;
			if (resource != null) {
				List<String> projection = new ArrayList<String>();
				List<String> resourceIds = new ArrayList<String>();
				projection.add("crewName");
				projection.add("orgId");
				Map<String, String> sortBy = new HashMap<String, String>();
				sortBy.put("orgId", "ASC_ORDER");
				String queryParam = DocumentFactory.getQueryParamFromMap(request.getParameters(), null, config);
				if (queryParam != null && !queryParam.equals("")) {
					resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "",
						config.getToken());
				if (output != null && output.containsKey("list")) {
					JsonArray list = (JsonArray) output.get("list");
					List<ResourcePersonDocument> resourceDocs = (List<ResourcePersonDocument>) DocumentFactory
							.createListOfClassObjectFromJson(list, ResourcePersonDocument.class,
									config.getTenantId() + "");
					if (resourceDocs != null && resourceDocs.size() > 0) {
						resourceIds = resourceDocs.stream().filter(x -> x.id != null).map(ResourcePersonDocument::getId)
								.distinct().collect(Collectors.toList());
					}
					for (ResourcePersonDocument resDoc : resourceDocs) {
						resourcePersonDocsMap.put(resDoc.id, resDoc);
					}
					FilterCriteria filterCriteria = new FilterCriteria();
					List<UserDocument> supervisrs = new ArrayList<UserDocument>();
					List<String> projection1 = new ArrayList<String>();
					Map<String, String> sortby = new HashMap<String, String>();
					sortby.put("userName", "ASC_ORDER");
					projection1.add("crewName");
					projection1.add("orgId");
					List<String> roleIds = getRoleIdsForRoles((ArrayList<String>) roleList, config);
					if (roleIds == null || roleIds.size() == 0)
						roleIds = roleList;

					if (resourceIds != null && resourceIds.size() > 0) {
						FilterDTO filterDTO = new FilterDTO();
						filterDTO.setValues(new ArrayList<Object>(resourceIds));
						filterDTO.setAttribbuteName("_id");
						filterDTO.setOperator("IN");
						filterCriteria.addFilter(filterDTO);
						String resource1 = ResourceURLs.profile;
						String queryParams = DocumentFactory.getQueryParamFromCriteria(filterCriteria, null,
								projection1, config);
						if (queryParams != null && !queryParams.equals("")) {
							resource1 = resource1 + "?query=" + URLEncoder.encode(queryParams, "utf-8");
						}
						JsonObject output1 = APICalling.callGETAPI(config.getUrl() + resource1,
								config.getTenantId() + "", config.getToken());
						JsonArray list1 = (JsonArray) output1.get("list");
						JsonObject resourceJson1 = null;
						supervisor = (List<UserDocument>) DocumentFactory.createListOfClassObjectFromJson(list1,
								UserDocument.class, config.getTenantId() + "");
						for (UserDocument supervisorDoc : supervisor) {
							if (supervisorDoc.assignedRoleIds != null && roleIds != null && roleIds.size() > 0) {
								for (int k = 0; k < roleIds.size(); k++) {
									if (supervisorDoc.assignedRoleIds.contains(roleIds.get(k))) {
										supervisrs.add(supervisorDoc);
										if (supervisorDoc.resourceId != null
												&& resourcePersonDocsMap.containsKey(supervisorDoc.resourceId)) {
											supervisors.add(resourcePersonDocsMap.get(supervisorDoc.resourceId));
										}
									}
								}
							}
						}
						/*
						 * for (ResourcePersonDocument crew : resourceDocs) { String resource1 =
						 * ResourceURLs.profile;
						 * 
						 * List<UserDocument> supervisrs = new ArrayList<UserDocument>(); if (resource1
						 * != null) { List<String> projection1 = new ArrayList<String>();
						 * projection1.add("crewName"); projection1.add("orgId"); Map<String, String>
						 * filters = new HashMap<String, String>(); Map<String, String> sortby = new
						 * HashMap<String, String>(); sortby.put("userName", "ASC_ORDER");
						 * 
						 * filters.put("userName", crew.userName); filters.put("resourceId", crew.id);
						 * String queryParams = DocumentFactory.getQueryParamFromMap(filters, sortby,
						 * config); if (queryParams != null && !queryParams.equals("")) { resource1 =
						 * resource1 + "?query=" + URLEncoder.encode(queryParams, "utf-8"); } JsonObject
						 * output1 = APICalling.callGETAPI(config.getUrl() + resource1,
						 * config.getTenantId() + "", config.getToken()); JsonArray list1 =
						 * (JsonArray) output1.get("list"); JsonObject resourceJson1 = null; for (int j
						 * = 0; j < list1.size(); j++) { resourceJson1 = (JsonObject) list1.get(j);
						 * supervisor = (UserDocument)
						 * DocumentFactory.createClassObjectFromJson(resourceJson1, UserDocument.class,
						 * config.getTenantId() + ""); if (supervisor.assignedRoleIds != null && roleIds
						 * != null && roleIds.size() > 0) { for (int k = 0; k < roleIds.size(); k++) {
						 * if (supervisor.assignedRoleIds.contains(roleIds.get(k)))//
						 * if(supervisor.assignedRoleIds.get(0).equals("srdis001") // || //
						 * supervisor.assignedRoleIds.get(0).equals("sr001")) {
						 * supervisrs.add(supervisor); supervisors.add(crew); } } } } } }
						 */
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		log.error( "Exception occurred while getting the getCrews : -"
					+ config.getUserName() + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getCrews");
		}
		log.info( "<< getCrews");
		return supervisors;
	}

	@SuppressWarnings("unchecked")
	private List<String> getRoleIdsForRoles(ArrayList<String> roleNames, Config config) {

		List<String> roleIds = new ArrayList<String>();
		log.info( ">> getRoleIdsForRoles");
		try {
			String resource = ResourceURLs.authrole;

			FilterCriteria filterCriteria = new FilterCriteria();

			FilterDTO filter = new FilterDTO();

			filterCriteria.addFilter(filter);
			filter.setAttribbuteName("roleCode");
			filter.setOperator("IN");
			for (String roleName : roleNames)
				filter.addValue(roleName);

			List<String> projection = new ArrayList<String>();
			projection.add("roleName");
			projection.add("roleCode");
			projection.add("_id");

			Map<String, String> sortBy = new HashMap<String, String>();
			sortBy.put("orgId", "ASC_ORDER");

			String queryParam = DocumentFactory.getQueryParamFromCriteria(filterCriteria, sortBy, projection, config);

			if (queryParam != null && !queryParam.equals("")) {
				resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
			}
			JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());
			if (output != null && output.containsKey("list")) {
				JsonArray list = (JsonArray) output.get("list");
				List<AuthRoleDocument> authRoleDocs = (List<AuthRoleDocument>) DocumentFactory.createListOfClassObjectFromJson(list,
						AuthRoleDocument.class, config.getTenantId() + "");
				for (AuthRoleDocument authRole : authRoleDocs) {
					roleIds.add(authRole.id);
				}
			}
		} catch (Exception e) {
		log.info( "Exception in getRoleIdsForRoles" + e.getMessage());
			e.printStackTrace();
		}
		log.info( ">> getRoleIdsForRoles");
		return roleIds;

	}

	private List<Response> parseForSupervisors(List<ResourcePersonDocument> crews, String config) {
		Response responseDTO = null;
		List<Response> responseDTOs = new ArrayList<Response>();
		if (crews != null && crews.size() > 0) {
			for (ResourcePersonDocument crew : crews) {
				responseDTO = new Response();

				responseDTO.setResponseData("name", crew.userName);
				responseDTO.setResponseData("id", crew.getId());
				responseDTOs.add(responseDTO);
			}
		}
		return responseDTOs;
	}
/*
	@SuppressWarnings("unchecked")
	@Override
	public IntegrationLayerResponse getCrewComposition(Request request, Config config) {
		
		 * 1.Get the Crew Id for the logged in User 2. Get the Crew Details 3.
		 * For that Crew Get all the resources from CrewAssignments 4. Get all
		 * the resource names
		 
		IntegrationLayerResponse response = new IntegrationLayerResponse();

		try {
			JsonArray list = null;
			ResourcePersonDocument supervisor = getResourceDetailsForESUsername(config);
			if (supervisor.crewId != null) {
				CrewDocument crew = getCrewDetails(supervisor.crewId, config);
				// Get Crew - Resource Assignments
				Map<String, String> filters = new HashMap<String, String>();
				filters.put("crewId", supervisor.crewId);
				filters.put("assignmentType", "RESOURCE");
				String crewResource = ResourceURLs.crewAssignmentBulk;
				if (crewResource != null) {
					String queryParams = DocumentFactory.getQueryParamFromMap(filters, null, config);
					if (queryParams != null && !queryParams.equals("")) {
						crewResource = crewResource + "?query=" + URLEncoder.encode(queryParams, "utf-8");
					}
					JsonObject crewOutput = APICalling.callGETAPI(config.getUrl() + crewResource, config.getTenantId() + "",
							config.getToken());
					List<CrewAssignmentDocument> crewAssignments = new ArrayList<CrewAssignmentDocument>();
					String resourceIds = null;
					if (crewOutput != null && crewOutput.containsKey("list")) {
						list = (JsonArray) crewOutput.get("list");
						crewAssignments = (List<CrewAssignmentDocument>) DocumentFactory.createListOfClassObjectFromJson(list, CrewAssignmentDocument.class,
								config.getTenantId() + "");

						for (CrewAssignmentDocument crewAssignment : crewAssignments) {
							crewAssignment.crewName = crew.crewName;
							if (resourceIds == null)
								resourceIds = crewAssignment.assignmentId;
							else
								resourceIds += ":`:" + crewAssignment.assignmentId;
						}
					}

					// Get the Resource Documents for
					crewResource = ResourceURLs.resource;
					Map<String, String> resourceNameMap = new HashMap<String, String>();
					if (crewResource != null) {
						filters = new HashMap<String, String>();
						filters.put("id", resourceIds);
						List<String> projection = new ArrayList<String>();
						projection.add("userName");
						queryParams = DocumentFactory.getQueryParamFromMap(filters, null, projection, config);
						if (queryParams != null && !queryParams.equals("")) {
							crewResource = crewResource + "?query=" + URLEncoder.encode(queryParams, "utf-8");
						}
						crewOutput = APICalling.callGETAPI(config.getUrl() + crewResource, config.getTenantId() + "", config.getToken());

						if (crewOutput != null && crewOutput.size() > 0 && crewOutput.containsKey("list")) {
							list = (JsonArray) crewOutput.get("list");
							List<ResourcePersonDocument> tempResourceList = (List<ResourcePersonDocument>) DocumentFactory
									.createListOfClassObjectFromJson(list, ResourcePersonDocument.class, config.getTenantId() + "");
							for (ResourcePersonDocument person : tempResourceList) {
								resourceNameMap.put(person.id, person.userName);
							}
						}
					}
					List<Response> responseDTOs = new ArrayList<Response>();
					response.setResponseList(responseDTOs);
					Response responseDTO = null;
					// Parse the Resources list
					responseDTO = new Response();
					responseDTOs.add(responseDTO);

					responseDTO.setResponseData("crewId", crew.id);
					responseDTO.setResponseData("crewName", crew.crewName);
					resourceIds = null;
					String resourceNames = null;
					for (CrewAssignmentDocument crewAssignment2 : crewAssignments) {
						if (resourceNames == null) {
							resourceIds = crewAssignment2.assignmentId;
							resourceNames = resourceNameMap.get(crewAssignment2.assignmentId);
						} else {
							resourceIds += ":`:" + crewAssignment2.assignmentId;
							resourceNames += ":`:" + resourceNameMap.get(crewAssignment2.assignmentId);
						}

					}
					responseDTO.setResponseData("resourceId", resourceIds);
					responseDTO.setResponseData("resourceName", resourceNames);

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		log.error( "Exception occurred while getting the crew composition: -" + config.getUserName() + " : "
					+ e.getMessage());
			throw new ESCloudException("Exception occurred while getting the crew composition");
		}

		return response;
	}
*/
	//@Override
	/*public IntegrationLayerResponse modifyCrewComposition(Request request, Config config) {
		IntegrationLayerResponse response = null;
		try {
		log.info( ">> modifyCrewComposition - params : " + request.getParameters());
			String crewAssignmentResource = ResourceURLs.crewAssignment;
			if (crewAssignmentResource != null) {
				Map<String, String> params = request.getParameters();
				// standardOperation =
				// standardOperation.replace("#activitytype#", activityId);
				Map<String, Object> inputParams = new HashMap<String, Object>();
				// inputParams.putAll(request.getParameters());
				String text = params.remove("resourceIds");
				ArrayList<Map<String, Object>> resources = StandardOperationDAOImpl.constructArrayListFromString(text, "assignmentId");
				if (resources != null && resources.size() > 0) {
					inputParams.put("resources", resources);
				}

				inputParams.putAll(params);

				if (params.containsKey("crewId")) {
					crewAssignmentResource = crewAssignmentResource.replace("#crew#", params.get("crewId"));
					String paramsPayload = DocumentFactory.getInputPayloadFromMap(inputParams, config, "PUT");
		log.info( "input payload for modifyCrewComposition" + paramsPayload);
					JsonObject jsonResponse = null;
					jsonResponse = APICalling.callPOSTOrPUTAPI(config.getUrl() + crewAssignmentResource, paramsPayload, "" + config.getTenantId(),
							"PUT", config.getToken());

					response = DocumentFactory.parseResponseForPostRequests(jsonResponse, "" + config.getTenantId());
					if (response != null && response.getResponseList() != null) {
						Response responseDTO = response.getResponseList().get(0);
		log.info(
								"Status Code : " + responseDTO.getStatusCode() + " Message : " + responseDTO.getStatusMsg());
						if (responseDTO.getStatusCode() == 0) {
							responseDTO.setStatusMsg(Messages.getProperty("KG001", "Crew","",""));
						} else if (responseDTO.getStatusMsg()!=null && ResourceURLs.INTERNAL_SERVER_ERROR.equalsIgnoreCase(responseDTO.getStatusMsg())) {
							responseDTO.setStatusMsg(Messages.getProperty("KG002", "Crew","",""));
						}
					}
				}
			}
		} catch (Exception e) {
		log.error( "Exception occurred in modifyCrewComposition" + e.getMessage());
			e.printStackTrace();//KG002
			return DocumentFactory.setErrorReponseForPostRequests(new ESCloudException("KG002", "Crew", "", ""), "" + config.getTenantId());
		}
		log.info( "<< modifyCrewComposition");
		return response;
	}*/

	@Override
	public IntegrationLayerResponse getCrewResourceDetails(Request request, Config config) throws ESCloudException {
		Map<String, String> filters = request.getParameters();
		log.info( "input payload for add getCrewResourceDetails" + filters);
		String id = "";
		Map<String, JSONObject> crewDetails = new HashMap<String, JSONObject>();
		String crewFilter = "";
		List<CrewDocument> crewDocList = null;
		List<String> orgIds = new ArrayList<>();
		Map<String,OrganizationDocument> orgIdDocMap = new HashMap<>();
		StringBuilder crewNameList = new StringBuilder();
		if (request.getParameters().containsKey("_id")) {
			filters = new HashMap<String, String>();
			filters.put("id", request.getParameters().get("_id"));
			id = request.getParameters().get("_id");
		} else {
			filters = request.getParameters();
			if (filters.containsKey("Date") && !StringUtils.isEmpty(filters.get("Date"))) {
				String inputDate = filters.remove("Date");
				filters.put("date", ISODate.convertBetweenFormats(inputDate, ISODate.MONTH_DAY_FORMAT, ISODate.DEFAULT_DATE_FORMAT));

			} else {
				Date date = ISODate.parse(ISODate.nowAsString(), ISODate.ISO_DATE_ONLY_FORMAT, ISODate.defaultTimeZone);
				filters.put("date", ISODate.toString(date, ISODate.DEFAULT_DATE_FORMAT));
			}
			if (filters.containsKey("crewName") && !StringUtils.isEmpty(filters.get("crewName"))) {
				Map<String, String> crewfilters = new HashMap<String, String>();
				crewfilters.put("_id", filters.get("crewId"));
				crewDocList = fetchCrewDetails(crewfilters, config);
			} else if (filters.containsKey("crewCategory") && !StringUtils.isEmpty(filters.get("crewCategory"))) {
				Map<String, String> crewfilters = new HashMap<String, String>();
				crewfilters.put("crewCategory", filters.remove("crewCategory"));
				crewDocList = fetchCrewDetails(crewfilters, config);

			} else if (filters.containsKey("orgId") && !StringUtils.isEmpty(filters.get("orgId"))) {
				Map<String, String> crewfilters = new HashMap<String, String>();
				crewfilters.put("orgId", filters.remove("orgId"));
				crewDocList = fetchCrewDetails(crewfilters, config);

			} else {
				crewDocList = fetchCrewDetails(null, config);
			}
			
			if (crewDocList != null && crewDocList.size() > 0) {
				crewDetails = new HashMap<String, JSONObject>();
				crewNameList = new StringBuilder();
				

				for (CrewDocument crewDoc : crewDocList) {
					JSONObject jObj = new JSONObject();
					jObj.put("id", crewDoc.id);
					jObj.put("crewName", crewDoc.crewName);
					jObj.put("crewLeadId", (!StringUtils.isEmpty(crewDoc.crewLeadId)) ? crewDoc.crewLeadId : "");
					jObj.put("crewCategory", crewDoc.crewCategory);
					jObj.put("orgId", crewDoc.orgId);
					orgIds.add(crewDoc.orgId);
					/*
					 * Map<String, String> crewfilters=new
					 * HashMap<String,String>(); crewfilters.put("_id",
					 * crewDoc.crewLeadId); List <CrewDocument> crew
					 * =fetchCrewDetails(crewfilters,config);
					 * jObj.put("crewLeadName",
					 * (crew.size()>0)?crew.get(0).crewName:crewDoc.crewName);
					 */
					crewDetails.put(crewDoc.id, jObj);
					crewNameList.append(crewDoc.id);
					crewNameList.append(ResourceURLs.PROMPT_DELIMITER);
				}
				if (orgIds != null && orgIds.size() >0) {
					orgIdDocMap = new OrganizationsImpl().getOrgs(orgIds, config);
				}

				if (crewNameList.toString().endsWith(ResourceURLs.PROMPT_DELIMITER)) {
					crewFilter = crewNameList.toString().substring(0, crewNameList.toString().length() - ResourceURLs.PROMPT_DELIMITER.length());
				} else {
					crewFilter = crewNameList.toString();
				}
				filters.put("crewId", crewFilter);
			}

		}
		filters.remove("orgId");
		filters.remove("crewCategory");
		List<CrewResourceDTO> crewResources = getCrewResource(filters, config);
		IntegrationLayerResponse response = parseForCrewResource(crewResources, config, id);
		return getCrewDefaultResource(filters, config, crewDetails,orgIdDocMap, response);

	}

	private IntegrationLayerResponse parseForCrewResource(List<CrewResourceDTO> crewResources, Config config, String id) {
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		List<Response> responseDTOs = new ArrayList<Response>();
		response.setResponseList(responseDTOs);
		Response responseDTO = null;
		Set<String> crewIds = new HashSet<String>();
		for(CrewResourceDTO crewRes:crewResources) {
			crewIds.add(crewRes.crewId);
		}
		FilterCriteria filterCriteria = new FilterCriteria();
		Map<String,CrewDocument> crewDocsMap = new HashMap<String, CrewDocument>();
		Map<String,List<ResourcePersonDocument>> resourcePersonMap = new HashMap<String, List<ResourcePersonDocument>>();
		if(crewIds!=null && crewIds.size()>0) {
			FilterDTO filterDTO = new FilterDTO();
			filterDTO.setValues(new ArrayList<Object>(crewIds));
			filterDTO.setAttribbuteName("_id");
			filterDTO.setOperator("IN");
			filterCriteria.addFilter(filterDTO);
			
            String query = DocumentFactory.getQueryParamFromCriteriaGetList(filterCriteria, null, null, null, config);
            JsonObject output = APICalling.callPOSTOrPUTAPI(config.getUrl() + ResourceURLs.crew+"/getList", query,
                    config.getTenantId() + "", "POST", config.getToken());
            JsonArray list = null;
            if (output != null) {
                JsonObject ouput = output.getJsonObject("output");
                list = ouput.getJsonArray("list");
                if (list != null && list.size() > 0) {
                	List<CrewDocument> crewDocs = (List<CrewDocument>) DocumentFactory.createListOfClassObjectFromJson(list, CrewDocument.class,
                            config.getTenantId() + "");
                	if(crewDocs!=null && crewDocs.size()>0) {
                		for(CrewDocument crewDoc:crewDocs) {
                			crewDocsMap.put(crewDoc.id, crewDoc);
                		}
                	}
                	}
            }
            String sourceSystem = ResourceURLs.crewResource;
			filterCriteria = new FilterCriteria();
			filterDTO.setAttribbuteName("assignedCrewIds");
			filterDTO.setValues(new ArrayList<Object>(crewIds));
			filterDTO.setOperator("IN");
			filterCriteria.addFilter(filterDTO);
			String queryParam = DocumentFactory.getQueryParamFromCriteria(filterCriteria,null,config);
			if (queryParam != null && !queryParam.equals("")) {
				try {
					sourceSystem = sourceSystem + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				} catch (UnsupportedEncodingException e) {
					e.printStackTrace();
				}
			}
			JsonObject sourceOutput = APICalling.callGETAPI(config.getUrl() + sourceSystem, config.getTenantId() + "",config.getToken());
			List<ResourcePersonDocument> resourcePersonDocs = new ArrayList<ResourcePersonDocument>();
			if (sourceOutput != null && sourceOutput.containsKey("list")) {
				JsonArray crewResourceList = (JsonArray) sourceOutput.get("list");
				if(crewResourceList != null && crewResourceList.size()>0){
					resourcePersonDocs = (List<ResourcePersonDocument>) DocumentFactory.createListOfClassObjectFromJson(crewResourceList, ResourcePersonDocument.class,config.getTenantId() + "");
					if(resourcePersonDocs != null && resourcePersonDocs.size()>0) {
						resourcePersonMap = resourcePersonDocs.stream().filter(x->StringUtils.isNotBlank(x.crewId)).collect(Collectors.groupingBy(ResourcePersonDocument::getCrewId));
				}
				}
			}
		}
		if (crewResources != null && crewResources.size() > 0) {
			for (CrewResourceDTO crewResource : crewResources) {
				responseDTO = new Response();
				responseDTOs.add(responseDTO);

				responseDTO.setResponseData("_id", crewResource.getId());
				responseDTO.setResponseData("crewId", crewResource.getCrewId());
				responseDTO.setResponseData("crewName", crewResource.getCrewName());
				// Date date = ISODate.parse(crewResource.getDate(),
				// ISODate.DEFAULT_DATE_FORMAT, ISODate.defaultTimeZone);
				responseDTO.setResponseData("date",
						ISODate.convertBetweenFormats(crewResource.getDate(), ISODate.DEFAULT_DATE_FORMAT, ISODate.MONTH_DAY_FORMAT));
				/**
				 * StringBuilder date = new StringBuilder(); StringBuilder
				 * Date=new StringBuilder(); if(crewResource.date != null &&
				 * crewResource.date.size() > 0) { for(int
				 * i=0;i<crewResource.date.size();i++){
				 * date.append(crewResource.date.get(i)); date.append(":`:");
				 * Date.append(crewResource.date.get(i)); Date.append(",");}
				 * if(date.toString().endsWith(":`:")) {
				 * responseDTO.setResponseData("date",
				 * date.toString().substring(0, date.toString().length() - 3));
				 * } if(Date.toString().endsWith(",")) {
				 * responseDTO.setResponseData("Date",
				 * Date.toString().substring(0, Date.toString().length() - 3));
				 * } }
				 **/
				responseDTO.setResponseData("status", crewResource.active == true ? "Active" : "Inactive");

				// if(crewResource.resourceMap != null &&
				// crewResource.resourceMap.size() > 0 &&
				// crewResource.resourceMap.contains(crewResource.crewLeadId)){

				responseDTO.setResponseData("crewLeadName", crewResource.crewLeadName);
				responseDTO.setResponseData("crewLeadId", crewResource.crewLeadId);
				responseDTO.setResponseData("createdBy", crewResource.createdBy);
				responseDTO.setResponseData("lastUpdatedBy", crewResource.lastUpdatedBy);
				if (crewResource.createDate != null && crewResource.createDate.length() > 0) {
					String createDate = ISODate.convertBetweenFormats(crewResource.createDate, ISODate.ISO_FORMAT,
							ISODate.MONTH_DAY_FORMAT);
					responseDTO.setResponseData("createDate", createDate);
				}
				if (crewResource.lastUpdateDate != null && crewResource.lastUpdateDate.length() > 0) {
					String lastUpdateDate = ISODate.convertBetweenFormats(crewResource.lastUpdateDate,
							ISODate.ISO_FORMAT, ISODate.MONTH_DAY_FORMAT);
					responseDTO.setResponseData("lastUpdateDate", lastUpdateDate);
				}

				// }

				StringBuilder listCrewResource = new StringBuilder();
				StringBuilder listCrewResourceIds = new StringBuilder();
				if (id == null || id.length() == 0) {
					if (crewResource.resourceMap != null && crewResource.resourceMap.size() > 0) {
						for (Map<String, String> res : crewResource.resourceMap) {
							listCrewResource.append(res.get("resName"));
							listCrewResource.append(":`:");
							listCrewResourceIds.append(res.get("resId"));
							listCrewResourceIds.append(":`:");
						}
					}
					if (listCrewResource.toString().endsWith(":`:")) {
						responseDTO.setResponseData("currentResource",
								listCrewResource.toString().substring(0, listCrewResource.toString().length() - 3));
					}
					if (listCrewResourceIds.toString().endsWith(":`:")) {
						responseDTO.setResponseData("currentResourceId",
								listCrewResourceIds.toString().substring(0, listCrewResourceIds.toString().length() - 3));
					}
				} else {
					String crewId = crewResource.crewId;

					String assignedResources = "";
					String leadResourceName = "";
					String crewLeadId = "";
					CrewDocument crewDocument = null;
					//CrewDocument crewDocument = getCrewDetails(crewId, config);
					if(crewDocsMap!=null && crewDocsMap.containsKey(crewId)) {
						crewDocument = crewDocsMap.get(crewId);
					}

					/*
					 * Request defCrewRequest = new Request(); HashMap<String, String>
					 * defCrewRequestfilter = new HashMap<String, String>();
					 * defCrewRequestfilter.put("crewId", crewId);
					 * defCrewRequest.setParameters(defCrewRequestfilter);
					 * 
					 * List<ResourcePersonDocument> defResources = getCrewName(defCrewRequest,
					 * config);
					 */
					List<ResourcePersonDocument> defResources = new ArrayList<ResourcePersonDocument>();
					
					if(resourcePersonMap!=null && resourcePersonMap.size()>0 )
					defResources  = resourcePersonMap.get(crewId);
					
					if (defResources != null && defResources.size() > 0) {
						for (ResourcePersonDocument resourceDoc : defResources) {

							assignedResources = assignedResources + resourceDoc.getUserName() + ",";
							if (crewDocument != null && crewDocument.crewLeadId != null && (crewDocument.crewLeadId).equalsIgnoreCase(resourceDoc.id)) {
								crewLeadId = resourceDoc.id;
								leadResourceName = resourceDoc.getUserName();
							}
						}
						if (assignedResources.endsWith(",")) {
							assignedResources = assignedResources.substring(0, assignedResources.length() - 1);
						}
						responseDTO.setResponseData("assignedResources", assignedResources);
						responseDTO.setResponseData("leadResourceName", leadResourceName);
						responseDTO.setResponseData("leadResourceId", crewLeadId);
					}

					if (crewResource.resourceMap != null && crewResource.resourceMap.size() > 0) {
						for (Map<String, String> res : crewResource.resourceMap) {
							listCrewResource.append(res.get("resName"));
							listCrewResource.append(":`:");
							listCrewResourceIds.append(res.get("resId"));
							listCrewResourceIds.append(":`:");
						}
						if (listCrewResource.toString().endsWith(":`:")) {
							responseDTO.setResponseData("resourceName",
									listCrewResource.toString().substring(0, listCrewResource.toString().length() - 3));
						}
						if (listCrewResourceIds.toString().endsWith(":`:")) {
							responseDTO.setResponseData("resourceId",
									listCrewResourceIds.toString().substring(0, listCrewResourceIds.toString().length() - 3));
						}
					}
				}
				// listCrewResource.setLength(Math.max(listCrewResource.length()
				// - 1, 0));
				// responseDTO.setResponseData("resourceName",
				// listCrewResource.toString());
				// listCrewResourceIds.setLength(Math.max(listCrewResourceIds.length()
				// - 1, 0));
				// responseDTO.setResponseData("resourceId",
				// listCrewResourceIds.toString());
				DocumentFactory.addUserDefined(crewResource, responseDTO);
			}

		}
		return response;
	}

	@SuppressWarnings("unchecked")
	private List<CrewResourceDTO> getCrewResource(Map<String, String> filters, Config config) {
		List<CrewResourceDTO> crewResources = new ArrayList<CrewResourceDTO>();
		// CrewResourceDTO crewResource = null;
		log.info( ">> getCrewResource:::::::::::" + filters);
		try {
			String crewResourceAssociation = ResourceURLs.crewResAssoc;
			if (crewResourceAssociation != null) {
				Map<String, String> sortBy = new HashMap<String, String>();
				sortBy.put("lastUpdateDate", "DESC_ORDER");
				// sortBy.put("crewName", "ASC_ORDER");
				String queryParam = DocumentFactory.getQueryParamFromMap(filters, sortBy, null, config);
				if (queryParam != null && !queryParam.equals("")) {
					crewResourceAssociation = crewResourceAssociation + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject crewOuput = APICalling.callGETAPI(config.getUrl() + crewResourceAssociation, config.getTenantId() + "",
						config.getToken());

				JsonArray list = (JsonArray) crewOuput.get("list");
				crewResources = (List<CrewResourceDTO>) DocumentFactory.createListOfClassObjectFromJson(list, CrewResourceDTO.class,
						config.getTenantId() + "");
				/*
				 * JsonObject resourceJson = null; for (int i = 0; i <
				 * list.size(); i++) { resourceJson = (JsonObject)list.get(i);
				 * crewResource = (CrewResourceDTO)
				 * DocumentFactory.createClassObjectFromJson(resourceJson,
				 * CrewResourceDTO.class, config.getTenantId()+"");
				 * crewResources.add(crewResource); }
				 */
			}
		} catch (Exception e) {
			e.printStackTrace();
		log.error( "Exception occurred while getting the getCrewResource : -" + config.getUserName() + " : "
					+ e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getCrewResource");
		}
		log.info( "<< getCrewResource");
		return crewResources;
	}

	private IntegrationLayerResponse getCrewDefaultResource(Map<String, String> filters, Config config, Map<String, JSONObject> crewDetails,Map<String,OrganizationDocument> orgIdDocMap,
			IntegrationLayerResponse res) {
		IntegrationLayerResponse response = new IntegrationLayerResponse();

		List<CrewAssignmentDocument> crewAssignments = new ArrayList<CrewAssignmentDocument>();
		log.info( ">> params for getCrewDefaultResource:::" + filters);
		try {
			Map<String, String> assignmentfilters = new HashMap<String, String>();
			if (filters.containsKey("crewId") && !StringUtils.isEmpty(filters.get("crewId"))) {
				assignmentfilters.put("crewId", filters.get("crewId"));
			}
			crewAssignments = fetchCrewResourceAssignments(assignmentfilters, config);
			Map<String, String> assignmentPerCrew = new HashMap<String, String>();
			if (crewAssignments != null && crewAssignments.size() > 0) {
				for (CrewAssignmentDocument crewAssignment : crewAssignments) {
					if (assignmentPerCrew.containsKey(crewAssignment.crewId)) {
						assignmentPerCrew
								.put(crewAssignment.crewId, assignmentPerCrew.get(crewAssignment.crewId) + ResourceURLs.PROMPT_DELIMITER + crewAssignment.assignmentId);
					} else {
						assignmentPerCrew.put(crewAssignment.crewId, crewAssignment.assignmentId);
					}
				}

				Map<String, String> resourceNames = fetchCrewsAssignResourcesName(crewAssignments, config, crewDetails);
				List<Response> responseDTOs = new ArrayList<Response>();
				response.setResponseList(responseDTOs);
				for (int i = 0; i < res.getResponseList().size(); i++) {
					String crewId = res.getResponseList().get(i).getResponseData().get("crewId");
					if (assignmentPerCrew.containsKey(crewId)) {
						Response responseDTO = null;
						responseDTO = new Response();
						String assignments = assignmentPerCrew.remove(res.getResponseList().get(i).getResponseData().get("crewId"));
						StringBuilder listCrewResource = new StringBuilder();
						StringBuilder listCrewResourceIds = new StringBuilder();
						String listOfResourceNames = "";
						String listOfResourceIds = "";
						for (String resourceId : assignments.split(ResourceURLs.PROMPT_DELIMITER)) {
							if (!StringUtils.isEmpty(resourceId) && !StringUtils.isEmpty(resourceNames.get(resourceId))) {
								listCrewResource.append(resourceNames.get(resourceId));
								listCrewResource.append(":`:");
								listCrewResourceIds.append(resourceId);
								listCrewResourceIds.append(":`:");
							}
						}
						if (listCrewResourceIds.toString().endsWith(":`:")) {
							listOfResourceIds = listCrewResourceIds.toString().substring(0, listCrewResourceIds.toString().length() - 3);
						} else {
							listOfResourceIds = listCrewResourceIds.toString().substring(0, listCrewResourceIds.toString().length() - 3);
						}
						if (listCrewResource.toString().endsWith(":`:")) {
							listOfResourceNames = listCrewResource.toString().substring(0, listCrewResource.toString().length() - 3);
						} else {
							listOfResourceNames = listCrewResource.toString().substring(0, listCrewResource.toString().length() - 3);
						}
						JSONObject crewInfo = crewDetails.get(crewId);

						if (crewInfo != null) {
							responseDTO = res.getResponseList().get(i);
							responseDTO.setResponseData("defaultResourceId", listOfResourceIds.replaceAll(":`:", ","));
							responseDTO.setResponseData("defaultResource", listOfResourceNames.replaceAll(":`:", ","));
							responseDTO.setResponseData("defaultCrewLeadId", (crewInfo.containsKey("crewLeadId")) ? crewInfo.getString("crewLeadId") : "");
							responseDTO.setResponseData("defaultCrewLeadName", (crewInfo.containsKey("crewLeadName")) ? crewInfo.getString("crewLeadName")
										: resourceNames.get(crewInfo.getString("crewLeadId")));
							responseDTO.setResponseData("orgName", (orgIdDocMap.containsKey(crewInfo.getString("orgId"))) 
									? orgIdDocMap.get(crewInfo.getString("orgId")).orgName  : "");
							responseDTO.setResponseData("crewCategory", (crewInfo.containsKey("crewCategory") && !StringUtils.isEmpty(crewInfo.getString("crewCategory"))) 
									?crewInfo.getString("crewCategory") : "");
							responseDTO.setResponseData("crewName", crewInfo.getString("crewName"));
							responseDTO.setResponseData("overriden", "Y");
							responseDTOs.add(responseDTO);
						}
					}
				}

				// Parsing start

				for (Map.Entry<String, String> crewAssignment : assignmentPerCrew.entrySet()) {
					Response responseDTO = null;
					responseDTO = new Response();

					StringBuilder listCrewResource = new StringBuilder();
					StringBuilder listCrewResourceIds = new StringBuilder();
					String listOfResourceNames = "";
					String listOfResourceIds = "";
					for (String resourceId : crewAssignment.getValue().split(ResourceURLs.PROMPT_DELIMITER)) {
						if (!StringUtils.isEmpty(resourceId) && !StringUtils.isEmpty(resourceNames.get(resourceId))) {
							listCrewResource.append(resourceNames.get(resourceId));
							listCrewResource.append(":`:");
							listCrewResourceIds.append(resourceId);
							listCrewResourceIds.append(":`:");
						}
					}

					if (listCrewResourceIds.length() > 0 && listCrewResourceIds.toString().endsWith(":`:")) {
						listOfResourceIds = listCrewResourceIds.toString().substring(0, listCrewResourceIds.toString().length() - 3);
					}

					if (listCrewResource.length() > 0 && listCrewResource.toString().endsWith(":`:")) {
						listOfResourceNames = listCrewResource.toString().substring(0, listCrewResource.toString().length() - 3);
					}

					JSONObject crewInfo = crewDetails.get(crewAssignment.getKey());

					if (crewInfo != null) {
						responseDTOs.add(responseDTO);
						if (crewInfo.containsKey("orgId") && !StringUtils.isEmpty(crewInfo.getString("orgId"))) {
							responseDTO.setResponseData("orgName", (orgIdDocMap.containsKey(crewInfo.getString("orgId"))) 
									? orgIdDocMap.get(crewInfo.getString("orgId")).orgName  : "");		
						}						
						responseDTO.setResponseData("crewCategory", (crewInfo.containsKey("crewCategory") && !StringUtils.isEmpty(crewInfo.getString("crewCategory"))) 
								?crewInfo.getString("crewCategory") : "");
						responseDTO.setResponseData("currentResourceId", listOfResourceIds);
						responseDTO.setResponseData("currentResource", listOfResourceNames);
						responseDTO.setResponseData("defaultResourceId", listOfResourceIds.replaceAll(":`:", ","));
						responseDTO.setResponseData("defaultResource", listOfResourceNames.replaceAll(":`:", ","));
						responseDTO.setResponseData("crewId", crewAssignment.getKey());
						responseDTO.setResponseData("crewName", crewInfo.getString("crewName"));
						if (filters.containsKey("date")) {
							Date date = ISODate.parse(filters.get("date"), ISODate.DEFAULT_DATE_FORMAT, ISODate.defaultTimeZone);
							responseDTO.setResponseData("date", ISODate.toString(date, ISODate.MONTH_DAY_FORMAT, ISODate.defaultTimeZone));
						}
						responseDTO.setResponseData("status", "");
						responseDTO.setResponseData("crewLeadName", (crewInfo.containsKey("crewLeadName")) ? crewInfo.getString("crewLeadName")
								: resourceNames.get(crewInfo.getString("crewLeadId")));
						responseDTO.setResponseData("crewLeadId", (crewInfo.containsKey("crewLeadId")) ? crewInfo.getString("crewLeadId") : "");
						responseDTO.setResponseData("defaultCrewLeadId", (crewInfo.containsKey("crewLeadId")) ? crewInfo.getString("crewLeadId") : "");
						responseDTO.setResponseData("defaultCrewLeadName", (crewInfo.containsKey("crewLeadName")) ? crewInfo.getString("crewLeadName")
									: resourceNames.get(crewInfo.getString("crewLeadId")));
						responseDTO.setResponseData("overriden", "N");
					}
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		log.error( "Exception occurred while getting the getCrewDefaultResource : -" + config.getUserName()
					+ " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getCrewDefaultResource");
		}
		log.info( "<< getCrewDefaultResource");
		return response;
	}

	@Override
	public IntegrationLayerResponse createCrewResource(Request request, Config config) throws ESCloudException {
		IntegrationLayerResponse response = null;
		try{
		log.info( ">> createCrewResource - params : "+request.getParameters());
			String crewResource = ResourceURLs.crewResAssoc;
			if(crewResource != null){
				ArrayList<HashMap<String,String>> resourceMap = new ArrayList<HashMap<String,String>>();

				Map<String, Object> inputParams = new HashMap<String, Object>();
				Map<String, String> filters = MasterDetatilWBUtil.getMasterParams(request.getJsontext());				
		log.info( ">> createCrewResource - filters : "+filters);
				String resorceId=filters.remove("resourceId");
				String resourceName=filters.remove("resourceName");
										
				if(resorceId !=null && resorceId.trim().length()>0 && resorceId.split(":`:").length >= 1)  
				{
					if(resourceName !=null && resourceName.trim().length()>0 && resourceName.split(":`:").length >= 1)  {
						String [] name=resourceName.split(":`:");
						String [] id = resorceId.split(":`:");
						for(int i=0;i<id.length;i++){
							HashMap<String,String> resourceMapEntry	=	new HashMap<String,String>();
							resourceMapEntry.put("resId", id[i]);
							resourceMapEntry.put("resName", name[i]);
							resourceMap.add(resourceMapEntry);
						}
					}
				}
				
				
				//check whether selected project lead is part of the new resources, if not add him to the selected resource
				String crewLeadId = filters.get("crewLeadId");
				String crewLeadName = filters.get("crewLeadName");
				String crewId = filters.get("crewId");
				boolean check = false;
				for(int j=0; j < resourceMap.size(); j++)
				{
					HashMap<String,String> res	=	new HashMap<String,String>();
					res = resourceMap.get(j);
					if(!StringUtils.isEmpty(crewLeadId) && !StringUtils.isEmpty(crewLeadName)){
						if(res.get("resName").equals(crewLeadName) && res.get("resId").equals(crewLeadId)){
							check = true;
							break;
						}
					}
				}
					if(StringUtils.isEmpty(crewLeadId) && StringUtils.isEmpty(crewLeadName)){	//check if default lead is in the list, if not add him to the resource
						CrewDocument crewDoc = new CrewDocument();
						crewDoc = getCrewDetails(crewId, config);
						if(crewDoc != null){
							HashMap<String,String> resourceMapEntry	=	new HashMap<String,String>();
//							resourceMapEntry.put("resId", crewDoc.crewLeadId);
							
							String APIUrl = config.getUrl();
							String tenantId = ""+config.getTenantId();
		log.info( ">> getResourceDetails for lead "+crewId);
							ResourcePersonDocument resDoc = null;
							try{
									String resResource = ResourceURLs.resourceDetails;
									if(resResource != null){
										resResource = resResource.replace("#personId#", crewDoc.crewLeadId);
										JsonObject resOuput = APICalling.callGETAPI(APIUrl+resResource, tenantId, config.getToken());
										resDoc = (ResourcePersonDocument) DocumentFactory.createClassObjectFromJson(resOuput, ResourcePersonDocument.class, tenantId);
									}	
							}catch (Exception e) {
								e.printStackTrace();
		log.error( "Exception occurred while getting the ResourceDetails: -"+ crewDoc.crewLeadId +" : "+ e.getMessage());
								throw new ESCloudException("Exception occurred while getting the ResourceDetails");
							}							
							
							if(resDoc != null){
								for(int j=0; j < resourceMap.size(); j++)
								{
									HashMap<String,String> res	=	new HashMap<String,String>();
									res = resourceMap.get(j);
									if(!StringUtils.isEmpty(crewDoc.crewLeadId) && !StringUtils.isEmpty(resDoc.userName)){
										if(res.containsKey(crewDoc.crewLeadId) && res.containsValue(resDoc.userName)){
											check = true;
											break;
										}
									}
								}
								if(!check){
									resourceMapEntry.put("resId", crewDoc.crewLeadId);
									resourceMapEntry.put("resName", resDoc.userName);
								}
							}
							resourceMap.add(resourceMapEntry);
					
						}
					}
				//}
				
				if(!check){
					try{
					HashMap<String,String> resourceMapEntry	=	new HashMap<String,String>();
					resourceMapEntry.put("resId", crewLeadId);
					resourceMapEntry.put("resName", crewLeadName);
					resourceMap.add(resourceMapEntry);
					}catch(Exception e){
						e.printStackTrace();
					}
				}

				
				inputParams.putAll(filters);
				inputParams.put("resourceMap", resourceMap);
				//inputParams.put("resourceMap", resourceMap);
//				ArrayList<String> datess	=	new ArrayList<String>();
				String dates=filters.get("date");
				if(dates !=null && dates.trim().length()>0 && dates.split(":`:").length >= 1)  {
					String [] each=dates.split(":`:");
					for(int i=0;i<each.length;i++){
						Date date = ISODate.parse(each[i], ISODate.MONTH_DAY_FORMAT, ISODate.defaultTimeZone);
						inputParams.put("date",ISODate.toString(date, ISODate.DEFAULT_DATE_FORMAT, ISODate.defaultTimeZone));
						String paramsPayload2 = DocumentFactory.getInputPayloadFromMap(inputParams, config, "POST");
//						log.info(config.getTenantId()+"", "input payload for createCrewResource" + paramsPayload2);
						JsonObject jsonResponse2 = APICalling.callPOSTOrPUTAPI(config.getUrl()+crewResource, paramsPayload2, ""+config.getTenantId(), "POST", config.getToken());
						response = DocumentFactory.parseResponseForPostRequests(jsonResponse2, ""+config.getTenantId());
					}
				}
				//inputParams.put("date",datess);
				//String paramsPayload = DocumentFactory.getInputPayloadFromMap(inputParams, config, "POST");
				//log.info(config.getTenantId()+"", "input payload for createCrewResource" + paramsPayload);
				//JsonObject jsonResponse = APICalling.callPOSTOrPUTAPI(config.getUrl()+crewResource, paramsPayload, ""+config.getTenantId(), "POST", config.getToken());
				//response = DocumentFactory.parseResponseForPostRequests(jsonResponse, ""+config.getTenantId());

				/**if(filters.containsKey("endDate")){
					Date Date=ISODate.getStringAsDate(filters.get("date"), ISODate.DEFAULT_DATE_FORMAT);
					Date endDate=ISODate.getStringAsDate(filters.get("endDate"), ISODate.DEFAULT_DATE_FORMAT);
					int i=ISODate.getDifferenceInDays(filters.get("date"), filters.get("endDate"), ISODate.DEFAULT_DATE_FORMAT);
					Date nextDate=Date;
					for(int j=0;j<i;j++){
						 nextDate=ISODate.addDays(nextDate, 1);
							if(nextDate.compareTo(endDate)<=0){
									inputParams.put("date", ISODate.dateAsString(nextDate,ISODate.DEFAULT_DATE_FORMAT));
									String paramsPayload2 = DocumentFactory.getInputPayloadFromMap(inputParams, config, "POST");
		log.info( "input payload for createCrewResource" + paramsPayload2);
									JsonObject jsonResponse2 = APICalling.callPOSTOrPUTAPI(config.getUrl()+crewResource, paramsPayload2, ""+config.getTenantId(), "POST", config.getToken());
									response = DocumentFactory.parseResponseForPostRequests(jsonResponse2, ""+config.getTenantId());
									}
					}
				}**/

				if (response != null && response.getResponseList() != null) {
					
						Response responseDTO = response.getResponseList().get(0);
						if (responseDTO.getStatusCode() == 0) {
							responseDTO.setStatusMsg(Messages.getProperty("KG007", "Crew Resource Association","",""));
						} else if (responseDTO.getStatusMsg()!=null && ResourceURLs.INTERNAL_SERVER_ERROR.equalsIgnoreCase(responseDTO.getStatusMsg())) {
							responseDTO.setStatusMsg(Messages.getProperty("KG010", "Crew Resource Association","",""));
						}
				}
			}

		}catch (Exception e) {
		log.error( "Exception occurred in createCrewResource" + e.getMessage());
			e.printStackTrace();
			return DocumentFactory.setErrorReponseForPostRequests(new ESCloudException("Unable to add the createCrewResource"), ""+config.getTenantId());
		}
		log.info( "<< createCrewResource");
		return response;
	}
	/*public IntegrationLayerResponse createCrewResource(Request request, Config config) throws ESCloudException {
		IntegrationLayerResponse response = null;
		try {
		log.info( ">> createCrewResource - params : " + request.getParameters());
			String crewResource = ResourceURLs.crewResAssoc;
			if (crewResource != null) {
				ArrayList<HashMap<String, String>> resourceMap = new ArrayList<HashMap<String, String>>();

				Map<String, Object> inputParams = new HashMap<String, Object>();
				Map<String, String> filters = MasterDetatilWBUtil.getMasterParams(request.getJsontext());
				String resorceId = filters.remove("resourceId");
				String resourceName = filters.remove("resourceName");
				if (resorceId != null && resorceId.trim().length() > 0 && resorceId.split(":`:").length >= 1) {
					if (resourceName != null && resourceName.trim().length() > 0 && resourceName.split(":`:").length >= 1) {
						String[] name = resourceName.split(":`:");
						String[] id = resorceId.split(":`:");
						for (int i = 0; i < id.length; i++) {
							HashMap<String, String> resourceMapEntry = new HashMap<String, String>();
							resourceMapEntry.put("resId", id[i]);
							resourceMapEntry.put("resName", name[i]);
							resourceMap.add(resourceMapEntry);
						}
					}
				}
				inputParams.putAll(filters);
				inputParams.put("resourceMap", resourceMap);
				// inputParams.put("resourceMap", resourceMap);
				// ArrayList<String> datess = new ArrayList<String>();
				String dates = filters.get("date");
				if (dates != null && dates.trim().length() > 0 && dates.split(":`:").length >= 1) {
					String[] each = dates.split(":`:");
					for (int i = 0; i < each.length; i++) {
						Date date = ISODate.parse(each[i], ISODate.MONTH_DAY_FORMAT, ISODate.defaultTimeZone);
						inputParams.put("date", ISODate.toString(date, ISODate.DEFAULT_DATE_FORMAT, ISODate.defaultTimeZone));
						String paramsPayload2 = DocumentFactory.getInputPayloadFromMap(inputParams, config, "POST");
		log.info( "input payload for createCrewResource" + paramsPayload2);
						JsonObject jsonResponse2 = APICalling.callPOSTOrPUTAPI(config.getUrl() + crewResource, paramsPayload2,
								"" + config.getTenantId(), "POST", config.getToken());
						response = DocumentFactory.parseResponseForPostRequests(jsonResponse2, "" + config.getTenantId());
					}
				}
				// inputParams.put("date",datess);
				// String paramsPayload =
				// DocumentFactory.getInputPayloadFromMap(inputParams, config,
				// "POST");
				// log.info(config.getTenantId()+"",
				// "input payload for createCrewResource" + paramsPayload);
				// JsonObject jsonResponse =
				// APICalling.callPOSTOrPUTAPI(config.getUrl()+crewResource,
				// paramsPayload, ""+config.getTenantId(), "POST",
				// config.getToken());
				// response =
				// DocumentFactory.parseResponseForPostRequests(jsonResponse,
				// ""+config.getTenantId());

				if (response != null && response.getResponseList() != null) {
					Response responseDTO = response.getResponseList().get(0);
					if (responseDTO.getStatusCode() == 0) {
						responseDTO.setStatusMsg(Messages.getProperty("KG007", "Crew Resource Association","",""));
					} else if (responseDTO.getStatusMsg()!=null && ResourceURLs.INTERNAL_SERVER_ERROR.equalsIgnoreCase(responseDTO.getStatusMsg())) {
						responseDTO.setStatusMsg(Messages.getProperty("KG010", "Crew Resource Association","",""));
					}
				}
			}

		} catch (Exception e) {
		log.error( "Exception occurred in createCrewResource" + e.getMessage());
			e.printStackTrace();
			return DocumentFactory.setErrorReponseForPostRequests(new ESCloudException("KG010", "Crew Resource Association", "", ""),
					"" + config.getTenantId());
		}
		log.info( "<< createCrewResource");
		return response;
	}*/

	@SuppressWarnings("unchecked")
	@Override
	public IntegrationLayerResponse editCrewResource(Request request, Config config) throws ESCloudException {
		IntegrationLayerResponse response = null;
		try {
		log.info( ">> editCrewResource - params : " + request.getParameters());
			String crewResource = ResourceURLs.crewResAssoc;
			if (crewResource != null) {
				ArrayList<HashMap<String, String>> resourceMap = new ArrayList<HashMap<String, String>>();
				Map<String, String> filters = request.getParameters();
				String crewLeadName="";
				String crewLeadId="";
				if (filters.containsKey("_id") || filters.containsKey("id")) {
					String id = null;
					if (filters.containsKey("_id")) {
						id = filters.remove("_id");
					} else {
						id = filters.remove("id");
					}
					
					Map<String, Object> inputParams = new HashMap<String, Object>();

					String resourceName = filters.remove("resourceName");
					if (StringUtils.isEmpty(resourceName)) {
						filters.put("crewLeadName", "");
					}
					crewLeadName = filters.remove("crewLeadName");
					if (!StringUtils.isEmpty(resourceName) && resourceName.contains(",")) {
						resourceName = resourceName.replaceAll(",", ":`:");
					}
					resourceName += ":`:" + crewLeadName;

					if (inputParams.get("status") != null && ((String) inputParams.get("status")).equalsIgnoreCase("Active"))
						inputParams.put("status", true);
					else if (inputParams.get("status") != null && ((String) inputParams.get("status")).equalsIgnoreCase("Inactive"))
						inputParams.put("status", false);

					if (!StringUtils.isEmpty(resourceName)) {
						String personResource = ResourceURLs.resource;
						Map<String, String> personfilters = new HashMap<String, String>();
						personfilters.put("userName", resourceName);
						String queryParam = DocumentFactory.getQueryParamFromMap(personfilters, null, null, config);
						if (queryParam != null && !queryParam.equals("")) {
							personResource = personResource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
						}
		log.info( ">> fetching personIds for persons " + resourceName);
						JsonObject crewOutput = APICalling.callGETAPI(config.getUrl() + personResource, config.getTenantId() + "",
								config.getToken());
						if (crewOutput != null && crewOutput.containsKey("list")) {
							JsonArray list = (JsonArray) crewOutput.get("list");
							List<ResourcePersonDocument> resourcePersonList = (List<ResourcePersonDocument>) DocumentFactory
									.createListOfClassObjectFromJson(list, ResourcePersonDocument.class, config.getTenantId() + "");
							for (ResourcePersonDocument personDoc : resourcePersonList) {
								HashMap<String, String> resourceMapEntry = new HashMap<String, String>();
								resourceMapEntry.put("resId", personDoc.id);
								resourceMapEntry.put("resName", personDoc.userName);
								resourceMap.add(resourceMapEntry);
								if(personDoc.userName.equals(crewLeadName)){
									crewLeadId=personDoc.id;
								}
							}
						}
					}

					/*
					 * if(resourceName !=null && resourceName.trim().length()>0
					 * && resourceName.split(":`:").length >= 1) { String []
					 * name=resourceName.split(":`:"); for(int
					 * i=0;i<name.length;i++){ String personResource =
					 * ResourceURLs.resource; Map<String, String>
					 * personfilters=new HashMap<String,String>();
					 * personfilters.put("userName",name[i]); String queryParam
					 * = DocumentFactory.getQueryParamFromMap(personfilters,
					 * null , null, config); if(queryParam != null &&
					 * !queryParam.equals("")){ personResource = personResource
					 * + "?query="+URLEncoder.encode(queryParam,"utf-8"); }
					 * log.info( config.getTenantId()+"",
					 * ">> fetching personId for person "+name[i]); JsonObject
					 * crewOutput =
					 * APICalling.callGETAPI(config.getUrl()+personResource,
					 * config.getTenantId()+"", config.getToken());
					 * ResourcePersonDocument personDoc=null;
					 * if(crewOutput!=null && crewOutput.containsKey("list")){
					 * JsonArray list = (JsonArray) crewOutput.get("list");
					 * personDoc = (ResourcePersonDocument)
					 * DocumentFactory.createClassObjectFromJson((JsonObject)
					 * list.get(0), ResourcePersonDocument.class,
					 * config.getTenantId()+""); }
					 * 
					 * 
					 * HashMap<String,String> resourceMapEntry = new
					 * HashMap<String,String>(); resourceMapEntry.put("resId",
					 * personDoc.id); resourceMapEntry.put("resName", name[i]);
					 * resourceMap.add(resourceMapEntry); } }
					 */
					inputParams.put("resourceMap", resourceMap);
					if(!StringUtils.isEmpty(crewLeadId) && !StringUtils.isEmpty(crewLeadName)){
						inputParams.put("crewLeadId", crewLeadId);
						inputParams.put("crewLeadName",crewLeadName);
					}
					String assignDate = filters.remove("date");
					inputParams.putAll(filters);

					if (!StringUtils.isEmpty(assignDate)) {
						inputParams.put("date", ISODate.convertBetweenFormats(assignDate, ISODate.MONTH_DAY_FORMAT, ISODate.DEFAULT_DATE_FORMAT));
					} else {
						Date date = ISODate.parse(ISODate.nowAsString(), ISODate.ISO_DATE_ONLY_FORMAT, ISODate.defaultTimeZone);
						inputParams.put("date", ISODate.toString(date, ISODate.DEFAULT_DATE_FORMAT));
					}
					// if(dates !=null && dates.trim().length()>0 &&
					// dates.split(":`:").length >= 1) {
					/*
					 * String [] each=dates.split(":`:"); for(int
					 * i=1;i<each.length;i++){ inputParams.put("date",each[i]);
					 * String paramsPayload2 =
					 * DocumentFactory.getInputPayloadFromMap(inputParams,
					 * config, "POST");
					 * log.info(config.getTenantId()+"",
					 * "input payload for createCrewResource" + paramsPayload2);
					 * JsonObject jsonResponse2 =
					 * APICalling.callPOSTOrPUTAPI(config.getUrl()+crewResource,
					 * paramsPayload2, ""+config.getTenantId(), "POST",
					 * config.getToken()); response =
					 * DocumentFactory.parseResponseForPostRequests
					 * (jsonResponse2, ""+config.getTenantId()); }
					 */
					// inputParams.put("date",each[0]);
					String paramsPayload = "";
					String resourceType = "POST";
					if (StringUtils.isEmpty(id)) {
						paramsPayload = DocumentFactory.getInputPayloadFromMap(inputParams, config, resourceType);
					} else {
						resourceType = "PUT";
						crewResource = crewResource + "/" + id;
						paramsPayload = DocumentFactory.getInputPayloadFromMap(inputParams, config, resourceType);
					}
		log.info( "input payload for editCrewResource" + paramsPayload);
					JsonObject jsonResponse = APICalling.callPOSTOrPUTAPI(config.getUrl() + crewResource, paramsPayload, "" + config.getTenantId(),
							resourceType, config.getToken());
					response = DocumentFactory.parseResponseForPostRequests(jsonResponse, "" + config.getTenantId());

					// }
					if (response != null && response.getResponseList() != null && response.getResponseList().size() > 0) {
						List<Response> responseDTOs = response.getResponseList();
						Response responseDTO = responseDTOs.get(0);
						if (responseDTO.getStatusCode() == 0) {
							responseDTO.setStatusMsg(Messages.getProperty("KG001", "Crew Resource Association", "", ""));
						} else if (responseDTO.getStatusMsg()!=null && ResourceURLs.INTERNAL_SERVER_ERROR.equalsIgnoreCase(responseDTO.getStatusMsg())){
							responseDTO.setStatusMsg(Messages.getProperty("KG002", "Crew Resource Association", "", ""));
						}
					}
				} else {
		log.error( "Id is not present to update the Crew Resource");
					return DocumentFactory.setErrorReponseForPostRequests(new ESCloudException("KG002", "Crew Resource", "", ""),
							"" + config.getTenantId());
				}

			}
		} catch (Exception e) {
		log.error( "Exception occurred in editCrewResource" + e.getMessage());
			e.printStackTrace();
			return DocumentFactory.setErrorReponseForPostRequests(new ESCloudException("KG002", "Crew Resource", "", ""),
					"" + config.getTenantId());
		}
		log.info( "<< editCrewResource");
		return response;
	}

	@Override
	public IntegrationLayerResponse getCrewNames(Request request, Config config) throws ESCloudException {
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		CrewDocument crewDoc = null;
		if (request.getParameters().containsKey("crewId")) {
			String crewId = request.getParameters().get("crewId");
			crewDoc = getCrewDetails(crewId, config);
		}
		response.setResponseList(parseForCrew(getCrewName(request, config), crewDoc, "" + config.getTenantId()));
		return response;

	}

	@SuppressWarnings("unchecked")
	private List<ResourcePersonDocument> getCrewName(Request request, Config config) {
		List<ResourcePersonDocument> crewNames = new ArrayList<ResourcePersonDocument>();
		log.info( ">> getCrewName");
		try {
			//
			String sourceSystem = ResourceURLs.crewResource;
			if (sourceSystem != null) {
				List<String> projection = new ArrayList<String>();
				projection.add("_id");
				projection.add("userName");
				Map<String, String> sortBy = new HashMap<String, String>();
				Map<String, String> filters = request.getParameters();
				FilterDTO filter;

//				filters.put("active", true);

				FilterCriteria filterCriteria = new FilterCriteria();

				for (Map.Entry<String, String> entry : filters.entrySet()) {
					filter = new FilterDTO();

					filter.setAttribbuteName(entry.getKey());
					filter.setOperator("IN");
					filter.addValue(entry.getValue());

					filterCriteria.addFilter(filter);
				}

				filter = new FilterDTO();

				filter.setAttribbuteName("active");
				filter.setOperator("IN");
				filter.addValue(true);

				filterCriteria.addFilter(filter);
                if(request.getSerachCriteria()!=null && request.getSerachCriteria().trim().length()>0){
                	filter = new FilterDTO();
                	filter.setAttribbuteName("userName");
                	filter.setOperator("EQ_PATTERN");
                	filter.addValue(request.getSerachCriteria().trim());
                    filterCriteria.addFilter(filter);
                }
				String queryParam = DocumentFactory.getQueryParamFromCriteria(filterCriteria, sortBy, projection, config);

				if (queryParam != null && !queryParam.equals("")) {
					sourceSystem = sourceSystem + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject sourceOutput = APICalling.callGETAPI(config.getUrl() + sourceSystem, config.getTenantId() + "",
						config.getToken());
				if (sourceOutput != null && sourceOutput.containsKey("list")) {
					JsonArray list = (JsonArray) sourceOutput.get("list");
					crewNames = (List<ResourcePersonDocument>) DocumentFactory.createListOfClassObjectFromJson(list, ResourcePersonDocument.class,
							config.getTenantId() + "");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		log.error(
					"Exception occurred while getting the getCrewName : -" + config.getUserName() + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getCrewName");
		}
		log.info( "<< getCrewName");
		return crewNames;
	}

	private List<Response> parseForCrew(List<ResourcePersonDocument> list, CrewDocument crewDoc, String string) {
		Response responseDTO = null;
		String assignedResources = "";
		String resources = "";
		String leadResourceName = "";
		String crewLeadId = "";
		List<Response> responseDTOs = new ArrayList<Response>();
		if (list != null && list.size() > 0) {
			for (int i = 0; i < list.size(); i++) {
				ResourcePersonDocument crew1 = list.get(i);
				assignedResources = assignedResources + crew1.getUserName() + ",";
				if (crewDoc != null && crewDoc.crewLeadId != null && (crewDoc.crewLeadId).equalsIgnoreCase(crew1.id)) {
					crewLeadId = crew1.id;
					leadResourceName = crew1.getUserName();
				}
			}
			if (assignedResources.endsWith(",")) {
				resources = assignedResources.substring(0, assignedResources.length() - 1);
			}
			for (ResourcePersonDocument crew : list) {
				responseDTO = new Response();
				responseDTOs.add(responseDTO);

				responseDTO.setResponseData("_id", crew.getId());
				responseDTO.setResponseData("userName", crew.getUserName());
				responseDTO.setResponseData("assignedResources", resources);
				responseDTO.setResponseData("leadResourceName", leadResourceName);
				responseDTO.setResponseData("crewLeadId", crewLeadId);
			}

		}
		return responseDTOs;
	}

	private IntegrationLayerResponse parseForCrewAssignedResource(List<CrewResourceDTO> crewResources, Config config, String id) {
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		List<Response> responseDTOs = new ArrayList<Response>();
		response.setResponseList(responseDTOs);
		Response responseDTO = null;
		// ArrayList<String> resourceIds=new ArrayList();
		if (crewResources != null && crewResources.size() > 0) {
			for (CrewResourceDTO crewResource : crewResources) {
				if (crewResource.resourceMap != null && crewResource.resourceMap.size() > 0) {
					for (Map<String, String> res : crewResource.resourceMap) {
						responseDTO = new Response();
						responseDTOs.add(responseDTO);
						responseDTO.setResponseData("_id", crewResource.getId());
						responseDTO.setResponseData("crewId", crewResource.getCrewId());
						responseDTO.setResponseData("crewName", crewResource.getCrewName());
						// responseDTO.setResponseData("date",
						// crewResource.getDate());
						responseDTO.setResponseData("resourceName", res.get("resName"));
						responseDTO.setResponseData("resourceId", res.get("resId"));
						// resourceIds.add(res.get("resId"));
					}
				}
				DocumentFactory.addUserDefined(crewResource, responseDTO);
			}

		}
		return response;
	}

	@SuppressWarnings("unchecked")
	private List<CrewResourceDTO> getCrewAssignedeResource(Map<String, String> filters, Config config) {
		List<CrewResourceDTO> crewResources = new ArrayList<CrewResourceDTO>();
		log.info( ">> getCrewResource");
		try {
			String crewResourceAssociation = ResourceURLs.crewResAssoc;
			if (crewResourceAssociation != null) {
				Map<String, String> sortBy = new HashMap<String, String>();
				sortBy.put("lastUpdateDate", "DESC_ORDER");
				// sortBy.put("crewName", "ASC_ORDER");
				String queryParam = DocumentFactory.getQueryParamFromMap(filters, sortBy, null, config);
				if (queryParam != null && !queryParam.equals("")) {
					crewResourceAssociation = crewResourceAssociation + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject crewOuput = APICalling.callGETAPI(config.getUrl() + crewResourceAssociation, config.getTenantId() + "",
						config.getToken());
				if (crewOuput != null && crewOuput.containsKey("lsit")) {
					JsonArray list = (JsonArray) crewOuput.get("list");
					crewResources = (List<CrewResourceDTO>) DocumentFactory.createListOfClassObjectFromJson(list, CrewResourceDTO.class,
							config.getTenantId() + "");
				}
			}
		} catch (Exception e) {
		log.error( "Exception occurred while getting the getCrewResource : -" + config.getUserName() + " : "
					+ e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getCrewResource");
		}
		log.info( "<< getCrewResource");
		return crewResources;
	}

	@Override
	public IntegrationLayerResponse assignCrewLead(Request request, Config config) throws ESCloudException {
		IntegrationLayerResponse response = null;
		try {
		log.info( ">> editCrewResource - params : " + request.getParameters());
			String crewResource = ResourceURLs.crewResAssoc;
			if (crewResource != null) {
				Map<String, Object> inputParams = new HashMap<String, Object>();
				Map<String, String> filters = request.getParameters();
				Map<String, String> filters2 = null;
				filters2 = new HashMap<String, String>();
				Map<String, String> filters3 = new HashMap<String, String>();
				if (filters.containsKey("_id") || filters.containsKey("id")) {
					String id = null;
					if (filters.containsKey("_id")) {
						filters2.put("_id", filters.get("_id"));
						id = filters.remove("_id");
					} else {
						filters2.put("id", filters.get("id"));
						id = filters.remove("id");
					}
					if (filters.containsKey("resourceName")) {
						filters.remove("resourceName");
					}

					crewResource = crewResource + "/" + id;
					if (filters.containsKey("crewLeadId")) {
						filters3.put("userName", filters.get("crewLeadId"));
						List<CrewResourceDTO> crewResource2 = getCrewResource(filters2, config);
						if (crewResource2 != null && crewResource2.size() > 0) {
							for (CrewResourceDTO crewResource1 : crewResource2) {
		log.info( "" + crewResource1.crewName);
								if (crewResource1.resourceMap != null && crewResource1.resourceMap.size() > 0) {
									for (Map<String, String> res : crewResource1.resourceMap) {
										if (filters.get("crewLeadId").equalsIgnoreCase(res.get("resName"))) {
											inputParams.put("crewLeadName", filters.get("crewLeadId"));
										}
									}
								}
							}
						}
						request.setParameter("userName", filters.get("crewLeadId"));
						List<ResourcePersonDocument> resource = getResourceDTOs(request, config, false);
						if (resource != null && resource.size() > 0) {
							for (ResourcePersonDocument resources : resource) {
		log.info( "" + resources.userName);
								if (resources.id != null && resources.id != "") {
									inputParams.put("crewLeadId", resources.id);
								}
							}
						}
					}
					if (!inputParams.containsKey("crewLeadName")) {//KG027
						return DocumentFactory.setErrorReponseForPostRequests(new ESCloudException("KG027", "Selected Resource", "assigned to the Crew", ""), "" + config.getTenantId());
					}

					String paramsPayload = DocumentFactory.getInputPayloadFromMap(inputParams, config, "PUT");
		log.info( "input payload for editCrewResource" + paramsPayload);
					JsonObject jsonResponse = APICalling.callPOSTOrPUTAPI(config.getUrl() + crewResource, paramsPayload, "" + config.getTenantId(),
							"PUT", config.getToken());
					response = DocumentFactory.parseResponseForPostRequests(jsonResponse, "" + config.getTenantId());
					if (response != null && response.getResponseList() != null && response.getResponseList().size() > 0) {
						List<Response> responseDTOs = response.getResponseList();
						Response responseDTO = responseDTOs.get(0);
						if (responseDTO.getStatusCode() == 0) {
							responseDTO.setStatusMsg(Messages.getProperty("KG001", "Crew Resource Association", "", ""));
						} else if (responseDTO.getStatusMsg()!=null && ResourceURLs.INTERNAL_SERVER_ERROR.equalsIgnoreCase(responseDTO.getStatusMsg())) {
							responseDTO.setStatusMsg(Messages.getProperty("KG002", "Crew Resource Association", "", ""));
						}

					}
				} else {
					log.error(config.getTenantId() + "", "Id is not present to update the Crew Resource");//KG002
					return DocumentFactory.setErrorReponseForPostRequests(new ESCloudException("KG002", "Crew Resource", "", ""),
							"" + config.getTenantId());
				}

			}
		} catch (Exception e) {
		log.error( "Exception occurred in editCrewResource" + e.getMessage());
			e.printStackTrace();
			return DocumentFactory.setErrorReponseForPostRequests(new ESCloudException("KG002", "Crew Resource", "", ""),
					"" + config.getTenantId());
		}
		log.info( "<< editCrewResource");
		return response;
	}

	public CrewDocument getCrewDetailsFromCrewName(String crewName, Config config) throws ESCloudException {

		log.info( ">> getCrewDetailsFromCrewName");
		CrewDocument crewDoc = null;
		try {

			String resource = ResourceURLs.crew;

			Map<String, String> filters = new HashMap<String, String>();
			filters.put("crewName", crewName);

			String queryParam = DocumentFactory.getQueryParamFromMap(filters, null, config);

			if (queryParam != null && !queryParam.equals("")) {
				resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
			}
			JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());

			JsonArray list = (JsonArray) output.get("list");
			JsonObject resourceJson = null;
			if (list != null && list.size() > 0) {
				resourceJson = (JsonObject) list.get(0);
				crewDoc = (CrewDocument) DocumentFactory.createClassObjectFromJson(resourceJson, CrewDocument.class, config.getTenantId() + "");
			}

		} catch (Exception e) {
		log.error( "Exception occurred while getting the CrewDetails: -" + crewName + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the CrewDetails");
		}
		log.info( "<< getCrewDetailsFromCrewName");
		return crewDoc;
	}

	@SuppressWarnings("unchecked")
	public Map<String, CrewDocument> getCrewsMap(Map<String, String> filters, Config config) {

		Map<String, CrewDocument> crews = new HashMap<String, CrewDocument>();
		log.info( ">> getCrewsMap : " + filters);

		try {
			String resource = ResourceURLs.crew;
			if (resource != null) {
				List<String> projection = new ArrayList<String>();
				projection.add("crewName");
				projection.add("orgId");
				projection.add("id");

				String queryParam = DocumentFactory.getQueryParamFromMap(filters, null, config);

				if (queryParam != null && !queryParam.equals("")) {
					resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());

				JsonArray list = (JsonArray) output.get("list");
				if (list != null && list.size() > 0) {
					List<CrewDocument> crewsList = (List<CrewDocument>) DocumentFactory.createListOfClassObjectFromJson(list, CrewDocument.class,
							config.getTenantId() + "");
					for (CrewDocument crew : crewsList)
						crews.put(crew.id, crew);
				}
				/*
				 * JsonObject resourceJson = null; for (int i = 0; i <
				 * list.size(); i++) { resourceJson = (JsonObject)list.get(i);
				 * CrewDocument crew = (CrewDocument)
				 * DocumentFactory.createClassObjectFromJson(resourceJson,
				 * CrewDocument.class, config.getTenantId()+"");
				 * crews.put(crew.id,crew); }
				 */
			}

		} catch (Exception e) {
			e.printStackTrace();
		log.error(
					"Exception occurred while getting the getCrews : -" + config.getUserName() + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getCrews");
		}
		log.info( "<< getCrews");
		return crews;
	}

	@Override
	public ResourcePersonDocument getResourceDetails(String resourceId, Config config) {

		log.info( ">> getResourceDetails : " + resourceId);
		ResourcePersonDocument person = null;
		try {
			String resource = ResourceURLs.resource;
			if (resourceId != null) {
				resource = resource + "/" + resourceId;
				JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());
				person = (ResourcePersonDocument) DocumentFactory.createClassObjectFromJson(output, ResourcePersonDocument.class,
						config.getTenantId() + "");
			}

		} catch (Exception e) {
			e.printStackTrace();
		log.error( "Exception occurred while getting the getResourcesMap : -" + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getResourcesMap");
		}
		log.info( "<< getResourceDetails");
		return person;
	}

	@SuppressWarnings("unchecked")
	public Map<String, ResourcePersonDocument> getResourcesMap(Map<String, String> filters, Config config) {

		Map<String, ResourcePersonDocument> resources = new HashMap<String, ResourcePersonDocument>();
		log.info( ">> getResourcesMap : " + filters);

		try {
			String resource = ResourceURLs.resource;
			if (resource != null) {
				List<String> projection = new ArrayList<String>();
				projection.add("userName");
				projection.add("orgId");
				projection.add("assignedOrgIds");
				projection.add("id");
				projection.add("sourceResourceId");
				projection.add("defaultMaterialAccount");
				projection.add("lastName");
				projection.add("firstName");

				String queryParam = DocumentFactory.getQueryParamFromMap(filters, null, config);

				if (queryParam != null && !queryParam.equals("")) {
					resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());
				if (output != null && output.containsKey("list")) {
					JsonArray list = (JsonArray) output.get("list");
					List<ResourcePersonDocument> resourcePersonDocs = (List<ResourcePersonDocument>) DocumentFactory.createListOfClassObjectFromJson(
							list, ResourcePersonDocument.class, config.getTenantId() + "");
					for (ResourcePersonDocument person : resourcePersonDocs) {
						resources.put(person.id, person);
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		log.error( "Exception occurred while getting the getResourcesMap : -" + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getResourcesMap");
		}
		log.info( "<< getResourcesMap");
		return resources;
	}

	@Override
	public IntegrationLayerResponse getSalesReps(Request request, Config config) {
		return getReps(request, config, "SalesRep");
	}

	public IntegrationLayerResponse getReps(Request request, Config config, String type) {
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		CustomerDocument customerDocument = null;
		Map<String, String> filters = request.getParameters();
		log.info( ">> getReps : " + filters);
		try {
			String resource = ResourceURLs.customer;
			String repName = null;
			String repId = null;
			if (filters.containsKey("customerId") && filters.get("customerId") != null && !"".equals(filters.get("customerId"))) {
				resource = resource + "/" + filters.remove("customerId");
				List<String> projection = new ArrayList<String>();
				projection.add("userDefined.celRepId");
				projection.add("userDefined.celRepName");
				projection.add("customerRepName");
				projection.add("customerRepId");
				Map<String, String> sortBy = new HashMap<String, String>();
				sortBy.put("value", "ASC_ORDER");

				JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());

				customerDocument = (CustomerDocument) DocumentFactory.createClassObjectFromJson(output, CustomerDocument.class, config.getTenantId()
						+ "");
				if ("SalesRep".equalsIgnoreCase(type)) {
					repName = customerDocument.customerRepName;
					repId = customerDocument.customerRepId;
				} else if ("CELRep".equalsIgnoreCase(type)) {
					Map<String, Object> userDefined = customerDocument.userDefined;
					if (userDefined != null) {
						if (userDefined.get("celRepId") != null)
							repId = (String) userDefined.get("celRepId");
						if (userDefined.get("celRepName") != null)
							repName = (String) userDefined.get("celRepName");
					}
				}
			}
			// TODO Show all the Users for now, In each impl, the logic to
			// filter the sales rep list needs to be added
			// request.setParameter("jobCode", "Sales");
			response.setResponseList(parseForResources(getResourceDTOs(request, config, true), "" + config.getTenantId(), repName, repId));
		} catch (Exception e) {
			e.printStackTrace();
		log.error( "Exception occurred while getting the SalesReps : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the SalesReps");
		}
		log.info( "<< getSalesReps");
		return response;
	}

    @Override
	public IntegrationLayerResponse getCELReps(Request request, Config config) {
		return getReps(request, config, "CELRep");
	}

/*	@Override
	public IntegrationLayerResponse getResourceTodaySummary(Request request, Config config) {
		// TODO Auto-generated method stub
		Map<String, String> filters = new HashMap<String, String>();
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		List<Response> responseList = new ArrayList<Response>();
		Response responseDTO = new Response();
		responseList.add(responseDTO);
		response.setResponseList(responseList);
		try {
			if ((request.getParameters() != null && !request.getParameters().containsKey("resourceId"))
					|| request.getParameters().get("resourceId").equalsIgnoreCase("")
					|| request.getParameters().get("resourceId").equalsIgnoreCase("null")) {
				request.setParameter("resourceId", DataAccessFactory.instance().getCrewDAO().getResourceDetailsForESUsername(config).id);
			}

			NonLeadDAOImpl nonLeadDAOImpl = new NonLeadDAOImpl();
			String currentShiftTimeLogId = nonLeadDAOImpl.getCurrentShiftTimeLogId(request, config);

			if (currentShiftTimeLogId == null) {
				responseDTO.setResponseData("currentStatus", "Shift not Started");
				responseDTO.setResponseData("workOrderNumber", "NA");
				responseDTO.setResponseData("description", "NA");
				responseDTO.setResponseData("workOrderStatus", "NA");
			} else {
				filters = new HashMap<String, String>();
				filters.put("shiftTimeLogId", currentShiftTimeLogId);

				HashMap<String, String> sortBy = new HashMap<String, String>();
				sortBy.put("lastUpdateDate", "DESC_ORDER");
				JsonArray list = DataAccessFactory.instance().getCrewDAO().getCrewTimeLogRecords(filters, sortBy, config);
				if (list.size() > 0) {
					WorkOrderTimeLogDocument woTimeLog = (WorkOrderTimeLogDocument) DocumentFactory.createClassObjectFromJson(list.getJsonObject(0),
							WorkOrderTimeLogDocument.class, "" + config.getTenantId());
					if (woTimeLog.logType == CrewLogType.ADMIN || woTimeLog.logType == CrewLogType.BREAK) {
						if (woTimeLog.logType == CrewLogType.ADMIN) {
							if (woTimeLog.endTime == null || "".equals(woTimeLog.endTime))
								responseDTO.setResponseData("currentStatus", "Admin Activity In Progress");
							else
								responseDTO.setResponseData("currentStatus", "Admin Activity Ended");

						} else if (woTimeLog.logType == CrewLogType.BREAK) {
							if (woTimeLog.endTime == null || "".equals(woTimeLog.endTime))
								responseDTO.setResponseData("currentStatus", "Break In Progress");
							else
								responseDTO.setResponseData("currentStatus", "Break Ended");
						}
						responseDTO.setResponseData("workOrderNumber", "NA");
						responseDTO.setResponseData("description", "NA");
						responseDTO.setResponseData("workOrderStatus", "NA");
					} else if (woTimeLog.logType == CrewLogType.CLOCK_TRAVEL || woTimeLog.logType == CrewLogType.CLOCK_ACTIVITY) {
						if (woTimeLog.logType == CrewLogType.CLOCK_TRAVEL) {
							if (woTimeLog.endTime == null || "".equals(woTimeLog.endTime)) {
								responseDTO.setResponseData("currentStatus", "Travel In Progress");
								if (woTimeLog.travelToOffice != null && woTimeLog.travelToOffice == OptionalEnum.Yes) {
									responseDTO.setResponseData("currentStatus", "Travelling to Office");
									responseDTO.setResponseData("workOrderNumber", "NA");
									responseDTO.setResponseData("description", "NA");
								}
							} else
								responseDTO.setResponseData("currentStatus", "Travel Ended");

						} else if (woTimeLog.logType == CrewLogType.CLOCK_ACTIVITY) {
							if (woTimeLog.endTime == null || "".equals(woTimeLog.endTime))
								responseDTO.setResponseData("currentStatus", "Activity In Progress");
							else
								responseDTO.setResponseData("currentStatus", "Activity Ended");
						}
						if (woTimeLog.workOrderId != null && woTimeLog.workOrderId.trim().length() > 0) {
							WorkOrder wo = new WorkOrderDAOImpl().getSourceWorkOrderInfo(config.getUrl(), woTimeLog.workOrderId,
									"" + config.getTenantId(), config);
							responseDTO.setResponseData("workOrderNumber", wo.sourceWorkOrderId);
							responseDTO.setResponseData("description", wo.requestDescription);
							responseDTO.setResponseData("workOrderStatus", wo.workOrderStatus);
						} else {
							responseDTO.setResponseData("workOrderNumber", "NA");
							responseDTO.setResponseData("description", "NA");
							responseDTO.setResponseData("workOrderStatus", "NA");
						}
					}
				} else {
					responseDTO.setResponseData("currentStatus", "Shift started");
					responseDTO.setResponseData("workOrderNumber", "NA");
					responseDTO.setResponseData("description", "NA");
					responseDTO.setResponseData("workOrderStatus", "NA");
				}
			}

			return response;
		} catch (Exception e) {
		log.error( "Exception occurred in getResourceTodaySummary" + e.getMessage());
			e.printStackTrace();
			throw new ESCloudException("Exception occurred in getResourceTodaySummary" + e.getMessage());
		} finally {
		log.info( "<< getResourceTodaySummary");
		}
	}*/

	/*
	 * public IntegrationLayerResponse getResourceTodaySummaryBackup(Request
	 * request, Config config) { // TODO Auto-generated method stub //
	 * Map<String, String> filters = new HashMap<String,String>();
	 * IntegrationLayerResponse response = new IntegrationLayerResponse();
	 * List<Response> responseList = new ArrayList<Response>(); Response
	 * responseDTO = new Response(); responseList.add(responseDTO);
	 * response.setResponseList(responseList); try{ if((request.getParameters()
	 * != null && !request.getParameters().containsKey("resourceId")) ||
	 * request.getParameters().get("resourceId").equalsIgnoreCase("") ||
	 * request.getParameters().get("resourceId").equalsIgnoreCase("null")){
	 * request.setParameter("resourceId",
	 * DataAccessFactory.instance().getCrewDAO
	 * ().getResourceDetailsForESUsername(config).id); }
	 * 
	 * List<FilterDTO> filterDTOs = new ArrayList<FilterDTO>();
	 * 
	 * Date date = new Date();
	 * 
	 * String modifiedDate= ISODate.toString(date,
	 * ISODate.ISO_DATE_ONLY_FORMAT);
	 * 
	 * String startDate = ISODate.getISODateFormat(98+"",
	 * modifiedDate+"T"+"00:00:00:000",
	 * ISODate.ISO_DATE_TIME_FORMAT_WITH_TIMEZONE); // String endDate =
	 * ISODate.getISODateFormat(98+"", modifiedDate+"T"+"23:59:59:999",
	 * ISODate.ISO_DATE_TIME_FORMAT_WITH_TIMEZONE);
	 * 
	 * 
	 * 
	 * FilterDTO filter = new FilterDTO(); filterDTOs.add(filter);
	 * filter.setAttribbuteName("createDate"); filter.setOperator("GTE");
	 * filter.addValue(startDate);
	 * 
	 * filter = new FilterDTO(); filterDTOs.add(filter);
	 * filter.setOperator("EQ_CASE_SENSITIVE");
	 * filter.setAttribbuteName("resourceId");
	 * filter.addValue(request.getParameters().get("resourceId"));
	 * 
	 * filter = new FilterDTO(); filterDTOs.add(filter);
	 * filter.setAttribbuteName("logType");
	 * filter.setOperator("EQ_CASE_SENSITIVE");
	 * filter.addValue("RESOURCE_SHIFT");
	 * 
	 * filter = new FilterDTO(); filterDTOs.add(filter);
	 * filter.setAttribbuteName("endTime"); filter.setOperator("IN");
	 * filter.addValue("");
	 * 
	 * FilterCriteria filtercriteria = new FilterCriteria();
	 * filtercriteria.setFilters(filterDTOs);
	 * 
	 * String payload =
	 * DocumentFactory.getQueryParamFromCriteria(filtercriteria, null, config);
	 * String resource =
	 * ResourceURLs.crewTimelog+"?query="+URLEncoder.encode(payload,"utf-8");
	 * JsonObject jsonResponse = APICalling.callGETAPI(config.getUrl()+resource,
	 * ""+config.getTenantId(), config.getToken()); JsonArray list
	 * =null; if(jsonResponse.containsKey("list")) list = (JsonArray)
	 * jsonResponse.get("list"); if(list.size() > 0){
	 * responseDTO.setResponseData("currentStatus", "Shift Started");
	 * 
	 * Calendar calendar = Calendar.getInstance(); Date today =
	 * calendar.getTime();
	 * 
	 * calendar.add(Calendar.DAY_OF_YEAR, 1); Date tomorrow =
	 * calendar.getTime();
	 * 
	 * String modifiedDateToday= new
	 * SimpleDateFormat(ISODate.ISO_DATE_ONLY_FORMAT).format(today); String
	 * modifiedDateTomorrow= new
	 * SimpleDateFormat(ISODate.ISO_DATE_ONLY_FORMAT).format(tomorrow);
	 * 
	 * String startDateToday = ISODate.getISODateFormat(98+"",
	 * modifiedDateToday+"T"+"00:00:00:000",
	 * ISODate.ISO_DATE_TIME_FORMAT_WITH_TIMEZONE); String endDateTomorrow =
	 * ISODate.getISODateFormat(98+"", modifiedDateTomorrow+"T"+"00:00:00:000",
	 * ISODate.ISO_DATE_TIME_FORMAT_WITH_TIMEZONE); filterDTOs = new
	 * ArrayList<FilterDTO>();
	 * 
	 * 
	 * filter = new FilterDTO(); filterDTOs.add(filter);
	 * filter.setAttribbuteName("lastUpdateDate"); filter.setOperator("GTE");
	 * filter.addValue(startDateToday);
	 * 
	 * filter = new FilterDTO(); filterDTOs.add(filter);
	 * filter.setAttribbuteName("lastUpdateDate"); filter.setOperator("LT");
	 * filter.addValue(endDateTomorrow);
	 * 
	 * filter = new FilterDTO(); filterDTOs.add(filter);
	 * filter.setAttribbuteName("logType"); filter.setOperator("IN");
	 * filter.addValue("CLOCK_TRAVEL"); filter.addValue("CLOCK_ACTIVITY");
	 * 
	 * filter = new FilterDTO(); filterDTOs.add(filter);
	 * filter.setAttribbuteName("endTime"); filter.setOperator("IN");
	 * filter.addValue("");
	 * 
	 * filter = new FilterDTO(); filterDTOs.add(filter);
	 * filter.setAttribbuteName("resourceId");
	 * filter.setOperator("EQ_CASE_SENSITIVE");
	 * filter.addValue(request.getParameters().get("resourceId"));
	 * 
	 * filtercriteria = new FilterCriteria();
	 * filtercriteria.setFilters(filterDTOs); payload =
	 * DocumentFactory.getQueryParamFromCriteria(filtercriteria, null, config);
	 * resource =
	 * ResourceURLs.crewTimelog+"?query="+URLEncoder.encode(payload,"utf-8");
	 * jsonResponse = APICalling.callGETAPI(config.getUrl()+resource,
	 * ""+config.getTenantId(), config.getToken());
	 * if(jsonResponse.containsKey("list")){ list = (JsonArray)
	 * jsonResponse.get("list"); WorkOrder currentWorkOrder = null;
	 * if(list.size() == 0){ responseDTO.setResponseData("currentStatus",
	 * "Shift Started"); responseDTO.setResponseData("workOrderNumber","NA");
	 * responseDTO.setResponseData("description", "NA");
	 * responseDTO.setResponseData("workOrderStatus","NA"); }else{ Map<String,
	 * String> wofilters = null; wofilters = new HashMap<String, String>();
	 * JsonObject woJson = (JsonObject) list.get(0); WorkOrderTimeLogDocument
	 * woTimeLog = (WorkOrderTimeLogDocument)
	 * DocumentFactory.createClassObjectFromJson(woJson,
	 * WorkOrderTimeLogDocument.class, config.getTenantId()+""); // String test
	 * = woTimeLog.getComments(); if(woTimeLog.travelToOffice != null &&
	 * woTimeLog.travelToOffice == OptionalEnum.Yes){
	 * responseDTO.setResponseData("currentStatus", "Travelling to Office");
	 * responseDTO.setResponseData("workOrderNumber","NA");
	 * responseDTO.setResponseData("description", "NA");
	 * responseDTO.setResponseData("workOrderStatus","NA"); } else{ Request
	 * woDetailsRequest = new Request();
	 * 
	 * wofilters.put("_id", woTimeLog.workOrderId);
	 * woDetailsRequest.setParameters(wofilters);
	 * 
	 * List<WorkOrder> workOrders =
	 * DataAccessFactory.instance().getWorkOrderDAO(
	 * ).getWorkOrders("taskDetails", woDetailsRequest, config);
	 * if(workOrders.size() > 0){ currentWorkOrder = workOrders.get(0);
	 * responseDTO.setResponseData("currentStatus", "Activity InProgress");
	 * responseDTO.setResponseData("description",
	 * (currentWorkOrder.getDescription() == null ||
	 * "".equals(currentWorkOrder.getDescription().trim())) ?
	 * currentWorkOrder.sourceWorkOrderType :
	 * currentWorkOrder.sourceWorkOrderType +
	 * " - "+currentWorkOrder.getDescription());
	 * responseDTO.setResponseData("workOrderNumber",
	 * currentWorkOrder.sourceWorkOrderId); }
	 * else{responseDTO.setResponseData("currentStatus", "Shift Started");
	 * responseDTO.setResponseData("workOrderNumber","NA");
	 * responseDTO.setResponseData("description", "NA");
	 * responseDTO.setResponseData("workOrderStatus","NA"); } } } } }else{
	 * responseDTO.setResponseData("currentStatus", "Shift not started");
	 * responseDTO.setResponseData("workOrderNumber","NA");
	 * responseDTO.setResponseData("description", "NA");
	 * responseDTO.setResponseData("workOrderStatus","NA"); } return response ;
	 * } catch (Exception e) { log.error(config.getTenantId()+"",
	 * "Exception occurred in getResourceTodaySummary" + e.getMessage());
	 * e.printStackTrace(); throw new
	 * ESCloudException("Exception occurred in getResourceTodaySummary" +
	 * e.getMessage()); }finally{ log.info(config.getTenantId()+"",
	 * "<< getResourceTodaySummary"); } }
	 */

	public IntegrationLayerResponse getCrewCompositionDetails(Request request, Config config) {
		return new IntegrationLayerResponse();
		/*
		 * log.info(config.getTenantId() + "", "<< getCrewCompositionDetails" +
		 * request.getParameters());
		 * 
		 * IntegrationLayerResponse response = new IntegrationLayerResponse();
		 * 
		 * Map<String,String> filters = request.getParameters();
		 * 
		 * if(filters.containsKey("orgName") && filters.get("orgName") != null){ String
		 * orgFilter = filters.remove("orgName");
		 * 
		 * if(orgFilter.length() > 0){ Map<String,String> orgFilters = new
		 * HashMap<String, String>(); orgFilters.put("orgName", orgFilter);
		 * List<OrganizationDocument> orgList = new
		 * OrganizationsImpl().getOrgs(orgFilters, config); //Map<String,
		 * OrganizationDocument> orgList = new OrganizationsImpl().getOrgs(config);
		 * Map<String, String> orgNameIdMap = new HashMap<String, String>();
		 * if(orgList!=null && orgList.size() > 0) { filters.put("orgId",
		 * orgList.get(0).id); }
		 * 
		 * } } //response = getFutureSchedulingForResource(filters, config);
		 * 
		 * String byResource = filters.remove("byResource"); if(byResource != null &&
		 * ("Resource").equalsIgnoreCase(byResource)) { filters.remove("crewName");
		 * response = getCrewComposition(filters, config); }
		 * 
		 * 
		 * Map<String, String> filters = new HashMap<String, String>(); Map<String,
		 * OrganizationDocument> orgList = new OrganizationsImpl().getOrgs(config); //
		 * Map<String, String> orgNameIdMap = new HashMap<String, String>(); Set<String>
		 * organizationDocument = orgList.keySet(); for (String orgid :
		 * organizationDocument) { filters.put("orgId", orgid); response =
		 * getCrewComposition(filters, config); }
		 * 
		 * return response;
		 */}

	/*@SuppressWarnings("unchecked")
	private IntegrationLayerResponse getCrewComposition(Map<String, String> filters, Config config) {
		String orgId = filters.get("orgId");
		log.info( "<< getCrewComposition");
		Integer numOfDays = 8;
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		List<Response> responseDTOs = new ArrayList<Response>();
		Response responseDTO = new Response();
		responseDTOs.add(responseDTO);
		response.setResponseList(responseDTOs);

		Map<String, CrewDocument> crews = new HashMap<String, CrewDocument>();
		Map<String, Map<String, List<String>>> crewResourcesForDate = new HashMap<String, Map<String, List<String>>>();
		Map<String, List<String>> crewResourcesMap = new HashMap<String, List<String>>();

		Map<String, List<String>> resCrewMap = new HashMap<String, List<String>>();

		Map<String, String> datesDayMap = new HashMap<String, String>();

		Set<String> resIds = new HashSet<String>();
		List<String> dates = new ArrayList<String>();

		String unassignedfromDate = null;

		String timeZone = null;

		Map<String, String> planOrgFilters = new HashMap<String, String>();
		planOrgFilters.put("orgId", orgId);

		Map<String, PlanOrganizationDocument> planOrgs = new WorkOrderDAOImpl().getPlanOrgDocuments(planOrgFilters, config);
		try {
			if (planOrgs != null && planOrgs.size() > 0) {// here starts

				if (planOrgs != null && planOrgs.get(orgId) != null) {
					PlanOrganizationDocument planOrg = planOrgs.get(orgId);
					timeZone = planOrg.timeZone;
				}
				// WorkOrderDAOImpl().getTimeZoneByOrgId(orgId, config);
				if (timeZone == null || timeZone.isEmpty()) {
					timeZone = ResourceURLs.defaultTimeZone;
				}

				FilterCriteria resourceFilter = new FilterCriteria();
				List<FilterDTO> filterDTOs = new ArrayList<FilterDTO>();
				FilterDTO filter = new FilterDTO();

				// Code to get crews of the org

				filter.setAttribbuteName("orgId");
				filter.setOperator("IN");
				filter.addValue(orgId);
				filterDTOs.add(filter);

				filter = new FilterDTO();
				filter.setAttribbuteName("active");
				filter.setOperator("EQ");
				filter.addValue(true);
				filterDTOs.add(filter);

				resourceFilter.setFilters(filterDTOs);
				FilterCriteria crewResFilter = new FilterCriteria();
				filterDTOs = new ArrayList<FilterDTO>();

				FilterDTO crewDTO = new FilterDTO();

				crewDTO.setAttribbuteName("crewId");
				crewDTO.setOperator("IN");

				String resource = ResourceURLs.crew;

				List<String> projection = new ArrayList<String>();
				projection.add("crewName");
				projection.add("orgId");
				projection.add("crewLeadId");
				projection.add("id");
				projection.add("singleMemberCrewFlag");

				String queryParam = DocumentFactory.getQueryParamFromCriteria(resourceFilter, null, config);

				if (queryParam != null && !queryParam.equals("")) {
					resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());
				if (output != null && output.containsKey("list")) {
					JsonArray list = (JsonArray) output.get("list");
					List<CrewDocument> crewDocs = (List<CrewDocument>) DocumentFactory.createListOfClassObjectFromJson(list, CrewDocument.class,
							config.getTenantId() + "");

					CrewDocument crew = null;
					for (CrewDocument crewDoc : crewDocs) {
						crew = crewDoc;
						crews.put(crew.id, crew);
					}

					Iterator<Map.Entry<String, CrewDocument>> entries = crews.entrySet().iterator();
					while (entries.hasNext()) {
						Map.Entry<String, CrewDocument> entry = entries.next();
						if (entry != null && entry.getValue() != null) {
							crewDTO.addValue(entry.getKey());

						}
					}

					// Get crew resource associations
					String crewAssignmentResource = ResourceURLs.crewAssignment;
					crewAssignmentResource = crewAssignmentResource.replace("#crew#", crew.id);

					Map<String, String> crewFilters = new HashMap<String, String>();
					crewFilters.put("assignmentType", "RESOURCE");

					String crjson = DocumentFactory.getQueryParamFromMap(crewFilters, null, config);

					if (crjson != null) {
						crewAssignmentResource = crewAssignmentResource + "?query=" + URLEncoder.encode(crjson, "utf-8");
					}

					JsonObject resOutput = APICalling.callGETAPI(config.getUrl() + crewAssignmentResource, "" + config.getTenantId(),
							config.getToken());
					List<String> resourceIds = new ArrayList<String>();
					if (resOutput.containsKey("resources")) {
						JsonArray planlist = (JsonArray) resOutput.get("resources");
						List<CrewAssignmentDocument> assignment = (List<CrewAssignmentDocument>) DocumentFactory.createListOfClassObjectFromJson(planlist, CrewAssignmentDocument.class,
								config.getTenantId() + "");
						for (CrewAssignmentDocument crewAssignment:assignment) {
							resourceIds.add(crewAssignment.assignmentId);
							resIds.add(crewAssignment.assignmentId);
							if (resCrewMap.containsKey(crewAssignment.assignmentId)) {
								List<String> assignedCrews = resCrewMap.get(crewAssignment.assignmentId);
								assignedCrews.add(crewAssignment.crewId);
								resCrewMap.put(crewAssignment.assignmentId, assignedCrews);
							} else {
								List<String> assignedCrews = new ArrayList<String>();
								assignedCrews.add(crewAssignment.crewId);
								resCrewMap.put(crewAssignment.assignmentId, assignedCrews);
							}
						}
					}
					crewResourcesMap.put(crew.id, resourceIds);

					crewResFilter.setFilters(filterDTOs);
					filterDTOs.add(crewDTO);

					FilterDTO dateDTO = new FilterDTO();
					dateDTO.setAttribbuteName("date");
					dateDTO.setOperator("IN");
					// Got Crew WOs Map
					Date currDate = new Date();
					for (int itr = 0; itr < numOfDays; itr++) {
						
						 * SimpleDateFormat inputDateFormat = new
						 * SimpleDateFormat(ISODate.DEFAULT_DATE_FORMAT);
						 * inputDateFormat
						 * .setTimeZone(TimeZone.getTimeZone(timeZone));
						 * 
						 * SimpleDateFormat dayFormat = new
						 * SimpleDateFormat("EEEE");
						 * dayFormat.setTimeZone(TimeZone
						 * .getTimeZone(timeZone));
						 * 
						 * SimpleDateFormat isodayFormat = new
						 * SimpleDateFormat(ISODate.ISODateFormat);
						 * isodayFormat.
						 * setTimeZone(TimeZone.getTimeZone(timeZone));
						 

						Date todayDate = DateUtils.resetTime(currDate, new TimeTemplate(0, 0, 0), timeZone);

						if (unassignedfromDate == null) {
							// unassignedfromDate =
							// isodayFormat.format(todayDate);
							unassignedfromDate = ISODate.toString(todayDate, ISODate.ISODateFormat);
						}
						// unassignedToDate = isodayFormat.format(todayDate);

						
						 * String inputDate = inputDateFormat.format(currDate);
						 * String day = dayFormat.format(currDate);
						 
						String inputDate = ISODate.toString(currDate, ISODate.DEFAULT_DATE_FORMAT);
						String day = ISODate.toString(currDate, "EEEE");

						dates.add(inputDate);
						datesDayMap.put(inputDate, day);
						dateDTO.addValue(inputDate);
						currDate = ISODate.addDays(currDate, 1, timeZone);

					}

					filterDTOs.add(dateDTO);
					// Get Crew Association
					String crResource = ResourceURLs.crewResAssoc;

					String json = DocumentFactory.getQueryParamFromCriteria(crewResFilter, null, config);

					if (json != null) {
						crResource = crResource + "?query=" + URLEncoder.encode(json, "utf-8");
					}

					// List<CrewResourceDTO> crewRes = new
					// ArrayList<CrewResourceDTO>();
					JsonObject planOutput = APICalling.callGETAPI(config.getUrl() + crResource, "" + config.getTenantId(),
							config.getToken());
					if (planOutput.containsKey("list")) {
						JsonArray planlist = (JsonArray) planOutput.get("list");
						List<CrewResourceDTO> cr = (List<CrewResourceDTO>) DocumentFactory.createListOfClassObjectFromJson(planlist, CrewResourceDTO.class,
								config.getTenantId() + "");
		log.info( "Number of tasks retrieved is " + planlist.size());

						for (CrewResourceDTO crewResourceDTO:cr) {
							if (crewResourceDTO.crewId != null && crewResourceDTO.resourceMap != null && crewResourceDTO.resourceMap.size() > 0 && crewResourceDTO.date != null) {
								List<String> resList = new ArrayList<String>();
								ArrayList<HashMap<String, String>> resources = crewResourceDTO.resourceMap;

								for (HashMap<String, String> resMap : resources) {
									if (resMap != null && resMap.containsKey("resId")) {
										resList.add(resMap.get("resId"));
										resIds.add(resMap.get("resId"));
									}

								}

								if (crewResourcesForDate.containsKey(crewResourceDTO.crewId)) {
									Map<String, List<String>> resourceMap = crewResourcesForDate.get(crewResourceDTO.crewId);
									resourceMap.put(crewResourceDTO.date, resList);
									crewResourcesForDate.put(crewResourceDTO.crewId, resourceMap);
								} else {
									Map<String, List<String>> resourceMap = new HashMap<String, List<String>>();
									resourceMap.put(crewResourceDTO.date, resList);
									crewResourcesForDate.put(crewResourceDTO.crewId, resourceMap);
								}
							}

						}
					}

					// Get Resources
					if (resIds != null && resIds.size() > 0) {
						String buf = null;
						for (String res : resIds) {
							if (buf == null || buf.isEmpty())
								buf = res;
							else
								buf = buf + ":`:" + res;
						}
						Map<String, String> resFilters = new HashMap<String, String>();
						resFilters.put("id", buf);
						// resourceDTOs = new
						// CrewDAOImpl().getResourcesMap(resFilters, config);
					}
					// Got Resources
					// Resource Tasks Explosion

				}// heres ends
			}// heres ends
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}*/

	@Override
	public IntegrationLayerResponse getCrewCalendarWorkTypes(Request request, Config config) {
		log.info( "<< getCrewCalendarWorkTypes4");
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
		try {
			String resource = "enums/WorkType";
			if (resource != null) {
				JsonObject enumObject = APICalling.callGETAPI(APIUrl + resource, tenantId, config.getToken());
				if (enumObject != null && enumObject.containsKey("list")) {
					JsonArray enumArray = (JsonArray) enumObject.get("list");
					if (enumArray != null) {
						Object[] enumValues = enumArray.toArray();
						Response responseDTO = null;
						List<Response> responseDTOs = new ArrayList<Response>();
						for (int iter = 0; iter < enumValues.length; iter++) {
							String str = enumValues[iter].toString().replaceAll("[\"]", "");
							if (str != null && !str.equalsIgnoreCase("WORK") && !str.equalsIgnoreCase("BREAK")) {
								responseDTO = new Response();
								responseDTO.setResponseData("value", str);
								responseDTOs.add(responseDTO);
							}
						}
						response.setResponseList(responseDTOs);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		log.error( "Exception occurred while getting the getCrewCalendarWorkTypes: " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getCrewCalendarWorkTypes");
		}
		return response;
	}

	@Override
	public IntegrationLayerResponse getActiveCrowesForWO(Request request, Config config) throws ESCloudException {

		request.setParameter("Status", "Active");
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		response.setResponseList(parseForCrews(getCrewDTOs(request, config), "" + config.getTenantId()));
		return response;
	}

	@SuppressWarnings("unchecked")
	public List<CrewDocument> getCrewsByName(Request request, Config config) {
		List<CrewDocument> crews = new ArrayList<CrewDocument>();
		log.info( ">> getCrews : " + request.getParameters());
		try {
			String resource = ResourceURLs.crew;
			if (resource != null) {
				List<String> projection = new ArrayList<String>();
				FilterCriteria filterCriteria = new FilterCriteria();
				Map<String, String> filters = request.getParameters();
				projection.add("crewName");
				projection.add("orgId");
				projection.add("_id");
				FilterDTO filter = null;
				if (filters.containsKey("crewName")) {
					filter = new FilterDTO();
					filter.setAttribbuteName("crewName");
					filter.setOperator("EQ_PATTERN");
					filter.addValue(filters.get("crewName"));
					filterCriteria.addFilter(filter);
				}

				// code added to check whether the loggedInUser is
				// ServiceProvider or SelfPerformed

				// code added to check whether the loggedInUser is
				// ServiceProvider or SelfPerformed

				String queryParam = DocumentFactory.getQueryParamFromCriteria(filterCriteria, null, projection, config);
				if (queryParam != null && !queryParam.equals("")) {
					resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}
				JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());
				if (output != null && output.containsKey("list")) {
					JsonArray list = (JsonArray) output.get("list");
					crews = (List<CrewDocument>) DocumentFactory.createListOfClassObjectFromJson(list, CrewDocument.class, config.getTenantId() + "");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		log.error(
					"Exception occurred while getting the getCrews : -" + config.getUserName() + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the getCrews");
		}
		log.info( "<< getCrews");
		return crews;
	}

	@SuppressWarnings("unchecked")
	public List<CrewDocument> fetchCrewDetails(Map<String, String> filters, Config config) {
		log.info( ">> fetchCrewDetails:::::::::filters:" + filters);
		String crewResource = ResourceURLs.crew;
		List<CrewDocument> crewDocList = new ArrayList<CrewDocument>();
		List<CrewDocument> activeCrewList = new ArrayList<CrewDocument>();
		if (crewResource != null) {
			List<String> projection = new ArrayList<String>();
			projection.add("id");
			projection.add("crewName");
			projection.add("crewLeadId");
			projection.add("orgId");
			projection.add("crewCategory");
			String queryParam = DocumentFactory.getQueryParamFromMap(filters, null, projection, config);
			if (queryParam != null && !queryParam.equals("")) {
				try {
					crewResource = crewResource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				} catch (UnsupportedEncodingException e) {
		log.error( "Exception occurred on encoding query param :" + e.getMessage());
				}
			}
		log.info( ">> fetching crews for organization: ");
			JsonObject crewOutput = APICalling.callGETAPI(config.getUrl() + crewResource, config.getTenantId() + "", config.getToken());
			if (crewOutput != null && crewOutput.containsKey("list")) {
				JsonArray list = (JsonArray) crewOutput.get("list");
				crewDocList = (List<CrewDocument>) DocumentFactory.createListOfClassObjectFromJson(list, CrewDocument.class, config.getTenantId()
						+ "");
			}
			if(crewDocList!=null && crewDocList.size()>0) {
				for(CrewDocument crew:crewDocList) {
					if(crew.active == Boolean.TRUE) {
						activeCrewList.add(crew);
					}
				}
			}

		}
		log.info( "<< fetchCrewDetails");
		return activeCrewList;
	}

	@SuppressWarnings("unchecked")
	public List<CrewAssignmentDocument> fetchCrewResourceAssignments(Map<String, String> filters, Config config) {
		log.info( ">> fetchCrewResourceAssignments:::::::::filters:" + filters);
		String crewAssignmentResource = ResourceURLs.crewAssignmentBulk;
		List<CrewAssignmentDocument> crewAssignments = new ArrayList<CrewAssignmentDocument>();
		if (crewAssignmentResource != null) {

			filters.put("assignmentType", "RESOURCE");
			List<String> projection = new ArrayList<String>();
			projection.add("crewId");
			projection.add("assignmentId");

			String queryParam = DocumentFactory.getQueryParamFromMap(filters, null, projection, config);
			if (queryParam != null && !queryParam.equals("")) {
				try {
					crewAssignmentResource = crewAssignmentResource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				} catch (UnsupportedEncodingException e) {
		log.error( "Exception occurred on encoding query param :" + e.getMessage());
				}
			}

			JsonObject crewOutput = APICalling.callGETAPI(config.getUrl() + crewAssignmentResource, config.getTenantId() + "",
					config.getToken());
			if (crewOutput != null && crewOutput.containsKey("list")) {
				JsonArray list = (JsonArray) crewOutput.get("list");
				crewAssignments = (List<CrewAssignmentDocument>) DocumentFactory.createListOfClassObjectFromJson(list, CrewAssignmentDocument.class,
						config.getTenantId() + "");
			}
		}
		log.info( "<< fetchCrewResourceAssignments");
		return crewAssignments;
	}

	@SuppressWarnings("unchecked")
	public Map<String, String> fetchCrewsAssignResourcesName(List<CrewAssignmentDocument> crewAssignments, Config config,
			Map<String, JSONObject> crewDetails) {
		log.info( ">> fetchCrewsAssignResourcesName:::::::::");
		String personResource = ResourceURLs.resource;
		Map<String, String> resourceNames = new HashMap<String, String>();
		if (personResource != null) {
			List<String> resourceIds = new ArrayList<>();
			FilterCriteria filterCriteria = new FilterCriteria();
			FilterDTO crewFilter = new FilterDTO();
			crewFilter.setAttribbuteName("id");
			crewFilter.setOperator("IN");
			for (CrewAssignmentDocument assDoc : crewAssignments) {
				if (!resourceIds.contains(assDoc.assignmentId)) {
					crewFilter.addValue(assDoc.assignmentId);
					resourceIds.add(assDoc.assignmentId);
				}
			}
			for (Map.Entry<String, JSONObject> assDoc : crewDetails.entrySet()) {
				if (assDoc.getValue().get("crewLeadId") != null && !resourceIds.contains(assDoc.getValue().get("crewLeadId").toString())) {
					crewFilter.addValue(assDoc.getValue().get("crewLeadId"));
					resourceIds.add(assDoc.getValue().get("crewLeadId").toString());
				}
			}
			filterCriteria.addFilter(crewFilter);
			List<String> resourcePersonProjection = new ArrayList<String>();
			resourcePersonProjection.add("id");
			resourcePersonProjection.add("userName");
			String payload = DocumentFactory.getQueryParamFromCriteria(filterCriteria, null, resourcePersonProjection, config);
			try {
				personResource = personResource + "?query=" + URLEncoder.encode(payload, "utf-8");
			} catch (UnsupportedEncodingException e) {
		log.error( "Exception occurred on encoding query param :" + e.getMessage());
			}
			JsonObject personOuput = APICalling.callGETAPI(config.getUrl() + personResource, config.getTenantId() + "", config.getToken());
			List<ResourcePersonDocument> resourceNameList = new ArrayList<ResourcePersonDocument>();
			if (personOuput != null && personOuput.containsKey("list")) {
				JsonArray list = (JsonArray) personOuput.get("list");
				resourceNameList = (List<ResourcePersonDocument>) DocumentFactory.createListOfClassObjectFromJson(list, ResourcePersonDocument.class,
						config.getTenantId() + "");
			}
			if (resourceNameList != null && resourceNameList.size() > 0) {
				for (ResourcePersonDocument resourceDoc : resourceNameList) {
					resourceNames.put(resourceDoc.id, resourceDoc.userName);
				}
			}
		}
		log.info( "<< fetchCrewsAssignResourcesName");
		return resourceNames;
	}

	@SuppressWarnings("unchecked")
	public List<CrewStatusDocument> getSummaryForCrewForSupervisorDashboard(List<String> crewIds, Config config) {
		List<CrewStatusDocument> crewStatus = new ArrayList<CrewStatusDocument>();
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
		try {
			JsonArray list = null;
			String crewSummaryResource = ResourceURLs.crewsSummaryForSupervisorDashboard;
			if (crewSummaryResource != null) {
				String resource = APIUrl + crewSummaryResource;
				
				FilterCriteria filterCriteria = new FilterCriteria();
				FilterDTO filter = new FilterDTO();
				filter.setAttribbuteName("id");
				filter.setOperator("IN");
				for (String val : crewIds) {
					filter.addValue(val);
				}
				filterCriteria.addFilter(filter);
				
				String queryParam = DocumentFactory.getQueryParamFromCriteriaForPostRequest(filterCriteria, null, null, config);
				
		log.info( "Query:  "+queryParam);
				JsonObject output = APICalling.callPOSTOrPUTAPI(resource, queryParam, "" + config.getTenantId(),
						"POST", config.getToken());
				JsonObject outputObj = (JsonObject) output.get("output");
				
				if (outputObj != null) {
					if (outputObj.containsKey("list")) {
						list = outputObj.getJsonArray("list");
						if (list!=null && list.size() > 0) {
							crewStatus = (List<CrewStatusDocument>) DocumentFactory.createListOfClassObjectFromJson(list, CrewStatusDocument.class, tenantId);
						}
					}
				} else {
		log.error( "getSummaryForCrew : No results found for the given search criteria - crewIds :" + crewIds);
				}
			}
		} catch (Exception e) {
		log.error( "Exception occurred in getSummaryForCrew" + e.getMessage());
			e.printStackTrace();
			throw new ESCloudException("Exception occurred in getSummaryForCrew" + e.getMessage());
		}
		return crewStatus;
	}
	
	public CrewDocument getCrewDetailsUsingResourceId(String resourceId, Config config) throws ESCloudException {

		log.info( ">> getCrewDetailsUsingResourceId");
		CrewDocument crewDoc = null;
		try {

			String resource = ResourceURLs.crew;
			String queryParam = "";

			Map<String, String> filters = new HashMap<String, String>();
			filters.put("assignedResourceId", resourceId);
			queryParam = DocumentFactory.getQueryParamFromMap(filters, null, config);
			if (queryParam != null && !queryParam.equals("")) {
				resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
			}
			JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "",
					config.getToken());

			JsonArray list = (JsonArray) output.get("list");
			JsonObject resourceJson = null;
			if (list != null && list.size() > 0) {
				resourceJson = (JsonObject) list.get(0);
				crewDoc = (CrewDocument) DocumentFactory.createClassObjectFromJson(resourceJson, CrewDocument.class,
						config.getTenantId() + "");
			}

		} catch (Exception e) {
		log.error(
					"Exception occurred while getting the CrewDetails: -" + resourceId + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the CrewDetails");
		}
		log.info( "<< getCrewDetailsUsingResourceId");
		return crewDoc;
	}
}
/*
 * public List<Response> parseCrewETA(List<CrewHeartBeatDocument>
 * crewHeartBeats, Config config){
 * 
 * 
 * 
 * List<Response> responseDTOs = new ArrayList<Response>(); Response responseDTO
 * = new Response(); //String crewId =
 * getResourceDetailsForESUsername(config).crewId; String appendedString = null
 * ; if(crewHeartBeats !=null){ for (CrewHeartBeatDocument crewHeartBeat :
 * crewHeartBeats) {
 * 
 * if(crewHeartBeat != null && crewHeartBeat.crewLocation != null &&
 * crewHeartBeat.crewLocation.latitude != null &&
 * crewHeartBeat.crewLocation.longitude != null){
 * 
 * String lat = crewHeartBeat.crewLocation.latitude + ""; String longitude =
 * crewHeartBeat.crewLocation.longitude + ""; String latAndLong = lat + ","
 * +longitude ; if(appendedString == null ){
 * 
 * appendedString = latAndLong; } else{
 * 
 * appendedString = appendedString + ":':" + latAndLong ; } } }
 * responseDTO.setResponseData("sourceLocation",appendedString);
 * 
 * //responseDTO.setResponseData("crewId",crewId);
 * responseDTOs.add(responseDTO);
 * 
 * }
 * 
 * return responseDTOs; }
 * 
 * 
 * }
 */

