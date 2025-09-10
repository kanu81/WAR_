package com.es.surfbi.util;

import java.util.List;
import java.util.Map;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class DataParserJSON {
	
	public JSONObject convertFromMap(Map map){
		return new JSONObject(map);
		}
	
	public JSONObject convertFromList(List list){
		JSONObject jsonObject = getJsonFromMyFormObject(list);
		return jsonObject;
	//	return new JSONObject(list);
		}
	
	public static JSONObject getJsonFromMyFormObject(List<Object> list)
	  {
	    JSONObject responseDetailsJson = new JSONObject();
	    JSONArray jsonArray = new JSONArray();

	    for (int i = 0; i < list.size(); i++)
	    {
	      JSONObject formDetailsJson = new JSONObject();
	      formDetailsJson.put("list", list.get(i));
	      jsonArray.add(formDetailsJson);
	    }
	    responseDetailsJson.put("list", jsonArray);
	    return responseDetailsJson;
	  }


}
