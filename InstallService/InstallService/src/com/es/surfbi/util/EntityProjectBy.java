package com.es.surfbi.util;

import java.util.List;
import java.util.Map;



import com.es.surfbi.dto.FilterCriteria;
import com.es.surfbi.enums.EntityName;

public class EntityProjectBy {
	
	private FilterCriteria filterCriteria;
	private Map<String,String> sortBy;
	private List<String> projectionBy;
	private EntityName entityName;
	
	public FilterCriteria getFilterCriteria() {
		return filterCriteria;
	}
	public void setFilterCriteria(FilterCriteria filterCriteria) {
		this.filterCriteria = filterCriteria;
	}
	public Map<String, String> getSortBy() {
		return sortBy;
	}
	public void setSortBy(Map<String, String> sortBy) {
		this.sortBy = sortBy;
	}
	public List<String> getProjectionBy() {
		return projectionBy;
	}
	public void setProjectionBy(List<String> projectionBy) {
		this.projectionBy = projectionBy;
	}
	public EntityName getEntityName() {
		return entityName;
	}
	public void setEntityName(EntityName workorder) {
		this.entityName = workorder;
	}
	
	
}
