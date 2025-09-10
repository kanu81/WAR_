package com.es.surfbi.dto;

import java.io.Serializable;
import java.util.ArrayList;

public class ReportDTO implements Serializable{
	
	private static final long serialVersionUID = -8931593463082596272L;
	
	private String reportId;
	private String reportName;
	private String reportTitle;
	private String reportSubTitle;
	private ArrayList<ReportViewDTO> linkedReportViewDtOs;
	
	
	public String getReportId() {
		return reportId;
	}
	public void setReportId(String reportId) {
		this.reportId = reportId;
	}
	public String getReportName() {
		return reportName;
	}
	public void setReportName(String reportName) {
		this.reportName = reportName;
	}
	public String getReportTitle() {
		return reportTitle;
	}
	public void setReportTitle(String reportTitle) {
		this.reportTitle = reportTitle;
	}
	public String getReportSubTitle() {
		return reportSubTitle;
	}
	public void setReportSubTitle(String reportSubTitle) {
		this.reportSubTitle = reportSubTitle;
	}
	public ArrayList<ReportViewDTO> getLinkedReportViewDtOs() {
		return linkedReportViewDtOs;
	}
	public void setLinkedReportViewDtOs(
			ArrayList<ReportViewDTO> linkedReportViewDtOs) {
		this.linkedReportViewDtOs = linkedReportViewDtOs;
	}

}
