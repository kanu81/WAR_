package com.es.surfbi.dto;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ContentDTO {

	Map<String, List<String>> typeMap = new LinkedHashMap<String, List<String>>();
	Map<String, Map<String, List<String>>> InterActiveMap = new LinkedHashMap<String, Map<String,List<String>>>();
	Map<String, List<String>> InterDisplayMap = new LinkedHashMap<String, List<String>>();
	public Map<String, List<String>> getTypeMap() {
		return typeMap;
	}
	public void setTypeMap(Map<String, List<String>> typeMap) {
		this.typeMap = typeMap;
	}
	public Map<String, Map<String, List<String>>> getInterActiveMap() {
		return InterActiveMap;
	}
	public void setInterActiveMap(Map<String, Map<String, List<String>>> interActiveMap) {
		InterActiveMap = interActiveMap;
	}
	public Map<String, List<String>> getInterDisplayMap() {
		return InterDisplayMap;
	}
	public void setInterDisplayMap(Map<String, List<String>> interDisplayMap) {
		InterDisplayMap = interDisplayMap;
	}
	public void addType(String key, List<String> typeList)
	{
		typeMap.put(key, typeList);
	}
	public void addInterActive(String key, Map<String, List<String>> typeList)
	{
		InterActiveMap.put(key, typeList);
	}
	public void addDisplay(String key, List<String> typeList)
	{
		InterDisplayMap.put(key, typeList);
	}
	
}
