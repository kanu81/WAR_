package com.es.surfbi.dto;

import java.io.Serializable;

public class WritebackActionColumnDTO implements Serializable {
	
	private static final long serialVersionUID = -893520857884525L;
	
	private String id;
	private boolean isEditable;
	private boolean isMandatory;
	
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public boolean isEditable() {
		return isEditable;
	}
	public void setEditable(boolean isEditable) {
		this.isEditable = isEditable;
	}
	public boolean isMandatory() {
		return isMandatory;
	}
	public void setMandatory(boolean isMandatory) {
		this.isMandatory = isMandatory;
	}
}
