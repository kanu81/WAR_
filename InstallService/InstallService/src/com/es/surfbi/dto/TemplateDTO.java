package com.es.surfbi.dto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TemplateDTO {

	private String templateName = null;
	private String usedInSurvey = null;
	private String templateId = null;
	private int platform = 1;
	private int item = 1;
	private int title = 1;
	private int productType = 1;
	private int model = 1;
	private int displayFeature = 1;
	private int displayArea = 1;
	private List<QuestionDTO> questionList = null;
	private Map<String, Integer> questionIds = new HashMap<String, Integer>();
	private String type = "template";
	
	public String getTemplateName() {
		return templateName;
	}
	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}
	public String getUsedInSurvey() {
		return usedInSurvey;
	}
	public void setUsedInSurvey(String usedInSurvey) {
		this.usedInSurvey = usedInSurvey;
	}
	public String getTemplateId() {
		return templateId;
	}
	public void setTemplateId(String templateId) {
		this.templateId = templateId;
	}
	public int getPlatform() {
		return platform;
	}
	public void setPlatform(int platform) {
		this.platform = platform;
	}
	public int getItem() {
		return item;
	}
	public void setItem(int item) {
		this.item = item;
	}
	public int getTitle() {
		return title;
	}
	public void setTitle(int title) {
		this.title = title;
	}
	public int getProductType() {
		return productType;
	}
	public void setProductType(int productType) {
		this.productType = productType;
	}
	public int getModel() {
		return model;
	}
	public void setModel(int model) {
		this.model = model;
	}
	public int getDisplayFeature() {
		return displayFeature;
	}
	public void setDisplayFeature(int displayFeature) {
		this.displayFeature = displayFeature;
	}
	public int getDisplayArea() {
		return displayArea;
	}
	public void setDisplayArea(int displayArea) {
		this.displayArea = displayArea;
	}
	public List<QuestionDTO> getQuestionList() {
		return questionList;
	}
	public void setQuestionList(List<QuestionDTO> questionList) {
		this.questionList = questionList;
	}
	
	public Map<String, Integer> getQuestionIds() {
		return questionIds;
	}
	public void setQuestionIds(String key, Integer value) {
		this.questionIds.put(key, value);
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
}
