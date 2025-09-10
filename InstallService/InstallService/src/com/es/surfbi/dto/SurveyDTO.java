package com.es.surfbi.dto;

public class SurveyDTO {

	private String id = null;
	private String name = null;
	private String status = null;
	private String createdDate = null;
	private String activeUntilDate = null;
	private String responses = null;
	private String templateName = null;
	private String templateId = null;
	private String comments = null;
	private String survyeActiveCount = null;
	private String surveyPublishCount = null;
	private String startDate = null;
	private String  usedInProjectCount = null;
	private String modifiedBy = null;
	private String dmCheck = null;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getActiveUntilDate() {
		return activeUntilDate;
	}
	public void setActiveUntilDate(String activeUntilDate) {
		this.activeUntilDate = activeUntilDate;
	}
	public String getResponses() {
		return responses;
	}
	public void setResponses(String responses) {
		this.responses = responses;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	
	public String getTemplateName() {
		return templateName;
	}
	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}
	
	public String getTemplateId() {
		return templateId;
	}
	public void setTemplateId(String templateId) {
		this.templateId = templateId;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public String getSurveyPublishCount() {
		return surveyPublishCount;
	}
	public String getSurvyeActiveCount() {
		return survyeActiveCount;
	}
	public void setSurveyPublishCount(String surveyPublishCount) {
		this.surveyPublishCount = surveyPublishCount;
	}
	public void setSurvyeActiveCount(String survyeActiveCount) {
		this.survyeActiveCount = survyeActiveCount;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	
	
	public String getModifiedBy() {
		return modifiedBy;
	}
	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
	public String getUsedInProjectCount() {
		return usedInProjectCount;
	}
	public void setUsedInProjectCount(String usedInProjectCount) {
		this.usedInProjectCount = usedInProjectCount;
	}
	public String getDmCheck() {
		return dmCheck;
	}
	public void setDmCheck(String dmCheck) {
		this.dmCheck = dmCheck;
	}
}
