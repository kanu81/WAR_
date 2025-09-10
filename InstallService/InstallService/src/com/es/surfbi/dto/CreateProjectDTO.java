package com.es.surfbi.dto;

import java.io.Serializable;

public class CreateProjectDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private int projectId = 0;
	
	private String projectName = null;
	
	private int projectTypeId = 0;
	
	private String startDate = null;
	
	private String endDate = null;
	
	private String regenerated = null;
	
	private int regeneratedTimes  = 0;
	
	private String instructions  = null;
	
	private int estimatedTimeCompleted = 0;
	
	private String createdBy = null;
	
	private String boxUrl = null;
	
	private int installId = 0;
	
	private String publicAccess = null;

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public int getProjectTypeId() {
		return projectTypeId;
	}

	public void setProjectTypeId(int projectTypeId) {
		this.projectTypeId = projectTypeId;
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

	public String getRegenerated() {
		return regenerated;
	}

	public void setRegenerated(String regenerated) {
		this.regenerated = regenerated;
	}

	public int getRegeneratedTimes() {
		return regeneratedTimes;
	}

	public void setRegeneratedTimes(int regeneratedTimes) {
		this.regeneratedTimes = regeneratedTimes;
	}

	public String getInstructions() {
		return instructions;
	}

	public void setInstructions(String instructions) {
		this.instructions = instructions;
	}

	public int getEstimatedTimeCompleted() {
		return estimatedTimeCompleted;
	}

	public void setEstimatedTimeCompleted(int estimatedTimeCompleted) {
		this.estimatedTimeCompleted = estimatedTimeCompleted;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getBoxUrl() {
		return boxUrl;
	}

	public void setBoxUrl(String boxUrl) {
		this.boxUrl = boxUrl;
	}

	public int getInstallId() {
		return installId;
	}

	public void setInstallId(int installId) {
		this.installId = installId;
	}

	public String getPublicAccess() {
		return publicAccess;
	}

	public void setPublicAccess(String publicAccess) {
		this.publicAccess = publicAccess;
	}
	

}
