package com.es.surfbi.dto;

import java.io.Serializable;

public class ProjectTypeDTO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 358002983899682630L;
	
	public int getProjectTypeId() {
		return projectTypeId;
	}

	public void setProjectTypeId(int projectTypeId) {
		this.projectTypeId = projectTypeId;
	}

	public String getProjctType() {
		return projctType;
	}

	public void setProjctType(String projctType) {
		this.projctType = projctType;
	}

	private int projectTypeId = 0;
	
	private String projctType = null;
	
	

}
