package com.es.surfbi.dao;

import java.util.List;
import java.util.Map;

import javax.json.JsonArray;

import com.es.surfbi.documents.CrewDocument;
import com.es.surfbi.documents.CrewStatusDocument;
import com.es.surfbi.documents.ResourcePersonDocument;
import com.es.surfbi.documents.UserDocument;
import com.es.surfbi.util.ESCloudException;
import com.fcs.surfbi.generic.ws.client.dto.Config;
import com.fcs.surfbi.generic.ws.client.dto.IntegrationLayerResponse;
import com.fcs.surfbi.generic.ws.client.dto.Request;
import com.fcs.surfbi.generic.ws.client.dto.Response;

public interface ICrewDAO {

	public String getVehicleIdsForCrew(String crewId, Config config) throws ESCloudException;
	
	public IntegrationLayerResponse getAssignedCrews(Request request, Config config) throws ESCloudException;

	public IntegrationLayerResponse getSupervisors(Request request, Config config) throws ESCloudException;
	
	public List<String> getResourceIdsForCrew(String crewId, Config config) throws ESCloudException;

	public Response updateHeartBeatInfo(String crewId, Config config, String latitude, String longitude, String APIUrl) throws ESCloudException;

	public ResourcePersonDocument getResourceDetailsForESUsername(Config config) throws ESCloudException;

	//public IntegrationLayerResponse getTodaySummary(Request request,Config config) throws ESCloudException;

	public IntegrationLayerResponse updateHeartBeatInfo(Request request, Config config) throws ESCloudException;

	public CrewStatusDocument getSummaryForCrew(String crewId, Config config) throws ESCloudException;

	public IntegrationLayerResponse postOrPutCrewTimeLog(Map<String, String> filters, Config config, String requestMethod, String APIUrl);

	public JsonArray getCrewTimeLogRecords(Map<String, String> filters,  Map<String, String> sortBy, Config config) throws ESCloudException;
	public ResourcePersonDocument getCrewResourceAssociationDetailsForESUsername(Config config)throws ESCloudException;
	
	// public Response updateHeartBeatInfo(Config config, String latitude, String longitude) throws ESCloudException;
	public String getVehicleAssignmentsForCrew(String crewId, Config config)
			throws ESCloudException;
	
	public void setCurrentLatAndLong(Request request) throws ESCloudException;
	
	public List<String> getResourceAssignmentsForCrew(String crewId, Config config)
			throws ESCloudException;

	public CrewDocument getCrewDetails(String crewId, Config config)
			throws ESCloudException;
	public String getCrewsCurrentVehicle(String crewId, Config config) throws ESCloudException ;
	
	public IntegrationLayerResponse getCrews(Request request, Config config) throws ESCloudException;
	public IntegrationLayerResponse getActiveCrews(Request request, Config config) throws ESCloudException;
	public IntegrationLayerResponse getOnlyCrewNames(Request request, Config config) throws ESCloudException;
	
	public List<CrewDocument> getCrewDTOs(Request request, Config config);
	
	public IntegrationLayerResponse getCrewHeatBeat(Request request, Config config)throws ESCloudException;
	
	public IntegrationLayerResponse getCrewETA(Request request, Config config)throws ESCloudException;
	public IntegrationLayerResponse getResources(Request request, Config config)throws ESCloudException;
	public IntegrationLayerResponse getActiveResources(Request request, Config config)throws ESCloudException;
	public IntegrationLayerResponse getCrewTimeCards(Request request, Config config) throws ESCloudException;

	//public IntegrationLayerResponse getCrewComposition(Request request, Config config);

	//public IntegrationLayerResponse modifyCrewComposition(Request request, Config config);

	public IntegrationLayerResponse getCrewResourceDetails(Request request, Config config)throws ESCloudException;

	public IntegrationLayerResponse createCrewResource(Request request, Config config)throws ESCloudException;

	public IntegrationLayerResponse editCrewResource(Request request, Config config)throws ESCloudException;

	public IntegrationLayerResponse getCrewNames(Request request, Config config)throws ESCloudException;

//	public IntegrationLayerResponse getCrewAssignedResources(Request request,
//			Config config);


	public List<ResourcePersonDocument> getResourceDTOs(Request request, Config config, boolean onlyActive);

	public IntegrationLayerResponse assignCrewLead(Request request,
			Config config);

	public IntegrationLayerResponse getSalesReps(Request request, Config config);

	public IntegrationLayerResponse getCELReps(Request request, Config config);

	//public IntegrationLayerResponse getResourceTodaySummary(Request request, Config config);

	public CrewStatusDocument getSummaryForCrewForSupervisorDashboard(String crewId, Config config) throws ESCloudException;

	public IntegrationLayerResponse getCrewCompositionDetails(Request request, Config config);

	public ResourcePersonDocument getResourceDetails(String resourceId, Config config);
	
	public IntegrationLayerResponse getCrewCalendarWorkTypes(Request request, Config config);

	public IntegrationLayerResponse getCustomerLeads(Request request, Config config) throws ESCloudException;
	public IntegrationLayerResponse getDirectorOfOperations(Request request, Config config) throws ESCloudException;
	public IntegrationLayerResponse getActiveCrowesForWO(Request request, Config config) throws ESCloudException;
	public IntegrationLayerResponse getSitePerformanceOwners(Request request, Config config) throws ESCloudException;
	public IntegrationLayerResponse getRegionalOwners(Request request, Config config) throws ESCloudException;
	
	public List<UserDocument> getUsers(Request request, Config config, boolean b);

	public Response updateHeartBeatInfo(Config config, String latitude, String longitude, String APIUrl)
			throws ESCloudException;
	public IntegrationLayerResponse addAdditonalTimeRequired(Request request, Config config);

}
