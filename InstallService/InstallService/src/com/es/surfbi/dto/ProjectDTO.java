package com.es.surfbi.dto;

import java.io.Serializable;

public class ProjectDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int projectNumber = 0;
	
	private String projectName = null;
	
	private int numberOfStores = 0;
	
	private String completionPercentage = null;
	
	private String createdOn = null;
	
	private String createdBy = null;
	
	private String startDate = null;
	
	private String endDate = null;
	
	private String status = null;
	
	private String instructions = null;
	
	private String boxUrl = null;
	
	private String cycleType = null;
	
	private String boxPublicAccess = null;
	
	private String modifiedBy = null;

	public int getProjectNumber() {
		return projectNumber;
	}

	public void setProjectNumber(int projectNumber) {
		this.projectNumber = projectNumber;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public int getNumberOfStores() {
		return numberOfStores;
	}

	public void setNumberOfStores(int numberOfStores) {
		this.numberOfStores = numberOfStores;
	}

	public String getCompletionPercentage() {
		return completionPercentage;
	}

	public void setCompletionPercentage(String completionPercentage) {
		this.completionPercentage = completionPercentage;
	}

	public String getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(String createdOn) {
		this.createdOn = createdOn;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getInstructions() {
		return instructions;
	}

	public void setInstructions(String instructions) {
		this.instructions = instructions;
	}

	public String getBoxUrl() {
		return boxUrl;
	}

	public void setBoxUrl(String boxUrl) {
		this.boxUrl = boxUrl;
	}

	public String getCycleType() {
		return cycleType;
	}

	public void setCycleType(String cycleType) {
		this.cycleType = cycleType;
	}

	public String getBoxPublicAccess() {
		return boxPublicAccess;
	}

	public void setBoxPublicAccess(String boxPublicAccess) {
		this.boxPublicAccess = boxPublicAccess;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
	
	
	
	

}
