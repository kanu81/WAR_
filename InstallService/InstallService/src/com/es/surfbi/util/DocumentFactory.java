package com.es.surfbi.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import javax.json.Json;
import javax.json.JsonArray;
import javax.json.JsonException;
import javax.json.JsonObject;
import javax.json.JsonReader;
import javax.json.JsonValue;

import org.apache.commons.lang.StringUtils;


import org.joda.time.LocalTime;
import org.joda.time.format.DateTimeFormatter;
import org.joda.time.format.DateTimeFormatterBuilder;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;






import com.es.surfbi.documents.BaseDocument;
import com.es.surfbi.documents.TimeTemplate;
import com.es.surfbi.dto.FilterCriteria;
import com.es.surfbi.dto.FilterDTO;
import com.es.surfbi.enums.StatusCode;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.core.filter.TokenFilter.Inclusion;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fcs.surfbi.generic.ws.client.dto.Config;
import com.fcs.surfbi.generic.ws.client.dto.IntegrationLayerResponse;
import com.fcs.surfbi.generic.ws.client.dto.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class DocumentFactory {

	private static final Logger	log	= LoggerFactory.getLogger(DocumentFactory.class);
	//private static Logger log = Logger.getLogger(DocumentFactory.class);
	private final static String CREATED_BY = "createdBy";
	private final static String LAST_UPDATED_BY = "lastUpdatedBy";

	public static JsonObject createJsonFromString(String jsonString, String tenantId) {
		if (jsonString == null || jsonString.isEmpty())  {
			throw new ESCloudException("Cannot create object from empty string", 
					StatusCode.JSON_ERROR);
		}
		
		JsonObject jsonObject = null;
		try {
			JsonReader reader = Json.createReader(new StringReader(jsonString));
			jsonObject = reader.readObject();
		} catch (JsonException e) {
			throw new ESCloudException("JsonParsingException:" + e.toString(),
					StatusCode.JSON_ERROR);
		}
		
		return jsonObject;
	}
	
	@SuppressWarnings("rawtypes")
	public static Object createClassObjectFromJson(String json,
			Class className, String tenantId) throws ESCloudException {
		
		return createClassObjectFromJson(
				createJsonFromString(json, tenantId),
				className, tenantId);
				
	}
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static Object createClassObjectFromJson(JsonObject json,
			Class className, String tenantId) {

    if (json == null)  {
      throw new ESCloudException("Null object passed",
              StatusCode.NULL_VALUE);
    }

		ObjectMapper mapper = new ObjectMapper();
		Object object = null;

		try {
			mapper.configure(
					DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,
					false);
			ObjectReader objectReader = mapper.reader(className);
			object = (Object) objectReader.readValue(json.toString());
			//object = (Object) mapper.readValue(json.toString(), className);

		} catch (Exception e) {
			
				log.error(e.getMessage());
			throw new ESCloudException(e.getMessage(),
					StatusCode.JSON_OBJECT_CONVERSION_ERROR);
		}
		
		return object;
	}
	@SuppressWarnings({ "rawtypes" })
	public static Object createListOfClassObjectFromJson(JsonArray json,
			Class className, String tenantId) {

		if (json == null)  {
			throw new ESCloudException("Null object passed",
					StatusCode.NULL_VALUE);
		}


		ObjectMapper mapper = new ObjectMapper();
		Object object = null;

		try {
			mapper.configure(
					DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,
					false);
			object = (Object) mapper.readValue(json.toString(), mapper.getTypeFactory().constructCollectionType(List.class, className));
		} catch (Exception e) {
			
				log.error(e.getMessage());
			throw new ESCloudException(e.getMessage(),
					StatusCode.JSON_OBJECT_CONVERSION_ERROR);
		}

		return object;
	}

	public static JsonObject createJsonFromClassObject(Object object, String tenantId) {

		if (object == null)  {
			throw new ESCloudException("Null object passed", 
					StatusCode.NULL_VALUE);
		}
		ObjectMapper mapper = new ObjectMapper();
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		mapper.setSerializationInclusion(Include.NON_NULL);
		mapper.setSerializationInclusion(Include.NON_EMPTY);


		JsonObject json = null;
		try {	

			String output = mapper.writeValueAsString(object);
			if (output == null) {
				throw new ESCloudException("Returned null value from object",
						StatusCode.OBJECT_JSON_CONVERSION_ERROR);
			}
			JsonReader reader = Json.createReader(new StringReader(output));
			json = reader.readObject();

		} catch (Exception e) {
			
				log.error(e.getMessage());
			throw new ESCloudException(e.getMessage(),
					StatusCode.OBJECT_JSON_CONVERSION_ERROR);
		}

		return json;
	}
	
	public static String constructPostJsonPayload(Map<String, String> parameters, String tenantId){
		JSONObject json = new JSONObject(parameters);
		String payload = "{\"input\":"+json.toString()+"}";
		return payload;
	}
	
	public static IntegrationLayerResponse parseResponseForPostRequests(JsonObject json, String tenantId){
		Response responseDTO = null;
		List<Response> responseDTOList = new ArrayList<Response>();
		JsonArray msgs = (JsonArray) json.get("msg");
		for(int i=0;i<msgs.size();i++) {
			responseDTO=new Response();
			JsonObject msg = (JsonObject) msgs.get(i);
			if ("\"OK\"".equalsIgnoreCase(json.get("status").toString())) {
				responseDTO.setStatusCode(0);
				String type = msg.get("type").toString().replaceAll("\"", "");
				if ("ERROR".equalsIgnoreCase(type))
					responseDTO.setStatusCode(1);
			} else {
				responseDTO.setStatusCode(1);
			}
			String msgDetails = "";
			if (msg != null && msg.get("details") != null) {
				msgDetails = msg.get("details").toString();
			}
			String status = "";
			if (json != null && json.get("status") != null) {
				status = json.get("status").toString();
			}

			if (responseDTO.getStatusCode() == 0 && !StringUtils.isEmpty(status) && status.contains("OK") && !StringUtils.isEmpty(msgDetails) && msgDetails.contains("Created")) {
				int index = msgDetails.indexOf("document");
				String id = msgDetails.split(":")[1].trim().replaceAll("\"", "");
				responseDTO.setResponseData("id", id);
				msgDetails = msgDetails.substring(1, index - 1) + " successfully. ";
				responseDTO.setStatusMsg(msgDetails);
			} else if (responseDTO.getStatusCode() == 0 && !StringUtils.isEmpty(status) && status.contains("OK") && !StringUtils.isEmpty(msgDetails) && msgDetails.contains("Updated")) {
				int index = msgDetails.indexOf("document");
				msgDetails = msgDetails.substring(1, index - 1) + " successfully. ";
				responseDTO.setStatusMsg(msgDetails);

			} else if (responseDTO.getStatusCode() == 1 && !StringUtils.isEmpty(status) && status.contains("Created")) {
				/*if (msgDetails == null || "".equalsIgnoreCase(msgDetails)) {//Add this condition for throwing  BillOfMaterial creation error
					responseDTO.setStatusMsg(Messages.getProperty("KG094", ""));
				} else {

					responseDTO.setStatusMsg(msgDetails.replaceAll("\"", ""));
				}*/

				responseDTO.setStatusMsg(Messages.getProperty("KG094", ""));
			} else if (responseDTO.getStatusCode() == 1 && !StringUtils.isEmpty(status) && (status.contains("Internal Server Error") || status.contains("Unauthorized"))) {
				if (msgDetails != null && !"".equalsIgnoreCase(msgDetails)) {
					responseDTO.setStatusMsg(msgDetails.replaceAll("\"", ""));
				} else {
					responseDTO.setStatusMsg(ResourceURLs.INTERNAL_SERVER_ERROR);
				}
			} else {
				responseDTO.setStatusMsg(msgDetails.replaceAll("\"", ""));
			}

			responseDTOList.add(responseDTO);
		}
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		response .setResponseList(responseDTOList);
		return response;
	}
	public static IntegrationLayerResponse setErrorReponseForPostRequests(Exception e, String tenantId){
		Response responseDTO = new Response();
		responseDTO.setStatusCode(1);
		responseDTO.setStatusMsg(e.getMessage());
		//responseDTO.setStatusMsg("Error occurred in submitting");
		List<Response> responseDTOList = new ArrayList<Response>();
		responseDTOList.add(responseDTO);
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		response .setResponseList(responseDTOList);
		return response;
	}
	
	public static IntegrationLayerResponse setSuccessReponseForPostRequests(String message, String tenantId){
		Response responseDTO = new Response();
		responseDTO.setStatusCode(0);
		responseDTO.setStatusMsg(message);
		//responseDTO.setStatusMsg("Error occurred in submitting");
		List<Response> responseDTOList = new ArrayList<Response>();
		responseDTOList.add(responseDTO);
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		response .setResponseList(responseDTOList);
		return response;
	}
	public static void main(String[] args) {
		//getAssignmentTime("20-Jun-2018", "08:10 PM", ISODate.defaultTimeZone);
		// block for testing getQueryParamFromMap
		/*Map<String, String> sortByMap = new HashMap<String, String>();
		Map<String, String> filterByMap = new HashMap<String, String>();
		sortByMap.put("creationDate", "ASC_ORDER");
		sortByMap.put("name", "DESC_ORDER");
		
		filterByMap.put("transactionType", "COMMENTWORKORDER");
		
		*/
		
		// block for testing getQueryParamFromMap
		/*getAssignmentTime("2016-09-16T00:00:00.000-0700", "Next day 02", "PST");
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("workOrderId", "7076f0227db554a1380b1a23e9e05a08");
		paramsMap.put("transactionType", "ACTIVITY");
		paramsMap.put("crewId", "abb337a6fa964823d10d8285fb8127d5");
		paramsMap.put("resourceId", "xyz337a6fa964823d10d8285fb8127d5");
		paramsMap.put("actualHours", "0.5");
		paramsMap.put("incompleteOnError", true);
		
		Map<String, Object> crewLocationMap = new HashMap<String, Object>();
		crewLocationMap.put("latitude", "37.3835691");
		crewLocationMap.put("longitude", "37.3835691");
		
		paramsMap.put("crewLocation", crewLocationMap);
		
		Map<String, Object> crewLocation1Map = new HashMap<String, Object>();
		crewLocation1Map.put("latitude", "37.3835691");
		crewLocation1Map.put("longitude", "37.3835691");
		
		crewLocationMap.put("crewLocation1", crewLocation1Map);*/
		
		/*FilterDTO filter = null;
		FilterCriteria filterCriteria = new FilterCriteria();
		Map<String, String> filters = new HashMap<String, String>();
		filters.put("sourceActivityTypeCode", "MTRREAD");
		filters.put("resourceName", "BAHLVIN");
		for(Map.Entry<String, String> entry : filters.entrySet()){
			filter = new FilterDTO();
			filterCriteria.addFilter(filter);
			filter.setAttribbuteName(entry.getKey());
			filter.setOperator("IN");
			//filter.addValue(entry.getValue().replace(":`:", ","));
			String [] values = entry.getValue().split(":`:");
			for (int i = 0; i < values.length; i++) {
				filter.addValue(values[i]);
			}
		}
		*/
	}
	// Make the values for the filterByMap separated by :`: if it contains multiple values
	public static String getQueryParamFromMap(Map<String, String> filterByMap, Map<String, String> sortByMap, Config config) {
		return getQueryParamFromMap(filterByMap, sortByMap, null,  config);
	}
	public static String getQueryParamFromMap(Map<String, String> filterByMap, Map<String, String> sortByMap, List<String> projectByList, Config config) {
		return getQueryParamFromMap(filterByMap, sortByMap, projectByList,  null, config);
	}
	// Make the values for the filterByMap separated by :`: if it contains multiple values
	public static String getQueryParamFromMap(Map<String, String> filterByMap, Map<String, String> sortByMap, String tenantId) {
		JSONObject queryParamObj = new JSONObject();
		JSONObject filtersByJson = new JSONObject();
		JSONObject sortByJson = new JSONObject();
		String value = null;
		String [] tokens = null;
		JSONArray list = null;
		if(filterByMap != null && filterByMap.size() > 0){
			for(Map.Entry<String, String> entry : filterByMap.entrySet()){
				value = entry.getValue();
				if(value != null){
					tokens = value.split(":`:");
					if(tokens.length >1) {
						list = new JSONArray();
						for (int i = 0; i < tokens.length; i++) {
							list.add(tokens[i]);
						}
						filtersByJson.put(entry.getKey(), list);
					}else{
						filtersByJson.put(entry.getKey(), value);
					}
					
				}else{
					filtersByJson.put(entry.getKey(), null);
				}
			}
			queryParamObj.put("filterBy", filtersByJson);
		}
		if(sortByMap != null && sortByMap.size() > 0){
			for(Map.Entry<String, String> entry : sortByMap.entrySet()){
				value = entry.getValue();
				if(value != null){
					sortByJson.put(entry.getKey(), value);
				}
			}
			queryParamObj.put("sortBy", sortByJson);
		}
		return queryParamObj.toString();
	}
		
	// Make the values for the filterByMap separated by :`: if it contains multiple values
	public static String getQueryParamFromMap(Map<String, String> filterByMap, Map<String, String> sortByMap, List<String> projectByList, Integer limit, Config config) {
		String value = null;
		String [] tokens = null;
		FilterCriteria filterCriteria = new FilterCriteria();
		if(filterByMap != null && filterByMap.size() > 0){
			for(Map.Entry<String, String> entry : filterByMap.entrySet()){
				value = entry.getValue();
				FilterDTO filter = new FilterDTO();
				if(value != null){
					filter.setAttribbuteName(entry.getKey());
					filter.setOperator("IN");
					value = value.replaceAll(ResourceURLs.PROMPT_DELIMITER, ":`:");
					if(value.contains(ResourceURLs.PROMPT_DELIMITER)){
						value = value.replaceAll(ResourceURLs.PROMPT_DELIMITER, ":`:");
					}
					tokens = value.split(":`:");
					if(tokens.length > 1 || (tokens.length == 1 && entry.getKey().equalsIgnoreCase("listOfValues"))) {
						for (int i = 0; i < tokens.length; i++) {
							filter.addValue(tokens[i]);
						}
					}
					else if("status".equalsIgnoreCase(entry.getKey())){
						filter.setAttribbuteName("active");
						filter.setOperator("IN");
						filter.addValue("Active".equalsIgnoreCase(entry.getValue().toString()) ? true : false);
					}
					// added case insensitive check for resource
					else if("collaborationIdList.adUserId".equalsIgnoreCase(entry.getKey())){
						filter.setOperator("EQ_CASE_INSENSITIVE");
						filter.addValue(value);
					}
					else{
						filter.addValue(value);
					}
					
				}
				else{
					filter.setAttribbuteName(entry.getKey());
					filter.setOperator("IN");
					filter.addValue(null);
				}
				filterCriteria.addFilter(filter);
			}
		}
		FilterDTO filter = new FilterDTO();
		filter.setAttribbuteName("tenantId");
		filter.setOperator("IN");
		if(config.getExternalTenant() != null && !"".equals(config.getExternalTenant()))
		{
			filter.addValue(Integer.parseInt(config.getExternalTenant()));
		}else{
			filter.addValue(ResourceURLs.getTenantId(config));
		}
		
		filterCriteria.addFilter(filter);
		return getQueryParamFromCriteria(filterCriteria, sortByMap, projectByList, limit, config);
	}
	public static String getQueryParamFromCriteria(FilterCriteria filterCriteria, Map<String, String> sortByMap, Config config) {
		return getQueryParamFromCriteria(filterCriteria, sortByMap, null, config);
	}
	public static String getQueryParamFromCriteria(FilterCriteria filterCriteria, Map<String, String> sortByMap, List<String> projectByList, Config config) {
		return getQueryParamFromCriteria(filterCriteria, sortByMap, projectByList, null, config);
	}
	public static String getQueryParamFromCriteria(FilterCriteria filterCriteria, Map<String, String> sortByMap, List<String> projectByList, Integer limit, Config config) {
		JSONObject queryParamObj = new JSONObject();
		JSONObject sortByJson = new JSONObject();
		String value = null;
		JSONArray projectBy = new JSONArray();
		if(filterCriteria != null){
			FilterDTO filter = new FilterDTO();
			filter.setAttribbuteName("tenantId");
			filter.setOperator("IN");
			filter.addValue(ResourceURLs.getTenantId(config));
			
			filterCriteria.addFilter(filter);
			queryParamObj.put("filterBy", filterCriteria);
		}
		if(sortByMap != null && sortByMap.size() > 0){
			for(Map.Entry<String, String> entry : sortByMap.entrySet()){
				value = entry.getValue();
				if(value != null){
					sortByJson.put(entry.getKey(), value);
				}
			}
			queryParamObj.put("sortBy", sortByJson);
		}
		if(projectByList != null && projectByList.size() > 0){
			for(String column :projectByList){
				if(column != null){
					projectBy.add(column);
				}
			}
			queryParamObj.put("projectBy", projectBy);
		}
		if(limit != null)
			queryParamObj.put("limit", limit);
//		else 
//			queryParamObj.put("limit", ResourceURLs.limit500);
		return queryParamObj.toString();
	}
	
	public static String getQueryParamFromCriteriaForPostRequest(FilterCriteria filterCriteria, Map<String, String> sortByMap, List<String> projectByList, Config config) {
		return getQueryParamFromCriteriaForPostRequest(filterCriteria, sortByMap, projectByList, null, config);
	}
	
	public static String getQueryParamFromCriteriaForPostRequest(FilterCriteria filterCriteria, Map<String, String> sortByMap, List<String> projectByList, Integer limit, Config config) {
		JSONObject filtersByJson = new JSONObject();
		JSONObject queryParamObj = new JSONObject();
		JSONObject sortByJson = new JSONObject();
		String value = null;
		JSONArray projectBy = new JSONArray();
		if(filterCriteria != null){
			FilterDTO filter = new FilterDTO();
			filter.setAttribbuteName("tenantId");
			filter.setOperator("IN");
			filter.addValue(ResourceURLs.getTenantId(config));
			
			filterCriteria.addFilter(filter);
			queryParamObj.put("filterBy", filterCriteria);
		}
		if(sortByMap != null && sortByMap.size() > 0){
			for(Map.Entry<String, String> entry : sortByMap.entrySet()){
				value = entry.getValue();
				if(value != null){
					sortByJson.put(entry.getKey(), value);
				}
			}
			queryParamObj.put("sortBy", sortByJson);
		}
		if(projectByList != null && projectByList.size() > 0){
			for(String column :projectByList){
				if(column != null){
					projectBy.add(column);
				}
			}
			queryParamObj.put("projectBy", projectBy);
		}
		if(limit != null)
			queryParamObj.put("limit", limit);
		else 
			queryParamObj.put("limit", ResourceURLs.limit500);
		
		filtersByJson.put("query", queryParamObj);
		return filtersByJson.toString();
	}
	
	public static JSONObject recursicePayloadConstruction(Map<String, Object> paramsMap, Config config, String postOrPut) {
		Object value = null;
		JSONObject json = new JSONObject();;
		String [] tokens = null;
		JSONArray list = null;
		for(Map.Entry<String, Object> entry : paramsMap.entrySet()){
			value = entry.getValue();
			
			if(value != null && value instanceof HashMap){
				json.put(entry.getKey(), recursicePayloadConstruction((Map<String, Object>) value, config, postOrPut));	
			}else if(value != null && value instanceof Boolean){
				json.put(entry.getKey(), (Boolean) value);
			}else if(value != null && value instanceof Integer){
				json.put(entry.getKey(), (Integer) value);
			}else if(value != null && value instanceof Double){
				json.put(entry.getKey(), (Double) value);
			}else if(value != null && value instanceof List){
				if("contactIds".equalsIgnoreCase(entry.getKey())){
					if(value != null){
						JSONArray invTxn = new JSONArray();
						List invTxnList = (List) value;
						Object invTxnMap = null;
						for(int i = 0 ; i < invTxnList.size();i++){
							invTxnMap =   invTxnList.get(i);
							
							//invTxn.add(getJsonFromMap(invTxnMap, config));
							invTxn.add(invTxnMap);
						}
						json.put(entry.getKey(), invTxn);
					}
				}else{
					json.put(entry.getKey(), getInputPayloadArrayFromArrayList((ArrayList<Map<String,Object>>)value, config, postOrPut));
				}
			}
			else{
				tokens = ((String)value).split(":`:");
				if(tokens.length >1) {
					list = new JSONArray();
					for (int i = 0; i < tokens.length; i++) {
						if(!StringUtils.isEmpty(tokens[i])){
						list.add(tokens[i]);
						}
					}
					json.put(entry.getKey(), list);
				}else{
					json.put(entry.getKey(), value);
				}
				//json.put(entry.getKey(), value);
			}
		}
		return json;
	}
	
	private static JSONArray constructCustomAttrJson(Map<String, String> customAttributes){
		JSONArray customAttrJsonArray = new JSONArray();
		JSONObject jsonObj = null;
		for(Map.Entry<String, String> customAttr : customAttributes.entrySet()){
			jsonObj = new JSONObject();
			jsonObj.put("attributeName", customAttr.getKey());
			jsonObj.put("attributeValue", customAttr.getValue());
			customAttrJsonArray.add(jsonObj);
		}
		return customAttrJsonArray;
	}
	
	private static JSONArray constructMultipleReadJson(Map<String, String> multipleReadings){
		JSONArray multipleReadingsJsonArray = new JSONArray();
		JSONObject jsonObj = null;
		for(Map.Entry<String, String> customAttr : multipleReadings.entrySet()){
			jsonObj = new JSONObject();
			jsonObj.put("rowNumber", customAttr.getKey());
			jsonObj.put("meterReading", customAttr.getValue());
			multipleReadingsJsonArray.add(jsonObj);
		}
		return multipleReadingsJsonArray;
	}
	
	/*public static String getInputPayloadFromMap(Map<String, Object> paramsMap, Config config, String postOrPut) {
		JSONObject filtersByJson = new JSONObject();
		Object value = null;
		String [] tokens = null;
		JSONArray list = null;
		JSONObject json = new JSONObject();
		for(Map.Entry<String, Object> entry : paramsMap.entrySet()){
			value = entry.getValue();
			if(value == null){
				json.put(entry.getKey(), null);
			}else if(value != null && value instanceof HashMap){
				if("customAttributes".equalsIgnoreCase(entry.getKey())){
					if(entry.getValue() != null){
						json.put(entry.getKey(), constructCustomAttrJson((Map)entry.getValue()));
					}
				}else if("multipleMeterReading".equalsIgnoreCase(entry.getKey())){
					if(entry.getValue() != null){
						json.put(entry.getKey(), constructMultipleReadJson((Map)entry.getValue()));
					}
				}else{
					json.put(entry.getKey(), recursicePayloadConstruction((Map<String, Object>) value, config, postOrPut));	
				}
			}else if(value != null && value instanceof List){
				//if("inventoryTransaction".equalsIgnoreCase(entry.getKey())|| "poLines".equalsIgnoreCase(entry.getKey()) || "catalogDocuments".equalsIgnoreCase(entry.getKey())){
				if(value != null){
					if("contractLinesDocuments".equalsIgnoreCase(entry.getKey())){
						if(entry.getValue() != null){
							json.put(entry.getKey(), constructContractLinesJson((List)entry.getValue()));
						}
					}
				if(value != null){
					JSONArray invTxn = new JSONArray();
					List invTxnList = (List) value;
					if(invTxnList != null && invTxnList.size() > 0 && invTxnList.get(0) instanceof HashMap){
						Map<String, Object> invTxnMap = null;
						for(int i = 0 ; i < invTxnList.size();i++){
							invTxnMap = (Map) invTxnList.get(i);
							invTxn.add(getJsonFromMap(invTxnMap, config));
						}
						json.put(entry.getKey(), invTxn);
					}else if(invTxnList != null && invTxnList.size() > 0 && invTxnList.get(0) instanceof BaseDocument){
						BaseDocument baseDoc = null;
						for(int i = 0 ; i < invTxnList.size();i++){
							baseDoc = (BaseDocument) invTxnList.get(i);
							invTxn.add(DocumentFactory.createJsonFromClassObject(baseDoc, ""+config.getTenantId()));
						}
						json.put(entry.getKey(), invTxn);
					}else{
						json.put(entry.getKey(), invTxnList);
					}
				}
				//}
			}else if("status".equalsIgnoreCase(entry.getKey())){
				json.put("active", "Active".equalsIgnoreCase(value.toString()) ? true : false);
			}else if(value != null && value instanceof Boolean){
				json.put(entry.getKey(), (Boolean) value);
			}
			else if(value != null && value instanceof Integer){
				json.put(entry.getKey(), (Integer) value);
			}else if(value != null && value instanceof Double){
				json.put(entry.getKey(), (Double) value);
			}else{
				tokens = ((String)value).split(":`:");
				if(tokens.length >1) {
					list = new JSONArray();
					for (int i = 0; i < tokens.length; i++) {
						list.add(tokens[i]);
					}
					json.put(entry.getKey(), list);
				}else{
					json.put(entry.getKey(), value);
				}
			}
		}
		json.put("tenantId", ResourceURLs.getTenantId(config));
		if(config.getUserName() != null && !"".equals(config.getUserName()))
		{
			if("POST".equalsIgnoreCase(postOrPut))
				json.put(CREATED_BY, config.getUserName());
			else if("PUT".equalsIgnoreCase(postOrPut))
				json.put(LAST_UPDATED_BY, config.getUserName());
		}
		
		filtersByJson.put("input", json);
		String output=filtersByJson.toString();
		output=output.replaceAll("\\\\\\\\\\\\\\\\", "\\\\\\\\");
		return output;
	}*/
	public static String getInputPayloadFromMap(Map<String, Object> paramsMap, Config config, String postOrPut) {
		JSONObject filtersByJson = new JSONObject();
		Object value = null;
		String [] tokens = null;
		JSONArray list = null;
		JSONObject json = new JSONObject();
		for(Map.Entry<String, Object> entry : paramsMap.entrySet()){
			value = entry.getValue();
			if(value == null){
				json.put(entry.getKey(), null);
			}else if(value != null && value instanceof HashMap){
				if("customAttributes".equalsIgnoreCase(entry.getKey())){
					if(entry.getValue() != null){
						json.put(entry.getKey(), constructCustomAttrJson((Map)entry.getValue()));
					}
				}else if("multipleMeterReading".equalsIgnoreCase(entry.getKey())){
					if(entry.getValue() != null){
						json.put(entry.getKey(), constructMultipleReadJson((Map)entry.getValue()));
					}
				}else{
					json.put(entry.getKey(), recursicePayloadConstruction((Map<String, Object>) value, config, postOrPut));	
				}
			}else if(value != null && value instanceof List){
				//if("inventoryTransaction".equalsIgnoreCase(entry.getKey())|| "poLines".equalsIgnoreCase(entry.getKey()) || "catalogDocuments".equalsIgnoreCase(entry.getKey())){
				if(value != null){
					if("contractLinesDocuments".equalsIgnoreCase(entry.getKey())){
						if(entry.getValue() != null){
							json.put(entry.getKey(), constructContractLinesJson((List)entry.getValue()));
						}
					}else {
						JSONArray invTxn = new JSONArray();
						List invTxnList = (List) value;
						if(invTxnList != null && invTxnList.size() > 0 && invTxnList.get(0) instanceof HashMap){
							Map<String, Object> invTxnMap = null;
							for(int i = 0 ; i < invTxnList.size();i++){
								invTxnMap = (Map) invTxnList.get(i);
								invTxn.add(getJsonFromMap(invTxnMap, config));
							}
							json.put(entry.getKey(), invTxn);
							BaseDocument baseDoc = null;
							for(int i = 0 ; i < invTxnList.size();i++){
								baseDoc = (BaseDocument) invTxnList.get(i);
								invTxn.add(DocumentFactory.createJsonFromClassObject(baseDoc, ""+config.getTenantId()));
							}
							json.put(entry.getKey(), invTxn);
						}else{
							json.put(entry.getKey(), invTxnList);
						}
					}
					
				}
				//}
			}else if("status".equalsIgnoreCase(entry.getKey())){
				json.put("active", "Active".equalsIgnoreCase(value.toString()) ? true : false);
			}else if(value != null && value instanceof Boolean){
				json.put(entry.getKey(), (Boolean) value);
			}
			else if(value != null && value instanceof Integer){
				json.put(entry.getKey(), (Integer) value);
			}else if(value != null && value instanceof Double){
				json.put(entry.getKey(), (Double) value);
			} else if (value != null && value instanceof TimeTemplate) {
				JSONObject timeTemplateJson = new JSONObject();

				timeTemplateJson.put("hourOfDay", ((TimeTemplate) value).getHourOfDay());
				timeTemplateJson.put("minutes", ((TimeTemplate) value).getMinutes() );
				timeTemplateJson.put("seconds", ((TimeTemplate) value).getSeconds() );

				json.put(entry.getKey(), timeTemplateJson);
			} else{
				tokens = ((String)value).split(":`:");
				if(tokens.length >1) {
					list = new JSONArray();
					for (int i = 0; i < tokens.length; i++) {
						list.add(tokens[i]);
					}
					json.put(entry.getKey(), list);
				}else{
					json.put(entry.getKey(), value);
				}
			}
		}
		json.put("tenantId", ResourceURLs.getTenantId(config));
		if(config.getUserName() != null && !"".equals(config.getUserName()))
		{
			if("POST".equalsIgnoreCase(postOrPut))
				json.put(CREATED_BY, config.getUserName());
			else if("PUT".equalsIgnoreCase(postOrPut))
				json.put(LAST_UPDATED_BY, config.getUserName());
		}
		
		filtersByJson.put("input", json);
		String output=filtersByJson.toString();
		output=output.replaceAll("\\\\\\\\\\\\\\\\", "\\\\\\\\");
		return output;
	}
	
	public static String getInputPayloadFromArrayList(ArrayList<Map<String, Object>> listOfParams, Config config, String postOrPut) {
		JSONObject filtersByJson = new JSONObject();
		Object value = null;
		String [] tokens = null;
		JSONArray list = null;
		JSONArray jsonArray = new JSONArray();
		JSONObject json = new JSONObject();
		for(Map<String, Object> paramsMap : listOfParams){
			json = new JSONObject();
			for(Map.Entry<String, Object> entry : paramsMap.entrySet()){
				value = entry.getValue();
				if(value == null){
					json.put(entry.getKey(), null);
				}else if(value != null && value instanceof HashMap){
					if("customAttributes".equalsIgnoreCase(entry.getKey())){
						if(entry.getValue() != null){
							json.put(entry.getKey(), constructCustomAttrJson((Map)entry.getValue()));
						}
					}else if("multipleMeterReading".equalsIgnoreCase(entry.getKey())){
						if(entry.getValue() != null){
							json.put(entry.getKey(), constructMultipleReadJson((Map)entry.getValue()));
						}
					}else{
						json.put(entry.getKey(), recursicePayloadConstruction((Map<String, Object>) value, config,postOrPut));	
					}
				}else if(value != null && value instanceof List){
					if("inventoryTransaction".equalsIgnoreCase(entry.getKey())){
						if(value != null){
							JSONArray invTxn = new JSONArray();
							List invTxnList = (List) value;
							Map<String, Object> invTxnMap = null;
							for(int i = 0 ; i < invTxnList.size();i++){
								invTxnMap = (Map) invTxnList.get(i);
								invTxn.add(getJsonFromMap(invTxnMap, config));
							}
							json.put(entry.getKey(), invTxn);
						}
					}else{
						json.put(entry.getKey(), getInputPayloadArrayFromArrayList((ArrayList<Map<String,Object>>)value, config, postOrPut));
					}
				}else if("status".equalsIgnoreCase(entry.getKey())){
					json.put("active", "Active".equalsIgnoreCase(value.toString()) ? true : false);
				}else if(value != null && value instanceof Boolean){
					json.put(entry.getKey(), (Boolean) value);
				}else{
					tokens = ((String)value).split(":`:");
					if(tokens.length >1) {
						list = new JSONArray();
						for (int i = 0; i < tokens.length; i++) {
							list.add(tokens[i]);
						}
						json.put(entry.getKey(), list);
					}else{
						json.put(entry.getKey(), value);
					}
				}
			}
			json.put("tenantId", ResourceURLs.getTenantId(config));
			if(config.getUserName() != null && !"".equals(config.getUserName()))
			{
				if("POST".equalsIgnoreCase(postOrPut))
					json.put(CREATED_BY, config.getUserName());
				else if("PUT".equalsIgnoreCase(postOrPut))
					json.put(LAST_UPDATED_BY, config.getUserName());
			}
			jsonArray.add(json);
		}
		
		filtersByJson.put("input", jsonArray);
		return filtersByJson.toString();
	}
	
	public static JSONArray getInputPayloadArrayFromArrayList(ArrayList<Map<String, Object>> listOfParams, Config config, String postOrPut) {
		Object value = null;
		String [] tokens = null;
		JSONArray list = null;
		JSONArray jsonArray = new JSONArray();
		JSONObject json = new JSONObject();
		for(Map<String, Object> paramsMap : listOfParams){
			json = new JSONObject();
			for(Map.Entry<String, Object> entry : paramsMap.entrySet()){
				value = entry.getValue();
				if(value == null){
					json.put(entry.getKey(), null);
				}else if(value != null && value instanceof HashMap){
					if("customAttributes".equalsIgnoreCase(entry.getKey())){
						if(entry.getValue() != null){
							json.put(entry.getKey(), constructCustomAttrJson((Map)entry.getValue()));
						}
					}else if("multipleMeterReading".equalsIgnoreCase(entry.getKey())){
						if(entry.getValue() != null){
							json.put(entry.getKey(), constructMultipleReadJson((Map)entry.getValue()));
						}
					}else{
						json.put(entry.getKey(), recursicePayloadConstruction((Map<String, Object>) value, config, postOrPut));	
					}
				}else if(value != null && value instanceof List){
					if("inventoryTransaction".equalsIgnoreCase(entry.getKey())){
						if(value != null){
							JSONArray invTxn = new JSONArray();
							List invTxnList = (List) value;
							Map<String, Object> invTxnMap = null;
							for(int i = 0 ; i < invTxnList.size();i++){
								invTxnMap = (Map) invTxnList.get(i);
								invTxn.add(getJsonFromMap(invTxnMap, config));
							}
							json.put(entry.getKey(), invTxn);
						}
					}else{
						json.put(entry.getKey(), getInputPayloadArrayFromArrayList((ArrayList<Map<String,Object>>)value, config, postOrPut));
					}
				}else if("status".equalsIgnoreCase(entry.getKey())){
					json.put("active", "Active".equalsIgnoreCase(value.toString()) ? true : false);
				}else if(value != null && value instanceof Boolean){
					json.put(entry.getKey(), (Boolean) value);
				}else{
					tokens = ((String)value).split(":`:");
					if(tokens.length >1 ||  (tokens.length == 1 && entry.getKey().equalsIgnoreCase("listOfValues"))) {
						list = new JSONArray();
						for (int i = 0; i < tokens.length; i++) {
							list.add(tokens[i]);
						}
						json.put(entry.getKey(), list);
					}else{
						json.put(entry.getKey(), value);
					}
				}
			}
			json.put("tenantId", ResourceURLs.getTenantId(config));
			if(config.getUserName() != null && !"".equals(config.getUserName()))
			{
				if("POST".equalsIgnoreCase(postOrPut))
					json.put(CREATED_BY, config.getUserName());
				else if("PUT".equalsIgnoreCase(postOrPut))
					json.put(LAST_UPDATED_BY, config.getUserName());
			}
			jsonArray.add(json);
		}
		
		return jsonArray;
	}
	
	public static JSONObject getJsonFromMap(Map<String, Object> paramsMap, Config config) {
		JSONObject filtersByJson = new JSONObject();
		Object value = null;
		String [] tokens = null;
		JSONArray list = null;
		JSONObject json = new JSONObject();;
		for(Map.Entry<String, Object> entry : paramsMap.entrySet()){
			value = entry.getValue();
			
			if(value != null ){
				tokens = ((String)value).split(":`:");
				if(tokens.length >1) {
					list = new JSONArray();
					for (int i = 0; i < tokens.length; i++) {
						list.add(tokens[i]);
					}
					json.put(entry.getKey(), list);
				}
				else if(entry.getKey().equalsIgnoreCase("listOfValues"))
				{ 
				list = new JSONArray();
				
				if(tokens.length == 1)
				{
					list.add(tokens[0]);
				}
				json.put(entry.getKey(), list);
				}
				else{
					json.put(entry.getKey(), value);
				}
			}
		}
		json.put("tenantId", ResourceURLs.getTenantId(config));
		return json;
	}
	public static String getInputPayloadFromMapDirectly(Map<String, String> paramsMap, Config config, BaseDocument baseDocument, String postOrPut) {
		JSONObject filtersByJson = new JSONObject();
		Object value = null;
		String [] tokens = null;
		JSONArray list = null;
		JSONObject json = new JSONObject();
		JSONObject jsonUserDefined = new JSONObject();
		if(baseDocument!= null)
		{
			Field[] fields = baseDocument.getClass().getFields();
			String key = null;
			for (int i = 0; i < fields.length; i++) {
				key = fields[i].getName();
				if (paramsMap.containsKey(key) && paramsMap.get(key) != null) {
					value = paramsMap.remove(key);
					if(value != null ){
						tokens = ((String)value).split(":`:");
						if(tokens.length >1) {
							list = new JSONArray();
							for (int j = 0; j < tokens.length; j++) {
								list.add(tokens[j]);
							}
							json.put(key, list);
						}else{
							json.put(key, value);
						}
					}
				}
				else
				{
					value = paramsMap.remove(key);
					if(value!= null && !key.equals("userDefined"))
						jsonUserDefined.put(key, value);
				}
			}
			
			if(paramsMap.size() > 0)
			{
				for(String key1: paramsMap.keySet())
				{
					value = paramsMap.get(key1);
					if(value!= null && !key1.equals("userDefined"))
						jsonUserDefined.put(key1, value);
				}
			}
			json.put("userDefined", jsonUserDefined);
		}
		else
		{
			for(Map.Entry<String, String> entry : paramsMap.entrySet()){
				value = entry.getValue();
				
				if(value != null ){
					tokens = ((String)value).split(":`:");
					if(tokens.length >1) {
						list = new JSONArray();
						for (int i = 0; i < tokens.length; i++) {
							list.add(tokens[i]);
						}
						json.put(entry.getKey(), list);
					}else{
						json.put(entry.getKey(), value);
					}
				}
			}
		}
		json.put("tenantId", ResourceURLs.getTenantId(config));
		if(config.getUserName() != null && !"".equals(config.getUserName()))
		{
			if("POST".equalsIgnoreCase(postOrPut))
				json.put(CREATED_BY, config.getUserName());
			else if("PUT".equalsIgnoreCase(postOrPut))
				json.put(LAST_UPDATED_BY, config.getUserName());
		}
		filtersByJson.put("input", json);
		return filtersByJson.toString();
	}
	public static String getInputPayloadFromMapDirectly(Map<String, String> paramsMap, Config config, String postOrPut) {
		JSONObject filtersByJson = new JSONObject();
		Object value = null;
		String [] tokens = null;
		JSONArray list = null;
		JSONObject json = new JSONObject();;
		for(Map.Entry<String, String> entry : paramsMap.entrySet()){
			value = entry.getValue();
			
			if(value != null ){
				tokens = ((String)value).split(":`:");
				if(tokens.length >1) {
					list = new JSONArray();
					for (int i = 0; i < tokens.length; i++) {
						list.add(tokens[i]);
					}
					json.put(entry.getKey(), list);
				}else{
					json.put(entry.getKey(), value);
				}
			}
		}
		json.put("tenantId", ResourceURLs.getTenantId(config));
		if(config.getUserName() != null && !"".equals(config.getUserName()))
		{
			if("POST".equalsIgnoreCase(postOrPut))
				json.put(CREATED_BY, config.getUserName());
			else if("PUT".equalsIgnoreCase(postOrPut))
				json.put(LAST_UPDATED_BY, config.getUserName());
		}
		filtersByJson.put("input", json);
		return filtersByJson.toString();
	}
	
	public static Map<String, Object> getUserDefine(Map<String, String> paramsMap, String tenantId, BaseDocument baseDocument) {
		JSONObject filtersByJson = new JSONObject();
		Object value = null;
		String [] tokens = null;
		JSONArray list = null;
		JSONObject json = new JSONObject();;
		Map<String, Object> userDefinedMap = new HashMap<String, Object>();
		Map<String, Object>  userDefined = new HashMap<String, Object>();;
		Field[] fields = baseDocument.getClass().getFields();
		String key = null;
		for (int i = 0; i < fields.length; i++) {
			key = fields[i].getName();
			if (!paramsMap.containsKey(key) && paramsMap.get(key) != null) {
				userDefined.put(key, paramsMap.remove(key));
			}
		}
		if(userDefined.size() > 0)
			userDefinedMap.put("userDefined", userDefined);
			
		
		return userDefinedMap;
	}
	
	public static String parseJSONForGeneratedId(JsonObject response, String operation, String tenantId) 
	{
		log.info( "-- Entering parseJSONForGeneratedId --");
		String id = null;
		
		if(response != null && response.get("status") != null)
		{
			JsonValue status = response.get("status");
			if(status != null)
			{
				String response_status = status.toString().replace("\"", "");
				if("OK".equalsIgnoreCase(response_status))
				{
					//This should use only for create operation, should not be use for update and delete operations.
					/*if("update".equalsIgnoreCase(operation))
					{	
						JsonArray list = response.getJsonArray("msg");
						if(list != null && list.size() > 0)
						{
							JsonObject obj = list.getJsonObject(0);
							String details = obj.get("details").toString().replace("\"", "");
							String[] msgComponents = details.split(":");
							id = msgComponents[msgComponents.length-1].trim();
							mLogger.info("details : " + id);
						}
					}else if("delete".equalsIgnoreCase(operation))
					{	
						JsonArray list = response.getJsonArray("msg");
						if(list != null && list.size() > 0)
						{
							JsonObject obj = list.getJsonObject(0);
							String details = obj.get("details").toString().replace("\"", "");
							String[] msgComponents = details.split(":");
							id = msgComponents[msgComponents.length-1].trim();
							//id = details.replaceAll("Deleted document with id: ", "").trim();
							mLogger.info("details : " + id);
						}
					}else {*/
					response = response.getJsonObject("output");
					if (response != null) {
						JsonArray list = response.getJsonArray("list");

						if (list != null && list.size() > 0) {
							id = list.get(0).toString().replace("\"", "");
						}
					}
					//}
				}
			}
		}
		log.info("-- Exiting parseJSONForGeneratedId --");
		return id;
	}
	
	public static Response addUserDefined(BaseDocument baseDocument, Response response){
		if(baseDocument.userDefined != null){
			for(Map.Entry<String, Object> entry : baseDocument.userDefined.entrySet()){
				if(entry.getValue() != null && entry.getValue() instanceof String)
					response.setResponseData(entry.getKey(), (String) entry.getValue());
			}
		}
		
		return response;
	}
	
	
	public static String getISODateFormat(String tenantId, String date, String inputDateFormat){
		String outputDate = null;
		try
		{
			String isoformat = ISODate.ISODateFormat;
			outputDate = ISODate.convertFormat(date, inputDateFormat, ResourceURLs.defaultTimeZone, ResourceURLs.defaultTimeZone, isoformat, tenantId);
		}catch (Exception e) {
			log.info("Unable to Converted date ");
			outputDate = date;
			e.printStackTrace();
		}
		log.info("Converted date from " + date + " to iso format" + outputDate);
		return outputDate;
	}

		
	public static void removeImages(Map<String, String> binaryMaps,List<String> imagePaths)
	{
		if(binaryMaps!=null && imagePaths!=null && binaryMaps.size() > 0 && imagePaths.size() > 0 )
		{
			Map<String, String> actualImagePaths = getActualImageName(imagePaths);
			for(Map.Entry<String, String> entry1 : actualImagePaths.entrySet())
			{
				String actualImageName = null;
				StringTokenizer ss = new StringTokenizer(entry1.getKey(),"_");
				int counter = ss.countTokens();
				if(counter == 3 || counter == 2)
				{
					ss.nextToken();
					if(counter == 3)
						actualImageName = ss.nextToken()+"_"+ss.nextToken();
					else
						actualImageName = ss.nextToken();
					String key = null;
					for(Map.Entry<String, String> entry : binaryMaps.entrySet())
					{
						if(entry.getValue().contains(actualImageName))
						{
							key = entry.getKey();
							break;
						}
					}
					if(key!=null)
						binaryMaps.put(key, entry1.getValue());
				}
				
			}
		}
	}
	
	
	public static void removeImagesObject(Map<String, Object> binaryMaps,List<String> imagePaths)
	{
		if(binaryMaps!=null && imagePaths!=null && binaryMaps.size() > 0 && imagePaths.size() > 0 )
		{
			Map<String, String> actualImagePaths = getActualImageName(imagePaths);
			for(Map.Entry<String, String> entry1 : actualImagePaths.entrySet())
			{
				String actualImageName = null;
				StringTokenizer ss = new StringTokenizer(entry1.getKey(),"_");
				int counter = ss.countTokens();
				if(counter == 3 || counter == 2)
				{
					ss.nextToken();
					if(counter == 3)
						actualImageName = ss.nextToken()+"_"+ss.nextToken();
					else
						actualImageName = ss.nextToken();
					String key = null;
					for(Map.Entry<String, Object> entry : binaryMaps.entrySet())
					{
						if(entry.getValue()!=null)
						{
							String s = null;
							if(entry.getValue() instanceof String)
							{
								s = (String)entry.getValue();
								if(s.contains(actualImageName))
								{
									key = entry.getKey();
									break;
								}
							}
							else 
							{
								try {
									HashMap<String, Object> map = (HashMap<String, Object>)entry.getValue();
									for(Map.Entry<String, Object> entry2 : map.entrySet())
									{
										if(((String) entry2.getValue()).contains(actualImageName))
										{
											map.put(entry2.getKey(), entry1.getValue());
										}
									}
								} catch (Exception e) {
									// TODO: handle exception
								}
							}
								
							
						}
						
					}
					if(key!=null)
						binaryMaps.put(key, entry1.getValue());
				}
				
			}
		}
	}

	public static Map<String,String> getActualImageName(List<String> imagePaths) {
		 Map<String,String> imageNames = new HashMap<String, String>();
		for(String url : imagePaths)
		{
			StringTokenizer ss = new StringTokenizer(url,"&");
			while(ss.hasMoreTokens())
			{
				String value = ss.nextToken();
				StringTokenizer ss1 = new StringTokenizer(value,"=");
				if(ss1.countTokens() == 2 && ss1.nextToken().equalsIgnoreCase("images"))
				{
					imageNames.put(ss1.nextToken(),url);
					break;
				}
			}
		}
		return imageNames;
	}
	
	public static String getInputPayloadFromMap(Map<String, Object> paramsMap, String tenantId) {
		JSONObject filtersByJson = new JSONObject();
		Object value = null;
		String [] tokens = null;
		JSONArray list = null;
		JSONObject json = new JSONObject();
		for(Map.Entry<String, Object> entry : paramsMap.entrySet()){
			value = entry.getValue();
			if(value == null){
				json.put(entry.getKey(), null);
			}else if(value != null && value instanceof HashMap){
				if("customAttributes".equalsIgnoreCase(entry.getKey())){
					if(entry.getValue() != null){
						json.put(entry.getKey(), constructCustomAttrJson((Map)entry.getValue()));
					}
				}else if("multipleMeterReading".equalsIgnoreCase(entry.getKey())){
					if(entry.getValue() != null){
						json.put(entry.getKey(), constructMultipleReadJson((Map)entry.getValue()));
					}
				}else{
					json.put(entry.getKey(), recursicePayloadConstruction((Map<String, Object>) value, tenantId));	
				}
			}else if(value != null && value instanceof List){
				if("inventoryTransaction".equalsIgnoreCase(entry.getKey())){
					if(value != null){
						JSONArray invTxn = new JSONArray();
						List invTxnList = (List) value;
						Map<String, Object> invTxnMap = null;
						for(int i = 0 ; i < invTxnList.size();i++){
							invTxnMap = (Map) invTxnList.get(i);
							invTxn.add(getJsonFromMap(invTxnMap));
						}
						json.put(entry.getKey(), invTxn);
					}
				}
			}else if(value != null && value instanceof Boolean){
				json.put(entry.getKey(), value);
			}else{
				tokens = ((String)value).split(":`:");
				if(tokens.length >1) {
					list = new JSONArray();
					for (int i = 0; i < tokens.length; i++) {
						list.add(tokens[i]);
					}
					json.put(entry.getKey(), list);
				}else{
					json.put(entry.getKey(), value);
				}
			}
		}
		filtersByJson.put("input", json);
		return filtersByJson.toString();
	}
	
	public static JSONObject recursicePayloadConstruction(Map<String, Object> paramsMap, String tenantId) {
		Object value = null;
		JSONObject json = new JSONObject();;
		String [] tokens = null;
		JSONArray list = null;
		for(Map.Entry<String, Object> entry : paramsMap.entrySet()){
			value = entry.getValue();
			
			if(value != null && value instanceof HashMap){
				json.put(entry.getKey(), recursicePayloadConstruction((Map<String, Object>) value, tenantId));	
			}else{
				tokens = ((String)value).split(":`:");
				if(tokens.length >1) {
					list = new JSONArray();
					for (int i = 0; i < tokens.length; i++) {
						list.add(tokens[i]);
					}
					json.put(entry.getKey(), list);
				}else{
					json.put(entry.getKey(), value);
				}
				json.put(entry.getKey(), value);
			}
		}
		return json;
	}
	
	public static String getJsonFromMap(Map<String, Object> paramsMap) {
		JSONObject filtersByJson = new JSONObject();
		Object value = null;
		String [] tokens = null;
		JSONArray list = null;
		JSONObject json = new JSONObject();;
		for(Map.Entry<String, Object> entry : paramsMap.entrySet()){
			value = entry.getValue();
			
			if(value != null ){
				tokens = ((String)value).split(":`:");
				if(tokens.length >1) {
					list = new JSONArray();
					for (int i = 0; i < tokens.length; i++) {
						list.add(tokens[i]);
					}
					json.put(entry.getKey(), list);
				}else{
					json.put(entry.getKey(), value);
				}
			}
		}
		return json.toString();
	}
	
	/*public static String getAppointmentTime(String date, String time, String timeZone, Config config){

        Date woDate = ISODate.parse(date, ISODate.ISODateFormat, timeZone);
        Date  assignmentDate = null;
        String timeComponent = "";
        String dueDate = "";
        DateTimeFormatter parseFormat = new DateTimeFormatterBuilder().appendPattern(ISODate.TIME_FORMAT).toFormatter();
        LocalTime localTime = LocalTime.parse(time, parseFormat);
        
        try{
        	assignmentDate  = DateUtils.resetTime(woDate, new TimeTemplate(localTime.getHourOfDay(), localTime.getMinuteOfHour(), 00), timeZone);
            dueDate = ISODate.toString(assignmentDate,ISODate.ISODateFormat, timeZone);
            
        }catch (Exception e){
        	log.info("Error while converting time: " + time);
        }
        return dueDate;
    }*/
	
	/*public static String getAssignmentTime(String date, String time, String timeZone){

        Date woDate = ISODate.parse(date, ISODate.ISODateFormat, timeZone);
        Date  assignmentDate = null;
        String timeComponent = "";
        String dueDate = "";
        try{
    		if(time != null && time.trim().length() > 0)
            {
    			if (time.contains("AM") || time.contains("PM")
    					|| time.contains("p.m.") || time.contains("a.m.")) {

    				if (time.contains("p.m.") || time.contains("a.m.")) {
    					if (time.contains("p.m.")) {
    						String startTimePM = time.split(" ")[0];
    						time = startTimePM + " " + "PM";
    					}
    					if (time.contains("a.m.")) {
    						String startTimeAM = time.split(" ")[0];
    						time = startTimeAM + " " + "AM";
    					}
    				}
    				time = ISODate.convertBetweenFormats(time, ISODate.TIME_FORMAT, ISODate.TIME_FORMAT_24HR);
    			}
    		}
        }catch(Exception e){
        	log.info("Error while converting time from AM to Milatary time: " + time);
        	e.printStackTrace();
        }
        if(time != null && time.trim().length() > 0)
        {
            if (time.trim().length() > 5) {
                woDate = DateUtils.addDays(woDate,1,timeZone);
                timeComponent = time.substring(time.length()-5);
            } else {
                timeComponent = time; 
            }
        }
       
        try{
        	String buf[] = timeComponent.split(":");
            if(buf.length == 2)
            {
                Integer hours = Integer.parseInt(buf[0]);
                Integer mins = Integer.parseInt(buf[1]);
                assignmentDate  = DateUtils.resetTime(woDate, new TimeTemplate(hours, mins, 00), timeZone);
                dueDate = ISODate.toString(assignmentDate,ISODate.ISODateFormat, timeZone);
            }
            
        }catch (Exception e){
        	log.info("Error while converting time: " + time);
        }
        return dueDate;
    }
	*/
	public static String getAppintmentEndDate(String earliestStartDateString,String estimatedTimeToComplete,String estimatedTimeUnit,String timeZone){

        Date woDate = ISODate.parse(earliestStartDateString, ISODate.ISODateFormat, timeZone);
        String dueDate = "";
        Long endTime  = woDate.getTime();
        if(woDate != null)
        {
        	Double completionTime = Double.parseDouble(estimatedTimeToComplete);
        	Double addTime = 0.0;
        	switch(estimatedTimeUnit){
        	case "MINUTES" :
        		addTime = completionTime * 60 * 1000;
        		break;
        	case "HOURS" :
        		addTime = completionTime * 60 * 60 * 1000;
        		
        		break;	
        	}
        	endTime = endTime + addTime.longValue();
        	Date endDate = new Date(endTime);
        	dueDate = ISODate.toString(endDate,ISODate.ISODateFormat, timeZone);
        }
        
        return dueDate;
    }

	public static String getJobNameandSummary(String name, String date, String month, String monthYear){

        int count = 0;
        while(name !=null && (name.toLowerCase().contains("<date>") || name.toLowerCase().contains("<month>") || name.toLowerCase().contains("<month-year>")) && count < 10)
        {
        	count ++;
        	name = name.replace("<Date>", date);
        	name = name.replace("<Month>", month);
        	name = name.replace("<Month-Year>", monthYear);
        	
        	name = name.replace("<date>", date);
        	name = name.replace("<month>", month);
        	name = name.replace("<month-year>", monthYear);
        }
        return name;
    }
	
	/*public static FilterDTO constructFilterForOperatorBasedPrompts(String key, String value, Boolean ISOFormat){
		return constructFilterForOperatorBasedPrompts(key, value, ISOFormat, ISODate.DEFAULT_DATE_FORMAT);
	}*/
	/*public static FilterDTO constructFilterForOperatorBasedPrompts(String key, String value, Boolean ISOFormat, String inputDataFormat){
		  FilterDTO filter = null;
		  if(key != null && value != null){
			  String[] values = value.split(ResourceURLs.PROMPT_DELIMITER);
			  if(values != null && values.length >= 2){
				  String operator = values[0];
				  String value1 = values[1];
				  String value2 = "";
				  if(values.length == 3)
					  value2 = values[2];
				  log.info( "Case operator : " + operator);
				  if(!"".equals(value1)  || !"".equals(value2)){
					  if("Between".equalsIgnoreCase(operator) && "".equals(value1)){
						  operator = "Before";
					  	  value1 = value2;
					  }else if("Between".equalsIgnoreCase(operator) && "".equals(value2)){
						  operator = "After";
					  }
					  filter = new FilterDTO();
					  filter.setAttribbuteName(key);
					  
					  if("Date Equal To".equalsIgnoreCase(operator)){
						  filter.setOperator("BETWEEN");
					  }else if("Equal To".equalsIgnoreCase(operator)){
						  filter.setOperator("EQ_CASE_SENSITIVE");
					  }else if("After".equalsIgnoreCase(operator)){
						  filter.setOperator("GT");
					  }else if("Before".equalsIgnoreCase(operator)){
						  filter.setOperator("LT");
					  }else if("Between".equalsIgnoreCase(operator)){
						  filter.setOperator("BETWEEN");
					  }
					  if(ISOFormat){
						  String filtervalue=new WorkOrderDAOImpl().dateConversionWithFormat(value1,inputDataFormat,ISODate.ISODateFormat,DateUtils.UTC_TIME_ZONE,"");
						  //filter.addValue(ISODate.convertFormat(value1, ISODate.DEFAULT_DATE_FORMAT, DateUtils.UTC_TIME_ZONE, DateUtils.UTC_TIME_ZONE, ISODate.ISODateFormat, "", 0));
						  filter.addValue(filtervalue);
					  }
					  else
						  filter.addValue(value1);
					  if("Date Equal To".equalsIgnoreCase(operator)){
						  String filtervalue=new WorkOrderDAOImpl().dateConversionWithFormat(value1,inputDataFormat,ISODate.ISODateFormat,DateUtils.UTC_TIME_ZONE,"", 1);
						  //filter.addValue(ISODate.convertFormat(value1, ISODate.DEFAULT_DATE_FORMAT, DateUtils.UTC_TIME_ZONE, DateUtils.UTC_TIME_ZONE, ISODate.ISODateFormat, "", 0));
						  filter.addValue(filtervalue);
					  }else if("Between".equalsIgnoreCase(operator)){
						  if(ISOFormat){
							  String filtervalue=new WorkOrderDAOImpl().dateConversionWithFormat(value2,inputDataFormat,ISODate.ISODateFormat,DateUtils.UTC_TIME_ZONE,"");
							 // filter.addValue(ISODate.convertFormat(value2, ISODate.DEFAULT_DATE_FORMAT, DateUtils.UTC_TIME_ZONE, DateUtils.UTC_TIME_ZONE, ISODate.ISODateFormat, "", 0));
							  filter.addValue(filtervalue);
						  }
						  else
							  filter.addValue(value2);
					  }
					  
				  }
			  }
		  }
		  return filter;
	  }*/
	
	public static String getUserSpecificUrl(String url, String userId)
	{
		if(url == null || url.trim().length() == 0)
		{
			return url;
		}
		else
		{
			String buf = "";
			//url = "https://htmobileuat.kloudgin.com/ESCloud/DownloadImageServlet?downloadType=stream&requestType=WriteBackImages&installId=98&images=MWO00768-2_admin_workOrder.pdf&userId=1317";
			String split[] = url.split("&");
			if(split != null && split.length > 0)
			{
				for(String str : split)
				{
					if(str.startsWith("userId")){
						String userSplit[] = str.split("=");
						if(userSplit.length == 2){
							buf = buf + "&userId=" + userId;
						}else{
							buf = buf + "&" + str;
						}
					}else{
						buf = buf + "&" + str;
					}
				}
			}
			return buf.substring(1);
		}
	}
	
	//added New Method To Convert Input Stream to String
		public static String createStringFromInputStream(InputStream is) {
			BufferedReader br = null;
			  StringBuilder sb = new StringBuilder();
			  String output=null;
			  String line=null;
			  try {

			   br = new BufferedReader(new InputStreamReader(is));
			   while ((line = br.readLine()) != null) {
			    sb.append(line);
			   }
			   output=sb.toString();

			  } catch (IOException e) {
			   e.printStackTrace();
			  } finally {
			   if (br != null) {
			    try {
			     br.close();
			    } catch (IOException e) {
			     e.printStackTrace();
			    }
			   }
			  }

			return output;
		}

	public static String getServerURL(Config config) {
		String serverUrl = config.getAttribute1();
		log.info( "serverUrl :"+serverUrl);
		if (serverUrl == null || serverUrl.trim().length() == 0) {
			serverUrl = ResourceURLs.profileUrl;
		}
		if (!serverUrl.startsWith("http"))
			serverUrl = "http://" + serverUrl + "/ESCloud/";
		log.info( "serverUrl :"+serverUrl);
		
		return serverUrl;
		
	}
	
	public static String replaceAllNewLines(String input)
	{
	 if(input != null && !input.isEmpty())
	  input = input.replaceAll("\\r?\\n", System.getProperty("line.separator"));
	 return input;
	}
	
	public static String getQueryParamFromCriteriaWithGroupby(FilterCriteria filterCriteria, Map<String, String> sortByMap,List<String> projectByList, GroupByOperation groupFields, Integer limit, Config config) {
		JSONObject queryParamObj = new JSONObject();
		JSONObject sortByJson = new JSONObject();
		String value = null;
		JSONArray projectBy = new JSONArray();
		
		if(filterCriteria != null){
			FilterDTO filter = new FilterDTO();
			filter.setAttribbuteName("tenantId");
			filter.setOperator("IN");
			filter.addValue(ResourceURLs.getTenantId(config));
			
			filterCriteria.addFilter(filter);
			queryParamObj.put("filterBy", filterCriteria);
		}
		if(sortByMap != null && sortByMap.size() > 0){
			for(Map.Entry<String, String> entry : sortByMap.entrySet()){
				value = entry.getValue();
				if(value != null){
					sortByJson.put(entry.getKey(), value);
				}
			}
			queryParamObj.put("sortBy", sortByJson);
		}
		
		if(projectByList != null && projectByList.size() > 0){
			for(String column :projectByList){
				if(column != null){
					projectBy.add(column);
				}
			}
			queryParamObj.put("projectBy", projectBy);
		}
		if(limit != null)
			queryParamObj.put("limit", limit);
		else
			queryParamObj.put("limit", ResourceURLs.limit500);
		
		
		if(groupFields != null){
			if(groupFields.validate()){
				JSONArray groupBy = new JSONArray();
				JSONArray aggFunctions=new JSONArray();
				JSONArray applyOn=new JSONArray();
				JSONArray aggAliases=new JSONArray();
		                	
				for(String column :groupFields.getGroupBy()){
					if(column != null){
						groupBy.add(column);
					}
				}
				groupBy.add("tenantId");

				for(String column :groupFields.getGroupMethod()){
					if(column != null){
						aggFunctions.add(column);
					}
				}
				
				for(String column :groupFields.getGroupAlias()){
					if(column != null){
						aggAliases.add(column);
					}
				}
				
				for(String column :groupFields.getGroupColumn()){
					if(column != null){
						applyOn.add(column);
					}
				}
				
				queryParamObj.put("groupBy", groupBy);
		        queryParamObj.put("aggFunctions", aggFunctions);
		        queryParamObj.put("applyOn", applyOn);
		        queryParamObj.put("aggAliases", aggAliases);
			}
			else{
				log.info( "Group by Fields validation failed. Please check if any of the below conditions failed.");
			}
		}
		
		return queryParamObj.toString();
	}
	public static String getQueryParamFromCriteriaWithEntityProjectBy(FilterCriteria filterCriteria, Map<String, String> sortByMap,List<String> projectByList, List<EntityProjectBy> entityGroup, Integer limit, Config config) {
		JSONObject queryParamObj = new JSONObject();
		JSONObject sortByJson = new JSONObject();
		String value = null;
		JSONArray projectBy = new JSONArray();
		JSONArray entityProjectBy = new JSONArray();
		JSONObject finalEntity = new JSONObject();
		
		if(filterCriteria != null){
			FilterDTO filter = new FilterDTO();
			filter.setAttribbuteName("tenantId");
			filter.setOperator("IN");
			filter.addValue(ResourceURLs.getTenantId(config));
			
			filterCriteria.addFilter(filter);
			queryParamObj.put("filterBy", filterCriteria);
		}
		if(sortByMap != null && sortByMap.size() > 0){
			for(Map.Entry<String, String> entry : sortByMap.entrySet()){
				value = entry.getValue();
				if(value != null){
					sortByJson.put(entry.getKey(), value);
				}
			}
			queryParamObj.put("sortBy", sortByJson);
		}
		
		if(projectByList != null && projectByList.size() > 0){
			for(String column :projectByList){
				if(column != null){
					projectBy.add(column);
				}
			}
			queryParamObj.put("projectBy", projectBy);
		}
		if(limit != null)
			queryParamObj.put("limit", limit);
		else
			queryParamObj.put("limit", ResourceURLs.limit500);
		
		if (entityGroup!=null && entityGroup.size()>0) {
			for (EntityProjectBy object : entityGroup) {
				if (object.getEntityName()!=null) {
					JSONObject entity = new JSONObject();
					if (object.getFilterCriteria()!=null) {
						FilterCriteria objFilterCriteia = new FilterCriteria();
						FilterDTO filter = new FilterDTO();
						filter.setAttribbuteName("tenantId");
						filter.setOperator("IN");
						filter.addValue(ResourceURLs.getTenantId(config));
						objFilterCriteia.addFilter(filter);
						entity.put("filterBy", objFilterCriteia);
					}
					if (object.getSortBy()!=null) {
						sortByJson = new JSONObject();
						for(Map.Entry<String, String> entry : object.getSortBy().entrySet()){
							value = entry.getValue();
							if(value != null){
								sortByJson.put(entry.getKey(), value);
							}
						}
						entity.put("sortBy", sortByJson);
					}
					if (object.getProjectionBy()!=null) {
						projectBy = new JSONArray();
						for(String column : object.getProjectionBy()){
							if(column != null){
								projectBy.add(column);
							}
						}
						entity.put("projectBy", projectBy);
					}
					finalEntity.put(object.getEntityName(), entity);
					entityProjectBy.add(finalEntity);
				}
			}
			queryParamObj.put("entityProjectBy", entityProjectBy);
		}
		
		return queryParamObj.toString();
	}
	
	/**
	 * BS SERVICE
	 * @param inputParams
	 * @param resourceURL
	 * @param config
	 * @return
	 */
	@SuppressWarnings("deprecation")
	public static JsonObject callPOSTAPIWithQuery(Map<String, String> inputParams, String resourceURL, Config config) {
		String paramsPayload = DocumentFactory.getInputPayloadFromMapDirectly(inputParams, config,
				AppConstants.METHOT_POST);
		log.info( "Resource URL : " + config.getUrl() + resourceURL);
		log.info(
				"input payload for postOrPutPickupTransaction" + paramsPayload);
		try {
			paramsPayload = URLEncoder.encode(paramsPayload, "utf-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		JsonObject jsonResponse = APICalling.callPOSTOrPUTAPI(
				config.getUrl() + resourceURL + AppConstants.QUERY_APPENDER + paramsPayload, "",
				"" + config.getTenantId(), AppConstants.METHOT_POST, config.getToken());
		return jsonResponse;
	}
	
	@SuppressWarnings("deprecation")
	public static JsonObject callPUTAPIWithQuery(Map<String, String> inputParams, String resourceURL, Config config) {
		String paramsPayload = DocumentFactory.getInputPayloadFromMapDirectly(inputParams, config,
				AppConstants.METHOD_PUT);
		log.info( "Resource URL : " + config.getUrl() + resourceURL);
		log.info(
				"input payload for postOrPutPickupTransaction" + paramsPayload);
		try {
			paramsPayload = URLEncoder.encode(paramsPayload, "utf-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		JsonObject jsonResponse = APICalling.callPOSTOrPUTAPI(
				config.getUrl() + resourceURL + AppConstants.QUERY_APPENDER + paramsPayload, "",
				"" + config.getTenantId(), AppConstants.METHOD_PUT, config.getToken());
		return jsonResponse;
	}
	
	@SuppressWarnings("deprecation")
	public static JsonObject callPOSTAPIWithQuery1(Map<String, Object> inputParams, String resourceURL, Config config) {
		String paramsPayload = DocumentFactory.getInputPayloadFromMap(inputParams, config,
				AppConstants.METHOT_POST);
		log.info( "Resource URL : " + config.getUrl() + resourceURL);
		log.info(
				"input payload for postOrPutPickupTransaction" + paramsPayload);
		try {
			paramsPayload = URLEncoder.encode(paramsPayload, "utf-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		JsonObject jsonResponse = APICalling.callPOSTOrPUTAPI(
				config.getUrl() + resourceURL + AppConstants.QUERY_APPENDER + paramsPayload, "",
				"" + config.getTenantId(), AppConstants.METHOT_POST, config.getToken());
		return jsonResponse;
	}
	
	
	/**
	 * BS SERVICE
	 * @param resource
	 * @param fc
	 * @param sortBy
	 * @param config
	 * @return
	 */
	public static JsonObject getOutputFromFilterCriteria(String resource, FilterCriteria fc, Map<String, String> sortBy, List<String> projectionList,Integer limit,Config config) {
		
		String queryParam = DocumentFactory.getQueryParamFromCriteria(fc,sortBy,projectionList,limit,config);
		if (queryParam != null && !queryParam.isEmpty()) {
			try {
				resource = resource + AppConstants.QUERY_APPENDER + URLEncoder.encode(queryParam, "utf-8");
			} catch (UnsupportedEncodingException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		log.info( "RESOURCE URL >> " + config.getUrl() + resource);
		JsonObject crewOuput = APICalling.callGETAPI(config.getUrl() + resource,
				config.getTenantId().toString(), config.getToken());
		return crewOuput;
	}

	
	/**
	 * This method is to get a input map from dynamic writeback 
	 * @param queId accepts questions with ; seperated
	 * @param actualAnswers accepts answers whith ; seperated
	 * @param config accepts config object for logging purpose
	 * @return returns a map contains question as key and answer of that question as value
	 */
	public static Map<String, String> getDWInputMap(String queId, String actualAnswers, Config config) {
		Map<String, String> inputParams = new HashMap<>();
		if(queId!=null && !queId.isEmpty())
		{
			String[] questions= queId.split(AppConstants.DW_SPLIT_OPERATOR);
			String[] answers= actualAnswers.split(AppConstants.DW_SPLIT_OPERATOR);
			for (int i = 0; i < questions.length; i++) {
				if (i>answers.length-1) {
					inputParams.put(questions[i], "");
				}else {
					inputParams.put(questions[i], answers[i]);
				}
				
			}
		}
		return inputParams;
	}
	private static JSONArray constructContractLinesJson(List<String> contractLines){
		JSONArray multipleReadingsJsonArray = new JSONArray();
		JSONObject jsonObj = null;
		for(String contractLineId : contractLines){
			jsonObj = new JSONObject();
			jsonObj.put("id", contractLineId);
			multipleReadingsJsonArray.add(jsonObj);
		}
		return multipleReadingsJsonArray;
	}
	
	public static String getQueryParamFromCriteriaGetList(FilterCriteria filterCriteria, Map<String, String> sortByMap, List<String> projectByList, Integer limit, Config config) {
        JSONObject filtersByJson = new JSONObject();
        JSONObject queryParamObj = new JSONObject();
        JSONObject sortByJson = new JSONObject();
        String value = null;
        JSONArray projectBy = new JSONArray();
        if(filterCriteria != null){
            FilterDTO filter = new FilterDTO();
            filter.setAttribbuteName("tenantId");
            filter.setOperator("IN");
            if(config.getExternalTenant() != null && !"".equals(config.getExternalTenant()))
            {
                filter.addValue(Integer.parseInt(config.getExternalTenant()));
            }else{
                filter.addValue(ResourceURLs.defaultFSMTenant);
            }
            
            filterCriteria.addFilter(filter);
            queryParamObj.put("filterBy", filterCriteria);
        }
        if(sortByMap != null && sortByMap.size() > 0){
            for(Map.Entry<String, String> entry : sortByMap.entrySet()){
                value = entry.getValue();
                if(value != null){
                    sortByJson.put(entry.getKey(), value);
                }
            }
            queryParamObj.put("sortBy", sortByJson);
        }
        if(projectByList != null && projectByList.size() > 0){
            for(String column :projectByList){
                if(column != null){
                    projectBy.add(column);
                }
            }
            queryParamObj.put("projectBy", projectBy);
        }
        if(limit != null)
            queryParamObj.put("limit", limit);
        
        
        filtersByJson.put("query", queryParamObj);
        String output=filtersByJson.toString();
        output=output.replaceAll("\\\\\\\\\\\\\\\\", "\\\\\\\\");
        return output;    
    }
	
	public static String getQueryParamFromCriteriaForSearch(FilterCriteria filterCriteria, Map<String, String> sortByMap, List<String> projectByList, Integer limit,String textSearch, Config config) {
		JSONObject queryParamObj = new JSONObject();
		JSONObject sortByJson = new JSONObject();
		String value = null;
		JSONArray projectBy = new JSONArray();
		if(filterCriteria != null){
			FilterDTO filter = new FilterDTO();
			filter.setAttribbuteName("tenantId");
			filter.setOperator("IN");
			if(config.getExternalTenant() != null && !"".equals(config.getExternalTenant()))
			{
				filter.addValue(Integer.parseInt(config.getExternalTenant()));
			}else{
				filter.addValue(ResourceURLs.defaultFSMTenant);
			}
			
			filterCriteria.addFilter(filter);
			queryParamObj.put("filterBy", filterCriteria);
		}
		if(sortByMap != null && sortByMap.size() > 0){
			for(Map.Entry<String, String> entry : sortByMap.entrySet()){
				value = entry.getValue();
				if(value != null){
					sortByJson.put(entry.getKey(), value);
				}
			}
			queryParamObj.put("sortBy", sortByJson);
		}
		if(projectByList != null && projectByList.size() > 0){
			for(String column :projectByList){
				if(column != null){
					projectBy.add(column);
				}
			}
			queryParamObj.put("projectBy", projectBy);
		}
		if(limit != null)
			queryParamObj.put("limit", limit);
		if(textSearch != null && textSearch.trim().length() > 0)
			queryParamObj.put("match", textSearch);
		return queryParamObj.toString();
	}

	
	
}
