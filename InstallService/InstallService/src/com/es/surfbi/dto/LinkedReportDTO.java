package com.es.surfbi.dto;

import java.io.Serializable;

public class LinkedReportDTO implements Serializable {

	private static final long serialVersionUID = -1654261586288856608L;
	
	private String desc;
	private String reportId;
	private String reportPosition;
	
	public String getDesc() {
		return desc;
	}
	public void setDesc(String desc) {
		this.desc = desc;
	}
	public String getReportId() {
		return reportId;
	}
	public void setReportId(String reportId) {
		this.reportId = reportId;
	}
	public String getReportPosition() {
		return reportPosition;
	}
	public void setReportPosition(String reportPosition) {
		this.reportPosition = reportPosition;
	}	

}

