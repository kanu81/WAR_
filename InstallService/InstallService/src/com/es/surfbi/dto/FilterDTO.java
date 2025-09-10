package com.es.surfbi.dto;

import java.util.ArrayList;
import java.util.List;

public class FilterDTO {

	private String attribbuteName;
	private List<Object> values = new ArrayList<Object>();
	private String operator;
	
	public String getAttribbuteName() {
		return attribbuteName;
	}
	public void setAttribbuteName(String attribbuteName) {
		this.attribbuteName = attribbuteName;
	}
	public List<Object> getValues() {
		return values;
	}
	public void setValues(List<Object> values) {
		this.values = values;
	}
	public void addValue(Object value) {
		this.values.add(value);
	}
	public String getOperator() {
		return operator;
	}
	public void setOperator(String operator) {
		this.operator = operator;
	}
}
