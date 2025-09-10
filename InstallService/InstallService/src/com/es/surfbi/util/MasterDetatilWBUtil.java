package com.es.surfbi.util;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import com.es.surfbi.documents.BaseDocument;

import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;

public class MasterDetatilWBUtil {

	public static Map<String, Object> constructPayload(String jsonString, BaseDocument master,
			Map<String, BaseDocument> actionNameDocs, Map<String, String> childPayLoadNamesMap) throws Exception{
		Map<String, Object> payLoadFilters = new HashMap<String, Object>();
		try{
			JSONObject json = (JSONObject) JSONSerializer.toJSON(jsonString);
			Map<String, String> masterParams = getMasterParams(json);
			
			Map<String, Object> userDefined = null;
			Field[] fields = master.getClass().getFields();
			String key = null;
			for (int i = 0; i < fields.length; i++) {
				key = fields[i].getName();
				if (masterParams.containsKey(key) && masterParams.get(key) != null) {
					payLoadFilters.put(key, masterParams.remove(key));
				}
			}
			if (masterParams != null && masterParams.size() > 0) {
				if(masterParams.containsKey("status") && masterParams.get("status") != null)
					payLoadFilters.put("status", masterParams.remove("status") );
				userDefined = new HashMap<String, Object>();
				userDefined.putAll(masterParams);
				payLoadFilters.put("userDefined", userDefined);
			}

			// Construct Child Jsons and Add
			for (Map.Entry<String, BaseDocument> entry : actionNameDocs.entrySet()) {
				ArrayList<Map<String, Object>> childParams = null;
				if(master.getClass().toString().contains("OperationStandardDTO"))
					childParams = getChildActionParams1(json, entry.getKey(),null);
				else
					childParams = getChildActionParams(json, entry.getKey(),null);
				fields = entry.getValue().getClass().getFields();
				List<Map<String, Object>> childPayloadList = new ArrayList<Map<String, Object>>();
				Map<String, Object> childPayload = null;
				for (Map<String, Object> childParam : childParams) {
					childPayload = new HashMap<String, Object>();
					for (int i = 0; i < fields.length; i++) {
						key = fields[i].getName();
						if (childParam.containsKey(key) && childParam.get(key) != null) {
							if((key.equalsIgnoreCase("questionType") || key.equalsIgnoreCase("actionType")) && ((String) childParam.get(key)).equalsIgnoreCase("List of Values"))
								childPayload.put(key, "LOV_BASED");
							else
								childPayload.put(key, (String) childParam.remove(key));
							
						}
					}
					/*if (childParam != null && childParam.size() > 0) {
						userDefined = new HashMap<String, Object>();
						userDefined.putAll(childParam);
						childPayload.put("userDefined", userDefined);
					}*/
					childPayloadList.add(childPayload);
				}
				payLoadFilters.put(childPayLoadNamesMap.get(entry.getKey()), childPayloadList);
			}
				
		}catch(Exception e){
			e.printStackTrace();
		}
		return payLoadFilters;
	}
	
	public static HashMap<String, String> getMasterParams(String jsonText)
	{
		JSONObject json = (JSONObject) JSONSerializer.toJSON(jsonText);
		return getMasterParams(json);
	}
	public static HashMap<String, String> getMasterParams(net.sf.json.JSONObject jsonParernt)
	{
		HashMap<String, String> masterMapParams = new HashMap<String, String>();
		
		net.sf.json.JSONObject jsonMaster = (net.sf.json.JSONObject) jsonParernt.get("writeback");
		net.sf.json.JSONObject columnValues = (net.sf.json.JSONObject)jsonMaster.get("ColumnValues");
		
		Collection<String> keyS = columnValues.keySet();
		Iterator<String> itr = keyS.iterator();
		while (itr.hasNext()) 
		{
			String stringK = (String) itr.next();
			if(!"-9999999".equals(stringK))
				masterMapParams.put(stringK, columnValues.get(stringK).toString());
		}
			return masterMapParams;
	}
	
	public static ArrayList<Map<String, Object>> getChildActionParams(net.sf.json.JSONObject jsonParent, String actionName, Map<String, String> addParentInfo) 
	{
		ArrayList<Map<String, Object>> listComponents = new ArrayList<Map<String,Object>>();
		net.sf.json.JSONObject jsonMaster = (net.sf.json.JSONObject) jsonParent.get("writeback");
		net.sf.json.JSONObject jsonChild = (net.sf.json.JSONObject) jsonMaster.get("childs");
		if(jsonChild != null && jsonChild.get(actionName) instanceof net.sf.json.JSONArray)
		{
			net.sf.json.JSONArray jComponets = (net.sf.json.JSONArray)jsonChild.get(actionName);
			for (int i = 0; i < jComponets.size(); i++) 
			{
				if(jComponets.get(i) instanceof net.sf.json.JSONArray)
				{
					net.sf.json.JSONArray childObjects = (net.sf.json.JSONArray) jComponets.get(i);
					for (int j = 0; j < childObjects.size(); j++) 
					{

						net.sf.json.JSONObject childObject = (net.sf.json.JSONObject) childObjects.get(j);
						net.sf.json.JSONObject childValues = (net.sf.json.JSONObject)childObject.get("ColumnValues");
						
						HashMap<String, Object> componentValues = new HashMap<String, Object>();
						Collection<String> col2 = childValues.keySet();
				    	Iterator<String> itrtr2  = col2.iterator();
				    	while(itrtr2.hasNext())
				    	{
				    		String key1 = itrtr2.next().toString();
				    		if(key1.equalsIgnoreCase("listOfValues"))
				    		{
				    			componentValues.put(key1, ((String)childValues.get(key1)).replace(",", ":`:"));
				    		}
				    		else
				    		{
				    			String repKey = "";
				    			repKey = key1.replace("equipmentId", "opStandardId");
				    			repKey = key1.replace("roleId", "opStandardId");
				    			repKey = key1.replace("toolId", "opStandardId");
				    			repKey = key1.replace("itemId", "opStandardId");
				    			
				    			componentValues.put(repKey, (String)childValues.get(key1));
				    		}
				    		
				    	}
				    	if(addParentInfo != null && addParentInfo.size() > 0){
				    		componentValues.putAll(addParentInfo);
				    	}
				    	listComponents.add(componentValues);
					
					}
				}
				else
				{
					net.sf.json.JSONObject childObject = (net.sf.json.JSONObject) jComponets.get(i);
					net.sf.json.JSONObject childValues = (net.sf.json.JSONObject)childObject.get("ColumnValues");
					
					HashMap<String, Object> componentValues = new HashMap<String, Object>();
					Collection<String> col2 = childValues.keySet();
			    	Iterator<String> itrtr2  = col2.iterator();
			    	while(itrtr2.hasNext())
			    	{
			    		String key1 = itrtr2.next().toString();
			    		if(key1.equalsIgnoreCase("listOfValues"))
			    		{
			    			componentValues.put(key1, ((String)childValues.get(key1)).replace(",", ":`:"));
			    		}
			    		else
			    		{
			    			componentValues.put(key1, (String)childValues.get(key1));
			    		}
			    		
			    	}
			    	if(addParentInfo != null && addParentInfo.size() > 0){
			    		componentValues.putAll(addParentInfo);
			    	}
			    	listComponents.add(componentValues);
				}
					
			}
		}
		
		return listComponents;
	}
	
	public static ArrayList<Map<String, Object>> getChildActionParams1(net.sf.json.JSONObject jsonParent, String actionName, Map<String, String> addParentInfo) 
	{
		ArrayList<Map<String, Object>> listComponents = new ArrayList<Map<String,Object>>();
		net.sf.json.JSONObject jsonMaster = (net.sf.json.JSONObject) jsonParent.get("writeback");
		net.sf.json.JSONObject jsonChild = (net.sf.json.JSONObject) jsonMaster.get("childs");
		if(jsonChild != null && jsonChild.get(actionName) instanceof net.sf.json.JSONArray)
		{
			net.sf.json.JSONArray jComponets = (net.sf.json.JSONArray)jsonChild.get(actionName);
			for (int i = 0; i < jComponets.size(); i++) 
			{
				if(jComponets.get(i) instanceof net.sf.json.JSONArray)
				{
					net.sf.json.JSONArray childObjects = (net.sf.json.JSONArray) jComponets.get(i);
					for (int j = 0; j < childObjects.size(); j++) 
					{

						net.sf.json.JSONObject childObject = (net.sf.json.JSONObject) childObjects.get(j);
						net.sf.json.JSONObject childValues = (net.sf.json.JSONObject)childObject.get("ColumnValues");
						
						HashMap<String, Object> componentValues = new HashMap<String, Object>();
						Collection<String> col2 = childValues.keySet();
				    	Iterator<String> itrtr2  = col2.iterator();
				    	while(itrtr2.hasNext())
				    	{
				    		String key1 = itrtr2.next().toString();
				    		if(key1.equalsIgnoreCase("listOfValues"))
				    		{
				    			componentValues.put(key1, ((String)childValues.get(key1)).replace(",", ":`:"));
				    		}
				    		else
				    		{
				    			String repKey = "";
				    			repKey = key1.replace("equipmentId", "opStandardId");
				    			repKey = repKey.replace("roleId", "opStandardId");
				    			repKey = repKey.replace("toolId", "opStandardId");
				    			repKey = repKey.replace("itemId", "opStandardId");
				    			
				    			componentValues.put(repKey, (String)childValues.get(key1));
				    		}
				    		
				    	}
				    	if(addParentInfo != null && addParentInfo.size() > 0){
				    		componentValues.putAll(addParentInfo);
				    	}
				    	listComponents.add(componentValues);
					
					}
				}
				else
				{
					net.sf.json.JSONObject childObject = (net.sf.json.JSONObject) jComponets.get(i);
					net.sf.json.JSONObject childValues = (net.sf.json.JSONObject)childObject.get("ColumnValues");
					
					HashMap<String, Object> componentValues = new HashMap<String, Object>();
					Collection<String> col2 = childValues.keySet();
			    	Iterator<String> itrtr2  = col2.iterator();
			    	while(itrtr2.hasNext())
			    	{
			    		String key1 = itrtr2.next().toString();
			    		if(key1.equalsIgnoreCase("listOfValues"))
			    		{
			    			componentValues.put(key1, ((String)childValues.get(key1)).replace(",", ":`:"));
			    		}
			    		else
			    		{
			    			String repKey = "";
			    			repKey = key1.replace("equipmentId", "opStandardId");
			    			repKey = repKey.replace("roleId", "opStandardId");
			    			repKey = repKey.replace("toolId", "opStandardId");
			    			repKey = repKey.replace("itemId", "opStandardId");
			    			
			    			componentValues.put(repKey, (String)childValues.get(key1));
			    		}
			    		
			    	}
			    	if(addParentInfo != null && addParentInfo.size() > 0){
			    		componentValues.putAll(addParentInfo);
			    	}
			    	listComponents.add(componentValues);
				}
					
			}
		}
		
		return listComponents;
	}
	
}
