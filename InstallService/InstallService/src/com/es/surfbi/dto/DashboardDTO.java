package com.es.surfbi.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class DashboardDTO implements Serializable {
	
	private static final long serialVersionUID = -8935208575488451865L;
	
	private String dashboardId;
	private String dashboardName;
	private String updatedOn;
	private String dashboardType;
	private String dashboardImgName;
	private String dashboardCategory;	
	private ArrayList<String> linkPageIds = null;
	private ArrayList<PageDTO> linkedPagesDTO = null;
	private String isCustomStatusIndicator	=	null;
	private HashMap<String, String> customStatusIndicatorMap	=	null;
	
	
	
	public String getDashboardId() {
		return dashboardId;
	}
	public void setDashboardId(String dashboardId) {
		this.dashboardId = dashboardId;
	}
	public String getDashboardName() {
		return dashboardName;
	}
	public void setDashboardName(String dashboardName) {
		this.dashboardName = dashboardName;
	}
	public String getUpdatedOn() {
		return updatedOn;
	}
	public void setUpdatedOn(String updatedOn) {
		this.updatedOn = updatedOn;
	}
	public String getDashboardType() {
		return dashboardType;
	}
	public void setDashboardType(String dashboardType) {
		this.dashboardType = dashboardType;
	}
	public String getDashboardImgName() {
		return dashboardImgName;
	}
	public void setDashboardImgName(String dashboardImgName) {
		this.dashboardImgName = dashboardImgName;
	}
	public String getDashboardCategory() {
		return dashboardCategory;
	}
	public void setDashboardCategory(String dashboardCategory) {
		this.dashboardCategory = dashboardCategory;
	}
	public ArrayList<String> getLinkPageIds() {
		return linkPageIds;
	}
	public void setLinkPageIds(ArrayList<String> linkPageIds) {
		this.linkPageIds = linkPageIds;
	}
	public ArrayList<PageDTO> getLinkedPagesDTO() {
		return linkedPagesDTO;
	}
	public void setLinkedPagesDTO(ArrayList<PageDTO> linkedPagesDTO) {
		this.linkedPagesDTO = linkedPagesDTO;
	}
	public String getIsCustomStatusIndicator() {
		return isCustomStatusIndicator;
	}
	public void setIsCustomStatusIndicator(String isCustomStatusIndicator) {
		this.isCustomStatusIndicator = isCustomStatusIndicator;
	}
	public HashMap<String, String> getCustomStatusIndicatorMap() {
		return customStatusIndicatorMap;
	}
	public void setCustomStatusIndicatorMap(HashMap<String, String> customStatusIndicatorMap) {
		this.customStatusIndicatorMap = customStatusIndicatorMap;
	}
	

}
