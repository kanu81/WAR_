package com.es.surfbi.dto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.es.surfbi.documents.BaseDocument;



public class CrewResourceDTO extends BaseDocument{
	public String crewId;
	public String crewName;
	public String date;
	public String crewLeadName;
	public String crewLeadId;
	public ArrayList<String> resourceIds;
	public ArrayList<HashMap<String, String>> resourceMap;
	
	
	public String getCrewId() {
		return crewId;
	}
	public void setCrewId(String crewId) {
		this.crewId = crewId;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getCrewName() {
		return crewName;
	}
	public void setCrewName(String crewName) {
		this.crewName = crewName;
	}
	public ArrayList<String> getResourceIds() {
		return resourceIds;
	}
	public void setResourceIds(ArrayList<String> resourceIds) {
		this.resourceIds = resourceIds;
	}
	public ArrayList<HashMap<String, String>> getResourceMap() {
		return resourceMap;
	}
	public void setResourceMap(ArrayList<HashMap<String, String>> resourceMap) {
		this.resourceMap = resourceMap;
	}
	
	
	
	
	

}
