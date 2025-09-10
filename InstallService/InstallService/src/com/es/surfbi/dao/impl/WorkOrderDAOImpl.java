package com.es.surfbi.dao.impl;

import com.es.surfbi.documents.WorkOrderDocument;
import com.es.surfbi.util.APICalling;
import com.es.surfbi.util.DocumentFactory;
import com.es.surfbi.util.ESCloudException;
import com.es.surfbi.util.FSMAPIHelper;
import com.es.surfbi.util.Messages;
import com.es.surfbi.util.ResourceURLs;
import com.fcs.surfbi.generic.ws.client.dto.Config;
import com.fcs.surfbi.generic.ws.client.dto.IntegrationLayerResponse;
import com.fcs.surfbi.generic.ws.client.dto.Request;
import com.fcs.surfbi.generic.ws.client.dto.Response;
import com.surfbi.dto.TenantDTO;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.json.JsonObject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WorkOrderDAOImpl {
	private static final Logger log = LoggerFactory.getLogger(WorkOrderDAOImpl.class);

	public IntegrationLayerResponse cancelWorkOrder(Request request, Config config) throws ESCloudException {

		IntegrationLayerResponse response = null;
		try {
			log.info("Params for cancelWorkOrder : " + request.getParameters());

			Map<String, String> cancelParams = new HashMap<String, String>();
			String cancelReasons = "";

			if (request.getParameters() != null && request.getParameters().containsKey("workOrderId")
					&& request.getParameters().get("workOrderId") != null) {
				cancelParams.put("workOrderId", request.getParameters().get("workOrderId"));
			} else {

				log.error("Work Order Id is missing. Hence unable to cancelthe work order");
				Response responseDTO = new Response();
				responseDTO.setStatusCode(1);
				responseDTO.setStatusMsg(Messages.getProperty("KG018", "Workorder", "", ""));

				List<Response> responseDTOList = new ArrayList<Response>();
				responseDTOList.add(responseDTO);
				response = new IntegrationLayerResponse();
				response.setResponseList(responseDTOList);

			}

			if (request.getParameters() != null && request.getParameters().containsKey("cancelledReason")
					&& request.getParameters().get("cancelledReason") != null) {
				cancelReasons = request.getParameters().get("cancelledReason");
			}

			cancelParams.put("transactionType", "CANCELLATION");
			cancelParams.put("remarks", "Cancelled from Child Wos tab");
			cancelParams.put("cancellationReasons", cancelReasons);

			String paramsPayload = DocumentFactory.getInputPayloadFromMapDirectly(cancelParams, config, "POST");
			log.info("paramsPayload for posting : " + paramsPayload);
			System.out.println("paramsPayload for posting : =============" + paramsPayload);
			System.out.println("config.getUrl() : =============" + config.getUrl());
			JsonObject jsonResponse = APICalling.callPOSTOrPUTAPI(config.getUrl() + ResourceURLs.workorderTransaction,
					paramsPayload, "" + config.getTenantId(), "POST", config.getToken());
			log.info("jsonResponse after posting : " + jsonResponse);
			
			System.out.println("jsonResponse after posting :: =============" + jsonResponse);

			response = DocumentFactory.parseResponseForPostRequests(jsonResponse, "" + config.getTenantId());

			if (response != null && response.getResponseList() != null) {
				Response responseDTO = response.getResponseList().get(0);

				log.info("Status Code : " + responseDTO.getStatusCode() + " Message : " + responseDTO.getStatusMsg());

				if (responseDTO.getStatusCode() == 0) {
					responseDTO.setStatusMsg(Messages.getProperty("KG017", "Workorder", "successfully", ""));
				} else if (responseDTO.getStatusMsg() != null
						&& ResourceURLs.INTERNAL_SERVER_ERROR.equalsIgnoreCase(responseDTO.getStatusMsg())) {
					responseDTO.setStatusMsg(Messages.getProperty("KG018", "Workorder", "", ""));
				}
			} else {

				Response responseDTO = new Response();
				responseDTO.setStatusCode(1);
				responseDTO.setStatusMsg(Messages.getProperty("KG018", "Workorder", "", ""));

				List<Response> responseDTOList = new ArrayList<Response>();
				responseDTOList.add(responseDTO);

				response.setResponseList(responseDTOList);

			}

		} catch (Exception e) {
			log.error("Error in cancelling work order" + e.getMessage());
			e.printStackTrace();
		}
		return response;
	}

	public WorkOrderDocument getWorkOrder(String id, Config config) throws ESCloudException {
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
		log.info(">> getWorkOrder");
		WorkOrderDocument workOrder = null;
		try {
			String workOrderResource = ResourceURLs.workorder;
			if (workOrderResource != null) {
				workOrderResource = workOrderResource + "/" + id;
				JsonObject workOrderOuput = APICalling.callGETAPI(APIUrl + workOrderResource, tenantId,
						config.getToken());
				workOrder = (WorkOrderDocument) DocumentFactory.createClassObjectFromJson(workOrderOuput,
						WorkOrderDocument.class, tenantId);
			}
		} catch (Exception e) {
			log.error("Exception occurred while getting the WorkOrder: -" + id + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the WorkOrder");
		}
		log.info("<< getWorkOrder");
		return workOrder;
	}
	
	/*public TenantDTO getTenant(String id, Config config) throws ESCloudException {
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
		
		log.info(">> getTenant");
		TenantDTO tenantDTO = null;
		try {
			String resource = ResourceURLs.tenant;
			if (resource != null) {
				resource = resource + "/" + id;
				JsonObject tenantOutPut = APICalling.callGETAPI(APIUrl + resource, tenantId,
						config.getToken());
				tenantDTO = (TenantDTO) DocumentFactory.createClassObjectFromJson(tenantOutPut,
						TenantDTO.class, tenantId);
			}
		} catch (Exception e) {
			log.error("Exception occurred while getting the Tenant: -" + id + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the Tenant");
		}
		log.info("<< getTenant");
		return tenantDTO;
	}*/

	public String updateIDIInstallDateAndTime(String referenceNumber, String sourceWorkOrderType, String installDate,
			String installTime, Config config) {
		log.info(">>updateIDIInstallDateAndTime-CostGuard-Outbound from One time URL:" + referenceNumber);
		Integer refWONumber = null;
		try {
			if (referenceNumber != null && !referenceNumber.isEmpty()) {
				refWONumber = Integer.parseInt(referenceNumber);
			}
		} catch (NumberFormatException e1) {
			log.error("Reference number is null/invalid for posting install date and time to CostGuard", e1);
			e1.printStackTrace();
		}

		String finalSuccessMsg = "";
		int woCGStatus = 0;

		// String SuccessMsgForExtInfoDrop = "";
		String errorDescription = "";
		String errorMsg = "";
		String woTitle = "";
		finalSuccessMsg = "Nomsg";
		String auditLogId = "";
		String serverEnvURL = "";
		String costGuardInstallDatetTimeResource = ResourceURLs.costGuardInstallDatetTime;
		if (refWONumber != null) {
			try {
				serverEnvURL = config.getAttribute1().replace("ESCloud/", ""); // "https://cuatmobile.kloudgin.com/"
				Map<String, Object> installDateTimeMap = new HashMap<>();
				installDateTimeMap.put("refWONumber", refWONumber);
				installDateTimeMap.put("installDate", installDate);
				installDateTimeMap.put("installTime", installTime);
				String queryParam = new BsCrewTaskDAOImpl().constructQueryParam(installDateTimeMap);

				String successMsgForExtInfoInstallDateAndTime = APICalling.callCostGuardPOSTAPI(
						serverEnvURL + costGuardInstallDatetTimeResource + "?" + queryParam,
						config.getTenantId().toString(), "POST");
				log.info("Install Date and Time-status:" + successMsgForExtInfoInstallDateAndTime);
				// String SuccessMsgForExtInfoInstallDateAndTime =
				// ModifyDropWOInCg.UpdateExtendedDataForInstallScheduleTask(refWONumber,
				// installDate, installTime);

				if (successMsgForExtInfoInstallDateAndTime.equalsIgnoreCase("Updated")) {

					errorDescription = "Update Extended data for task 'Add Install Date and Time' for respective Drop WorkOrder and data sent to IDI CG";
					errorMsg = "Successfully Updated WorkFlow in IDI CG";
					woTitle = "Install Date and Time"; // DO NOT change the
														// title, should be
														// match exactly with
														// the workflow nodes in
														// IDI costguard
					String payload = DocumentFactory.getInputPayloadFromMap(installDateTimeMap, config, "POST");
					new CostguardDAOImpl().insertIntoStaging("WorkOrder - " + sourceWorkOrderType,
							String.valueOf(refWONumber), errorMsg, errorDescription, payload, config);

					log.info(">> IDICG processing payload:" + payload);
					auditLogId = new FSMAPIHelper().callAuditLogService(
							serverEnvURL + costGuardInstallDatetTimeResource, payload, "Workorder", null, "POST",
							"Workorder - POST - Outbound - " + woTitle, "KloudGin-IDI-CostGuard", 1, null, null,
							"Success", config);

				} else {
					errorDescription = "Update Extended data for task 'InstallDateAndTime' failed due to '"
							+ successMsgForExtInfoInstallDateAndTime
							+ "', so no data sent to IDI CG.Please contact admin for more details";
					errorMsg = "Error occurred while updating WorkFlow in IDI CG";
					// new ModifyDropWOInCg().insertIntoStaging("WorkOrder",
					// String.valueOf(refWONumber), errorMsg, errorDescription);
					String onetimePayload = DocumentFactory.getInputPayloadFromMap(installDateTimeMap, config, "POST");
					new CostguardDAOImpl().insertIntoStaging("WorkOrder - " + sourceWorkOrderType,
							String.valueOf(refWONumber), errorMsg, errorDescription, onetimePayload, config);

					log.info(">> IDICG processing payload:" + onetimePayload);
					auditLogId = new FSMAPIHelper().callAuditLogService(
							serverEnvURL + costGuardInstallDatetTimeResource, onetimePayload, "Workorder", null, "POST",
							"Workorder - POST - Outbound - " + woTitle, "KloudGin-IDI-CostGuard", 1, null, null,
							"Error", config);
					new FSMAPIHelper().callErrorLogService(onetimePayload, "POST", errorMsg + " - " + errorDescription,
							auditLogId, "Workorder", "Workorder - POST - Outbound - " + woTitle, null, null,
							"KloudGin-IDI-CostGuard", config);
				}

			} catch (Exception e) {
				e.printStackTrace();
				log.error("Exception occurred while posting Install Date and time back to IDI", e);
				Map<String, Object> installDateTimeMap = new HashMap<>();
				installDateTimeMap.put("refWONumber", refWONumber);
				installDateTimeMap.put("installDate", installDate);
				installDateTimeMap.put("installTime", installTime);
				errorDescription = "Update Extended data for task 'InstallDateAndTime' failed due to '" + e.getMessage()
						+ "', so no data sent to IDI CG.Please contact admin for more details";
				errorMsg = "Error occurred while updating WorkFlow in IDI CG";
				String onetimePayload = DocumentFactory.getInputPayloadFromMap(installDateTimeMap, config, "POST");

				new CostguardDAOImpl().insertIntoStaging("WorkOrder - " + sourceWorkOrderType,
						String.valueOf(refWONumber), errorMsg, errorDescription, onetimePayload, config);

				log.info(">> IDICG processing payload:" + onetimePayload);
				auditLogId = new FSMAPIHelper().callAuditLogService(serverEnvURL + costGuardInstallDatetTimeResource,
						onetimePayload, "Workorder", null, "POST", "Workorder - POST - Outbound - " + woTitle,
						"KloudGin-IDI-CostGuard", 1, null, null, "Error", config);
				new FSMAPIHelper().callErrorLogService(onetimePayload, "POST", errorMsg + " - " + errorDescription,
						auditLogId, "Workorder", "Workorder - POST - Outbound - " + woTitle, null, null,
						"KloudGin-IDI-CostGuard", config);

				throw new ESCloudException("Exception occurred while posting Install Date and time back to IDI");
			} finally {
				log.info("<< getIResourceUsage");
			}
		} else {
			log.error("Reference number is null for posting install date and time to CostGuard");
		}

		log.info("<<updateIDIInstallDateAndTime:");
		return finalSuccessMsg;
	}
}
