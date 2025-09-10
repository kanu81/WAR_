package com.es.surfbi.dto;

import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class StatusDTO implements Serializable {
	
	private static final long serialVersionUID = 1378689392084497858L;
	private int inserted = 0;
	private int updated = 0;
	private int deleted = 0;
	private int unprocessed = 0;
	private int total = 0;
	private String fileName = null;
	private InputStream stream = null;
	private String uploadedBy = null;
	private String uploadedOn = null;
	private List<ExcelStatusDTO> StoreInfoerr = new ArrayList<ExcelStatusDTO>();
	private List<ExcelStatusDTO> TransitGeoerr = new ArrayList<ExcelStatusDTO>();
	private List<ExcelStatusDTO> StoreProfErr = new ArrayList<ExcelStatusDTO>();
	private List<ExcelStatusDTO> InteractiveErr = new ArrayList<ExcelStatusDTO>();
	private boolean status;
	
	
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getFileName() {
		return fileName;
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
	public int getTotal() {
		return total;
	}
	public void setTotal(int total) {
		this.total = total;
	}
	public int getInserted() {
		return inserted;
	}
	public void setInserted(int inserted) {
		this.inserted = inserted;
	}
	public int getUpdated() {
		return updated;
	}
	public void setUpdated(int updated) {
		this.updated = updated;
	}
	public int getDeleted() {
		return deleted;
	}
	public void setDeleted(int deleted) {
		this.deleted = deleted;
	}
	
	public int getUnprocessed() {
		return unprocessed;
	}
	public void setUnprocessed(int unprocessed) {
		this.unprocessed = unprocessed;
	}
	public List<ExcelStatusDTO> getStoreInfoerr() {
		return StoreInfoerr;
	}
	public void setStoreInfoerr(List<ExcelStatusDTO> storeInfoerr) {
		StoreInfoerr = storeInfoerr;
	}
	public void addStoreInfoerr(ExcelStatusDTO storeInfoerr) {
		StoreInfoerr.add(storeInfoerr);
	}
	public List<ExcelStatusDTO> getTransitGeoerr() {
		return TransitGeoerr;
	}
	public void setTransitGeoerr(List<ExcelStatusDTO> transitGeoerr) {
		TransitGeoerr = transitGeoerr;
	}
	public void addTransitGeoerr(ExcelStatusDTO transitGeoerr) {
		TransitGeoerr.add(transitGeoerr);
	}
	public List<ExcelStatusDTO> getStoreProfErr() {
		return StoreProfErr;
	}
	public void setStoreProfErr(List<ExcelStatusDTO> storeProfErr) {
		StoreProfErr = storeProfErr;
	}
	public void addStoreProfErr(ExcelStatusDTO storeProfErr) {
		StoreProfErr.add(storeProfErr);
	}
	public List<ExcelStatusDTO> getInteractiveErr() {
		return InteractiveErr;
	}
	public void setInteractiveErr(List<ExcelStatusDTO> interactiveErr) {
		InteractiveErr = interactiveErr;
	}
	public void addInteractiveErr(ExcelStatusDTO interactiveErr) {
		InteractiveErr.add(interactiveErr);
	}
	public InputStream getStream() {
		return stream;
	}
	public void setStream(InputStream stream) {
		this.stream = stream;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
}
