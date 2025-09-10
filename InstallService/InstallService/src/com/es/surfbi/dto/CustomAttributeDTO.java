package com.es.surfbi.dto;

import java.util.ArrayList;
import java.util.List;

import com.es.surfbi.documents.BaseDocument;



public class CustomAttributeDTO extends BaseDocument{

	public String attributeName;
	public String dataType;
	public String actionType;
	public String attributeTag;
	public String attributeValue;
	public String defaultValue;
	public ArrayList<String> listOfValues;
	public String activityTypeId;
	
	  public String entityType;
	  public String controlType;
	  public String isMandatory;
	  public String controlSeq;
	  public String templateName;
	  
	public String getAttributeName() {
		return attributeName;
	}
	public void setAttributeName(String attributeName) {
		this.attributeName = attributeName;
	}
	public String getAttributeTag() {
		return attributeTag;
	}
	public void setAttributeTag(String attributeTag) {
		this.attributeTag = attributeTag;
	}
	public String getEntityType() {
		return entityType;
	}
	public void setEntityType(String entityType) {
		this.entityType = entityType;
	}
	public String getControlType() {
		return controlType;
	}
	public void setControlType(String controlType) {
		this.controlType = controlType;
	}
	public String getIsMandatory() {
		return isMandatory;
	}
	public void setIsMandatory(String isMandatory) {
		this.isMandatory = isMandatory;
	}
	public String getControlSeq() {
		return controlSeq;
	}
	public void setControlSeq(String controlSeq) {
		this.controlSeq = controlSeq;
	}
	public ArrayList<String> getListOfValues() {
		return listOfValues;
	}
	public void setListOfValues(ArrayList<String> listOfValues) {
		this.listOfValues = listOfValues;
	}
	
	public String getActionType() {
		return actionType;
	}
	public void setActionType(String actionType) {
		this.actionType = actionType;
	}
	  
	  public String getTemplateName() {
		return templateName;
	}
	  public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}
}

