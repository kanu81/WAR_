package com.es.surfbi.dto;

import java.io.Serializable;

public class PromoDTO implements Serializable {

	private static final long serialVersionUID = -5636143790075363925L;
	
	private String platform = null;
	private String displyArea = null;
	private String item = null;
	private String title = null;
		
	public PromoDTO() {
	
	}

	public String getPlatform() {
		return platform;
	}

	public void setPlatform(String platform) {
		this.platform = platform;
	}
	
	public String getDisplyArea() {
		return displyArea;
	}

	public void setDisplyArea(String displyArea) {
		this.displyArea = displyArea;
	}

	public String getItem() {
		return item;
	}

	public void setItem(String item) {
		this.item = item;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

}
