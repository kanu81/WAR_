package com.es.surfbi.dao.impl;

import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.json.JsonArray;
import javax.json.JsonObject;

import org.apache.commons.lang.StringUtils;


import com.es.surfbi.documents.ActivityTypeDocument;
import com.es.surfbi.util.APICalling;
import com.es.surfbi.util.DocumentFactory;
import com.es.surfbi.util.ResourceURLs;
import com.fcs.surfbi.generic.ws.client.dto.Config;

public class ActivityDAOImpl {
	private static final Logger	log	= LoggerFactory.getLogger(ActivityDAOImpl.class);
	public ActivityTypeDocument getActivityType(String activityTypeId, Config config) {
		
		log.info( ">> getActivityType");
		ActivityTypeDocument activityTypeDocument = null;
		try {
			String activityTypeResource = ResourceURLs.activitytype;
			if (!StringUtils.isEmpty(activityTypeResource)) {
				Map<String, String> activityTypeMap = new HashMap<String, String>();
				activityTypeMap.put("_id", activityTypeId);
				String activityTypeParam = DocumentFactory.getQueryParamFromMap(activityTypeMap, null, config);

				if (!StringUtils.isEmpty(activityTypeParam)) {
					activityTypeResource = activityTypeResource + "?query=" + URLEncoder.encode(activityTypeParam,"utf-8");
				}
				JsonObject activityTypeOutput = APICalling.callGETAPI(config.getUrl() + activityTypeResource, config.getTenantId() + "", config.getToken());
				JsonArray activityTypeArray = (JsonArray) activityTypeOutput.get("list");

				if (activityTypeArray != null && activityTypeArray.size() > 0) {
					JsonObject resourceJson = (JsonObject) activityTypeArray.get(0);
					activityTypeDocument = (ActivityTypeDocument) DocumentFactory.createClassObjectFromJson(resourceJson, ActivityTypeDocument.class, config.getTenantId() + "");
				}
			}
		} catch (Exception e) {
		log.error( "Exception occurred while getting the activityType : " + e.getMessage());
		}
		log.info( "<< getActivityType");
		return activityTypeDocument;
	}
}
