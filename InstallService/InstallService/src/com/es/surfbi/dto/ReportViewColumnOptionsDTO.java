package com.es.surfbi.dto;

import java.io.Serializable;

public class ReportViewColumnOptionsDTO implements Serializable {
	
	private static final long serialVersionUID = -89352678451865L;
	
	private boolean  isSelected;
	private String  key;
	private String  value;
	
	
	public boolean isSelected() {
		return isSelected;
	}
	public void setSelected(boolean isSelected) {
		this.isSelected = isSelected;
	}
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	public String getValue() {
		return value;
	}
	public void setValue(String value) {
		this.value = value;
	}
	
	
}
