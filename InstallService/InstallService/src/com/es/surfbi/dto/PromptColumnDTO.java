package com.es.surfbi.dto;

import java.io.Serializable;

public class PromptColumnDTO implements Serializable{
	
	private static final long serialVersionUID = -6159616400405180516L;

	private String promptColumnId;
	private String promptColumnName;
	private String promptColumnDataType;
	private String promptColumnDefaultValue;
	private boolean isPromptColumnEnabled;
	private boolean isPromptColumnCarryFWD;
	private boolean isFavouritePrompt;
	private boolean isHubandSpokePrompt;
	private boolean includeAllChoices;
	private String constrainedBY;
	private String physicalColumnName;
	private String promptColumnSelectionType;
	private String promptColumnstaticFilter;
	private String sourceEntityColumnId;
	private String sourceEntityId;
	
	
	public String getPromptColumnId() {
		return promptColumnId;
	}
	public void setPromptColumnId(String promptColumnId) {
		this.promptColumnId = promptColumnId;
	}
	public String getPromptColumnName() {
		return promptColumnName;
	}
	public void setPromptColumnName(String promptColumnName) {
		this.promptColumnName = promptColumnName;
	}
	public String getPromptColumnDataType() {
		return promptColumnDataType;
	}
	public void setPromptColumnDataType(String promptColumnDataType) {
		this.promptColumnDataType = promptColumnDataType;
	}
	public String getPromptColumnDefaultValue() {
		return promptColumnDefaultValue;
	}
	public void setPromptColumnDefaultValue(String promptColumnDefaultValue) {
		this.promptColumnDefaultValue = promptColumnDefaultValue;
	}
	public boolean isPromptColumnEnabled() {
		return isPromptColumnEnabled;
	}
	public void setPromptColumnEnabled(boolean isPromptColumnEnabled) {
		this.isPromptColumnEnabled = isPromptColumnEnabled;
	}
	public boolean isPromptColumnCarryFWD() {
		return isPromptColumnCarryFWD;
	}
	public void setPromptColumnCarryFWD(boolean isPromptColumnCarryFWD) {
		this.isPromptColumnCarryFWD = isPromptColumnCarryFWD;
	}
	public boolean isFavouritePrompt() {
		return isFavouritePrompt;
	}
	public void setFavouritePrompt(boolean isFavouritePrompt) {
		this.isFavouritePrompt = isFavouritePrompt;
	}
	public boolean isHubandSpokePrompt() {
		return isHubandSpokePrompt;
	}
	public void setHubandSpokePrompt(boolean isHubandSpokePrompt) {
		this.isHubandSpokePrompt = isHubandSpokePrompt;
	}
	public boolean isIncludeAllChoices() {
		return includeAllChoices;
	}
	public void setIncludeAllChoices(boolean includeAllChoices) {
		this.includeAllChoices = includeAllChoices;
	}
	public String getConstrainedBY() {
		return constrainedBY;
	}
	public void setConstrainedBY(String constrainedBY) {
		this.constrainedBY = constrainedBY;
	}
	public String getPhysicalColumnName() {
		return physicalColumnName;
	}
	public void setPhysicalColumnName(String physicalColumnName) {
		this.physicalColumnName = physicalColumnName;
	}
	public String getPromptColumnSelectionType() {
		return promptColumnSelectionType;
	}
	public void setPromptColumnSelectionType(String promptColumnSelectionType) {
		this.promptColumnSelectionType = promptColumnSelectionType;
	}
	public String getPromptColumnstaticFilter() {
		return promptColumnstaticFilter;
	}
	public void setPromptColumnstaticFilter(String promptColumnstaticFilter) {
		this.promptColumnstaticFilter = promptColumnstaticFilter;
	}
	public String getSourceEntityColumnId() {
		return sourceEntityColumnId;
	}
	public void setSourceEntityColumnId(String sourceEntityColumnId) {
		this.sourceEntityColumnId = sourceEntityColumnId;
	}
	public String getSourceEntityId() {
		return sourceEntityId;
	}
	public void setSourceEntityId(String sourceEntityId) {
		this.sourceEntityId = sourceEntityId;
	}
	
	
	
}
