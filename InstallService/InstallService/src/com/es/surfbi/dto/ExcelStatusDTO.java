package com.es.surfbi.dto;

import java.io.Serializable;

public class ExcelStatusDTO implements Serializable  {
	/**
	 * 
	 */
	private static final long serialVersionUID = 3254004340184692628L;
	
	private String fileName = null;
	private String uploadedBy = null;
	private String uploadedOn = null;
	private String id = null;
	private String storeErr = null;
	private String transitErr = null;
	private String profileErr = null;
	private String interactiveErr = null;
	private String inserted = null;
	private String updated = null;
	private String deleted = null;
	private String unprocessed = null;
	private String status = null;
	private String errorStatus = null;
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getStoreErr() {
		return storeErr;
	}
	public void setStoreErr(String storeErr) {
		this.storeErr = storeErr;
	}
	public String getTransitErr() {
		return transitErr;
	}
	public void setTransitErr(String transitErr) {
		this.transitErr = transitErr;
	}
	public String getProfileErr() {
		return profileErr;
	}
	public void setProfileErr(String profileErr) {
		this.profileErr = profileErr;
	}
	public String getInteractiveErr() {
		return interactiveErr;
	}
	public void setInteractiveErr(String interactiveErr) {
		this.interactiveErr = interactiveErr;
	}
	public String getInserted() {
		return inserted;
	}
	public void setInserted(String inserted) {
		this.inserted = inserted;
	}
	public String getUpdated() {
		return updated;
	}
	public void setUpdated(String updated) {
		this.updated = updated;
	}
	public String getDeleted() {
		return deleted;
	}
	public void setDeleted(String deleted) {
		this.deleted = deleted;
	}
	public String getUnprocessed() {
		return unprocessed;
	}
	public void setUnprocessed(String unprocessed) {
		this.unprocessed = unprocessed;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getUploadedBy() {
		return uploadedBy;
	}
	public void setUploadedBy(String uploadedBy) {
		this.uploadedBy = uploadedBy;
	}
	public String getUploadedOn() {
		return uploadedOn;
	}
	public void setUploadedOn(String uploadedOn) {
		this.uploadedOn = uploadedOn;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	
	public String getErrorStatus() {
		return errorStatus;
	}
	public void setErrorStatus(String errorStatus) {
		this.errorStatus = errorStatus;
	}

}
