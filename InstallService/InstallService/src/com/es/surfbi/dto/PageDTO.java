package com.es.surfbi.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class PageDTO implements Serializable{
	
	private static final long serialVersionUID = 6260103018062861217L;
	
	private String pageId;
	private String pageGroupName;
	private boolean isRoot;
	private String measureId;
	private String measurePanelTitle;
	private int pagePos;
	private String pageName;
	private boolean hasDrill;
	private boolean isComparisonEnabled;
	private String layout;
	private ArrayList<LinkedReportDTO> linkedReportDTOs;
	private HashMap<String, ReportDTO> reportDTOs;
	
	private ArrayList<String> linkedPromptIds;
	private ArrayList<PromptDTO> linkedPromptDTOs;
	
	
	public String getPageId() {
		return pageId;
	}
	public void setPageId(String pageId) {
		this.pageId = pageId;
	}
	public String getPageGroupName() {
		return pageGroupName;
	}
	public void setPageGroupName(String pageGroupName) {
		this.pageGroupName = pageGroupName;
	}
	public boolean isRoot() {
		return isRoot;
	}
	public void setRoot(boolean isRoot) {
		this.isRoot = isRoot;
	}
	public String getMeasureId() {
		return measureId;
	}
	public void setMeasureId(String measureId) {
		this.measureId = measureId;
	}
	public String getMeasurePanelTitle() {
		return measurePanelTitle;
	}
	public void setMeasurePanelTitle(String measurePanelTitle) {
		this.measurePanelTitle = measurePanelTitle;
	}
	public int getPagePos() {
		return pagePos;
	}
	public void setPagePos(int pagePos) {
		this.pagePos = pagePos;
	}
	public String getPageName() {
		return pageName;
	}
	public void setPageName(String pageName) {
		this.pageName = pageName;
	}
	public boolean isHasDrill() {
		return hasDrill;
	}
	public void setHasDrill(boolean hasDrill) {
		this.hasDrill = hasDrill;
	}
	public boolean isComparisonEnabled() {
		return isComparisonEnabled;
	}
	public void setComparisonEnabled(boolean isComparisonEnabled) {
		this.isComparisonEnabled = isComparisonEnabled;
	}
	public String getLayout() {
		return layout;
	}
	public void setLayout(String layout) {
		this.layout = layout;
	}
	public ArrayList<LinkedReportDTO> getLinkedReportDTOs() {
		return linkedReportDTOs;
	}
	public void setLinkedReportDTOs(ArrayList<LinkedReportDTO> linkedReportDTOs) {
		this.linkedReportDTOs = linkedReportDTOs;
	}
	public HashMap<String, ReportDTO> getReportDTOs() {
		return reportDTOs;
	}
	public void setReportDTOs(HashMap<String, ReportDTO> reportDTOs) {
		this.reportDTOs = reportDTOs;
	}
	public ArrayList<String> getLinkedPromptIds() {
		return linkedPromptIds;
	}
	public void setLinkedPromptIds(ArrayList<String> linkedPromptIds) {
		this.linkedPromptIds = linkedPromptIds;
	}
	public ArrayList<PromptDTO> getLinkedPromptDTOs() {
		return linkedPromptDTOs;
	}
	public void setLinkedPromptDTOs(ArrayList<PromptDTO> linkedPromptDTOs) {
		this.linkedPromptDTOs = linkedPromptDTOs;
	}
	
	

}
