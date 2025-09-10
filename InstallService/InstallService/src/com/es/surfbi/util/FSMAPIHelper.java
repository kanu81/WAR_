package com.es.surfbi.util;

import java.net.URLEncoder;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.json.JsonArray;
import javax.json.JsonObject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fcs.surfbi.generic.ws.client.dto.Config;

/*import com.kloudgin.api.common.documents.AuditLogDocument;
import com.kloudgin.api.common.documents.BaseDocument;
import com.kloudgin.api.common.documents.ErrorLogDocument;
import com.kloudgin.api.common.entities.APIResponseDTO;
import com.kloudgin.api.common.entities.QueryCriteria;
import com.kloudgin.api.common.entities.TransactionCriteria;
import com.kloudgin.api.common.enums.AuditLogStatusType;
import com.kloudgin.api.dao.DataAccessFactory;
import com.kloudgin.api.init.DocumentFactory;*/
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


//import com.kg.fsm.dao.DataAccessFactory;


public class FSMAPIHelper {
private static final Logger	log	= LoggerFactory.getLogger(FSMAPIHelper.class);

	/*
	 * apiURL        - should be like https://<hostname>:<port>/<applicationname>/
	 * baseDoc       - pass the Object of the current entity that we are querying for
	 * queryCriteria - Set the required filters, sort conditions, skip, limit
	 */
	
	
	public String callAuditLogService(String url, String payload, String documentClass, String xmlPayLoad,
			String requestType, String description, String sourceSystem, int retrycount, String batchProcessRunLogId,
			String batchProcessId, String status, Config config) {
log.info( ">>callAuditLogService : ");
		long startTime = System.currentTimeMillis();
		String auditLogId = "";

		try {

			Map<String, Object> paramsMap = new HashMap<>();
			paramsMap.put("content", payload);
			paramsMap.put("requestType", requestType);
			paramsMap.put("status", "Pending");
			paramsMap.put("xmlContent", xmlPayLoad);
			paramsMap.put("url", url);
			paramsMap.put("description", description);
			paramsMap.put("sourceSystem", sourceSystem);

			paramsMap.put("total", "1");
			paramsMap.put("documentClass", documentClass);
			paramsMap.put("createdBy", "CGOutBound");
			paramsMap.put("retryCount", retrycount);
			paramsMap.put("batchProcessId", batchProcessId);
			paramsMap.put("batchProcessRunLogId", batchProcessRunLogId);

			String dateFrmt = "yyyy-MM-dd'T'HH:mm:ss SSS Z";
			DateFormat dateFormat = new SimpleDateFormat(dateFrmt);
			Date date = new Date();
			String dttm = dateFormat.format(date);
			//		auditLog.transactionDate = dttm;
			paramsMap.put("transactionDate", dttm);

			String receivingResource = ResourceURLs.auditlog;
			if (receivingResource != null) {

log.info( ">> Params for create AuditLog : " + paramsMap);

				String paramsPayload = DocumentFactory.getInputPayloadFromMap(paramsMap, config, "POST");
log.info( "paramsPayload for posting : " + paramsPayload);

				JsonObject jsonResponse = APICalling.callPOSTOrPUTAPI(config.getUrl() + receivingResource,
						paramsPayload, "" + config.getTenantId(), "POST", config.getToken());
log.info( "jsonResponse after posting : " + jsonResponse);

				auditLogId = DocumentFactory.parseJSONForGeneratedId(jsonResponse, "create", "" + config.getTenantId());

			}
		} catch (Exception e) {
log.error( "Exception occurred while creating the Audit log :",e);
//			throw new ESCloudException("Exception occurred while creating the AuditLog");
		}

		long endTime = System.currentTimeMillis();
log.info(
				"Time take to process to create Audit Log : " + (endTime - startTime));
		return auditLogId;
	}
	
	public String callErrorLogService(String payload, String requestType, String errorContent, String auditLogId,
			String documentClass,String description, String batchProcessRunLogId, String  batchProcessId, String sourceSystem, Config config)
	{
log.info(">>callErrorLogService");
		long startTime = System.currentTimeMillis();
		String errorLogId = "";
		
		try {
			Map<String, Object> paramsMap = new HashMap<>();
			paramsMap.put("auditLogId", auditLogId);
			paramsMap.put("requestType", requestType);
			paramsMap.put("documentClass", documentClass);
			paramsMap.put("errorMessage", errorContent);
			paramsMap.put("input", payload);
			paramsMap.put("orgId", "1");
			paramsMap.put("description", description);
			paramsMap.put("sourceSystem", sourceSystem);

			//		paramsMap.put("createdBy", "CGOutBound");
			paramsMap.put("batchProcessId", batchProcessId);
			paramsMap.put("batchProcessRunLogId", batchProcessRunLogId);

			String dateFrmt = "yyyy-MM-dd'T'HH:mm:ss";
			DateFormat dateFormat = new SimpleDateFormat(dateFrmt);
			Date date = new Date();
			String dttm = dateFormat.format(date);

			paramsMap.put("errorLogDate", dttm);
			String receivingResource = ResourceURLs.errorlog;
			if (receivingResource != null) {

log.info( ">> Params for createErrorLog : " + paramsMap);

				String paramsPayload = DocumentFactory.getInputPayloadFromMap(paramsMap, config, "POST");
log.info( "paramsPayload for posting : " + paramsPayload);

				JsonObject jsonResponse = APICalling.callPOSTOrPUTAPI(config.getUrl() + receivingResource,
						paramsPayload, "" + config.getTenantId(), "POST", config.getToken());
log.info( "jsonResponse after posting : " + jsonResponse);

				errorLogId = DocumentFactory.parseJSONForGeneratedId(jsonResponse, "create", "" + config.getTenantId());

			}
		} catch (Exception e) {
log.error( "Exception occurred while creating the Error log :", e);
			//		throw new ESCloudException("Exception occurred while creating the AuditLog");
		}
		
		
		long endTime = System.currentTimeMillis();
log.info("Time take to process to create Error Log : "+(endTime - startTime));
		return errorLogId;
	}
	
	/*public String updateAuditLogService(String auditLogId, String status, String responseStr, String constructedPayload, Integer tenantId)
	{
		mLogger.info(">>updateAuditLogService");
		long startTime = System.currentTimeMillis();
		Map<String, Object> filters = new HashMap<String, Object>();
		// filters.put("_id", auditLogId);
		filters.put("status", status);
		filters.put("response", responseStr);
		filters.put("xmlContent", constructedPayload);
		filters.put("tenantId", tenantId);
		String result = "";
		
		String json = DocumentFactory.getInputPayloadFromMap(filters);
		
		if(json != null)
		{
			TransactionCriteria transactionCriteria = new TransactionCriteria();
			transactionCriteria.resource = ResourceURLs.auditlog+"/"+auditLogId;
			transactionCriteria.payLoad = json;
			transactionCriteria.trasanctionType = "PUT";
			APIResponseDTO  response = DocumentFactory.instance().getFSMAPIHelper().transact(DocumentFactory.instance().getProperty(ConfigConstants.FSM_API_URL), transactionCriteria);
			result = auditLogId;
			
		}
		long endTime = System.currentTimeMillis();
		mLogger.info("Time take to process to update Audit Log : "+(endTime - startTime));
		return result;
	}
	
	public static String updateAuditLogWithRetryCount(String auditLogId, String status, Integer retryCoount)
	{
		long startTime = System.currentTimeMillis();
		
		String result = "";
		
		String json = "{input:{\"retryCount\":"+retryCoount+"}}";
		
		System.out.println("json = "+json);
		
		if(json != null)
		{
			TransactionCriteria transactionCriteria = new TransactionCriteria();
			transactionCriteria.resource = ResourceURLs.auditlog+"/"+auditLogId;
			transactionCriteria.payLoad = json;
			transactionCriteria.trasanctionType = "PUT";
			APIResponseDTO  response = DataAccessFactory.instance().getFSMAPIHelper().transact(DataAccessFactory.instance().getProperty(ConfigConstants.FSM_API_URL), transactionCriteria);
			result = auditLogId;
		}
		long endTime = System.currentTimeMillis();
		mLogger.info("Time take to process to update Audit Log : "+(endTime - startTime));
		return result;
	}*/
	
	public static void main(String[] args) {
		Config config = new Config();
		config.setUserName("admin");
		config.setTenantId(138);
		config.setUrl("https://cuat.kloudgin.com/kloudgin-fsmapi/");
		config.setToken("EDE4BF26F09BC20A9FA006F48B6586B5");
		
//		new FSMAPIHelper().callAuditLogService("https://api.idibilling.com/securitytoken/1x/GLN01_S_STAGE", "{\"workFlowId\" : \"12345\",\"customer\" : \"TimStu\"}", "Workordedr", "{\"workFlowId\" : \"12345\",\"customer\" : \"TimStu\"}",
//				 "POST", "Workorder - POST - Outbound", "IDI-CostGuard", 1, null, null, config);
		
		
		new FSMAPIHelper().callErrorLogService("{\"workFlowId\" : \"12345\",\"customer\" : \"TimStu\"}", "POST", "Error due to Authenticating IDI CostGuard-test run from local", "af4c5580a1e312fd301cca72843a4c18",
				"Workorder", "No description", null,null, "IDI-CostGuard", config);
	}
}

