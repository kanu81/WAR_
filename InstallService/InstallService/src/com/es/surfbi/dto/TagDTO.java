package com.es.surfbi.dto;

import java.io.Serializable;

public class TagDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2533538492963217256L;
	private int tagId = 0;
	private String tagName = null;
	private String creationDate = null;
	private String action = null;
	private String tagType = null;
    private String isVisible = null;

	public void setTagType(String tagType) {
		this.tagType = tagType;
	}

	public String getTagType() {
		return tagType;
	}
	
	public int getTagId() {
		return tagId;
	}

	public void setTagId(int tagId) {
		this.tagId = tagId;
	}

	public String getTagName() {
		return tagName;
	}

	public void setTagName(String tagName) {
		this.tagName = tagName;
	}
	
	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}
	
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	
    public String getIsVisible() {
        return isVisible;
    }

    public void setIsVisible(String isVisible) {
        this.isVisible = isVisible;
    }
}
