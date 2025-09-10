package com.es.surfbi.dto;

import java.util.ArrayList;
import java.util.List;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

public class FilterCriteria{
	private List<FilterDTO> filters = null;

	public List<FilterDTO> getFilters() {
		return filters;
	}

	public void setFilters(List<FilterDTO> filters) {
		this.filters = filters;
	}
	
	public void addFilter(FilterDTO filter) {
		if(filters == null)
			filters = new ArrayList<FilterDTO>();
		this.filters.add(filter);
	}
	public void removeFilter(FilterDTO filter) {
		if(filters == null)
			filters = new ArrayList<FilterDTO>();
		this.filters.remove(filter);
	}
	public JSONObject toJson(){
		//JSONObject filterCriteriaJson = new JSONObject();
		JSONObject filterBy = new JSONObject();
		
		if(this.filters != null && this.filters.size() > 0){
			for (FilterDTO filter : filters) {
				// Construct the JSON for value
				if(filter.getOperator() != null && ("IN".equalsIgnoreCase(filter.getOperator()) 
						|| "NIN".equalsIgnoreCase(filter.getOperator())
						|| "BETWEEN".equalsIgnoreCase(filter.getOperator())
						|| "DATEBETWEEN".equalsIgnoreCase(filter.getOperator()))){
					JSONArray values = new JSONArray();
					if(filter.getValues() != null){
						for(Object value : filter.getValues())
							values.add(value);	
					}
					JSONObject attribute = new JSONObject();
					attribute.put("list", values);
					attribute.put("op", filter.getOperator());
					filterBy.put(filter.getAttribbuteName(), attribute);
				}else if(filter.getOperator() != null && ("EQ_PATTERN".equalsIgnoreCase(filter.getOperator()))){
					JSONObject attribute = new JSONObject();
					String value = (String) filter.getValues().get(0);
					/*if(value !=null){
						 value = value.replaceAll("\\\\", "\\\\\\");
						 value = value.replaceAll("\\.", "\\\\.");
					     value = value.replaceAll("\\^", "\\\\^");
					     
					     value = value.replaceAll("\\$", "\\\\$");
					     value = value.replaceAll("\\*", "\\\\*");

					     value = value.replaceAll("\\+", "\\\\+");
					     value = value.replaceAll("\\?", "\\\\?");
					     
					     value = value.replaceAll("\\(", "\\\\(");
					     value = value.replaceAll("\\)", "\\\\)");
					     
					     value = value.replaceAll("\\[", "\\\\[");
					     value = value.replaceAll("\\|", "\\\\|");
					    
					     
					     value = value.replaceAll("\\{", "\\\\{");
					     value = value.replaceAll("\\}", "\\\\}");
					}
*/					attribute.put("value", value);
					attribute.put("op", filter.getOperator());
					filterBy.put(filter.getAttribbuteName(), attribute);
				}else if(filter.getOperator() != null && (("OR".equalsIgnoreCase(filter.getOperator())) 
						|| ("AND".equalsIgnoreCase(filter.getOperator())))){
					//JSONObject attribute = new JSONObject();
					
					JSONArray values = new JSONArray();
					if(filter.getValues() != null){
						for(Object value : filter.getValues())
						{
							if(value instanceof FilterDTO)
							{
								FilterDTO dto = (FilterDTO)value;
								//JSONObject localfilter = new JSONObject();
								//localfilter.put(dto.getAttribbuteName(), getFilterDTOJson(dto));
								values.add(getFilterDTOJson(dto));
							}
						}
						
					}
					filterBy.put(filter.getOperator(), values);
				}
				else{
					JSONObject attribute = new JSONObject();
					attribute.put("value", filter.getValues().get(0));
					attribute.put("op", filter.getOperator());
					filterBy.put(filter.getAttribbuteName(), attribute);
				}
			}
			//filterCriteriaJson.put("filterBy", filterBy);
		}
		return filterBy;
	}
	
	public JSONObject getFilterDTOJson(FilterDTO filter)
	{
		JSONObject filterBy = new JSONObject();
		JSONObject attribute = new JSONObject();

		if(filter.getOperator() != null && ("IN".equalsIgnoreCase(filter.getOperator()) 
				|| "NIN".equalsIgnoreCase(filter.getOperator())
				|| "BETWEEN".equalsIgnoreCase(filter.getOperator())
				|| "DATEBETWEEN".equalsIgnoreCase(filter.getOperator()))){
			JSONArray values = new JSONArray();
			if(filter.getValues() != null){
				for(Object value : filter.getValues())
					values.add(value);	
			}
			attribute.put("list", values);
			attribute.put("op", filter.getOperator());
			filterBy.put(filter.getAttribbuteName(), attribute);
		}else if(filter.getOperator() != null && ("EQ_PATTERN".equalsIgnoreCase(filter.getOperator()))){
			String value = (String) filter.getValues().get(0);
			/*if(value !=null){
				 value = value.replaceAll("\\\\", "\\\\\\");
				 value = value.replaceAll("\\.", "\\\\.");
			     value = value.replaceAll("\\^", "\\\\^");
			     
			     value = value.replaceAll("\\$", "\\\\$");
			     value = value.replaceAll("\\*", "\\\\*");

			     value = value.replaceAll("\\+", "\\\\+");
			     value = value.replaceAll("\\?", "\\\\?");
			     
			     value = value.replaceAll("\\(", "\\\\(");
			     value = value.replaceAll("\\)", "\\\\)");
			     
			     value = value.replaceAll("\\[", "\\\\[");
			     value = value.replaceAll("\\|", "\\\\|");
			    
			     
			     value = value.replaceAll("\\{", "\\\\{");
			     value = value.replaceAll("\\}", "\\\\}");
			}*/
			attribute.put("value", value);
			attribute.put("op", filter.getOperator());
			filterBy.put(filter.getAttribbuteName(), attribute);
		}else if(filter.getOperator() != null && (("OR".equalsIgnoreCase(filter.getOperator())) 
				|| ("AND".equalsIgnoreCase(filter.getOperator())))){
			
			
			JSONArray values = new JSONArray();
			if(filter.getValues() != null){
				for(Object value : filter.getValues())
				{
					if(value instanceof FilterDTO)
					{
						FilterDTO dto = (FilterDTO)value;
						//JSONObject localfilter = new JSONObject();
						//localfilter.put(dto.getAttribbuteName(), getFilterDTOJson(dto));
						values.add(getFilterDTOJson(dto));
					}
				}
				
			}
			filterBy.put(filter.getOperator(), values);
		}else{
			attribute.put("value", filter.getValues().get(0));
			attribute.put("op", filter.getOperator());
			filterBy.put(filter.getAttribbuteName(), attribute);
		}
	return filterBy;
	}
	
	@Override
	public String toString() {/*
		String filterCriteria = null;
		
		if(this.filters != null && this.filters.size() > 0){
			JSONObject filterCriteriaJson = new JSONObject();
			JSONObject filterBy = new JSONObject();
			for (FilterDTO filter : filters) {
				// Construct the JSON for value
				if(filter.getOperator() != null && ("IN".equalsIgnoreCase(filter.getOperator()) || "NIN".equalsIgnoreCase(filter.getOperator()))){
					JSONArray values = new JSONArray();
					if(filter.getValues() != null){
						for(String value : filter.getValues())
							values.add(value);	
					}
					JSONObject attribute = new JSONObject();
					attribute.put("list", values);
					attribute.put("op", filter.getOperator());
					filterBy.put(filter.getAttribbuteName(), attribute);
				}else{
					JSONObject attribute = new JSONObject();
					attribute.put("value", filter.getValues().get(0));
					attribute.put("op", filter.getOperator());
					filterBy.put(filter.getAttribbuteName(), attribute);
				}
			}
			filterCriteriaJson.put("filterBy", filterBy);
			filterCriteria = filterCriteriaJson.toString();
		}
		return filterCriteria;
	*/return toJson().toString();
		}
	
	public static void main(String[] args) {
		List<FilterDTO> filters = new ArrayList<FilterDTO>();
		FilterDTO filter = new FilterDTO();
		filters.add(filter);
		filter.setAttribbuteName("logicalPriority");
		filter.setOperator("EQ");
		filter.addValue("P3");
		
		FilterDTO filter1 = new FilterDTO();
		filter1.setAttribbuteName("contractId");
		filter1.setOperator("EQ");
		filter1.addValue("123");
		
		FilterDTO filter2 = new FilterDTO();
		filter2.setAttribbuteName("refContractId");
		filter2.setOperator("EQ");
		filter2.addValue("123");
		
		filter = new FilterDTO();
		filter.setOperator("or");
		filter.addValue(filter2);
		filter.addValue(filter1);
		filters.add(filter);
		
		FilterCriteria filtercr = new FilterCriteria();
		filtercr.setFilters(filters);
		
	}
}
