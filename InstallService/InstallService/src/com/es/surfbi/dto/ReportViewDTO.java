package com.es.surfbi.dto;

import java.io.Serializable;
import java.util.List;

public class ReportViewDTO implements Serializable {
	
	  private static final long serialVersionUID = 8456077497280713270L;
	
	  private String reportId;
	  private String reportViewId;
	  private String reportType;
	  private int Position;
	  private String imageGroupId;
	  private String drillTxt;
	  private boolean isGrandTotal = false;
	  private String grandTotalBGColor ;
	  private String grandTotalTxtColor;
	  private String grandTotalDisplayName;
	  private String helpTxt;
	  private boolean isCalculatedAtDevice; 
	  private String navigationPageId;
	  private boolean showDataLabel;
	  private String sourceType;
	  private String xAxisTitle;
	  private String xyAxisTitle;
	  private String yAxisTitle;
	  private String staticFilter;
	  private String sharedContent;
	  private boolean tapToDrill;
	  private String grandTotalType;
	  private String attribute1;
	  private String attribute2;
	  private String attribute3;
	  private String attribute4;
	  private String attribute5;
	  private String attribute6;
	  private String attribute7;
	  private String attribute8;
	  private String attribute9;
	  private String attribute10;
	  //private String freezeColumns;
	  private boolean showSuccessMsg = true;
	  
	  private List<ReportViewColumnDTO> linkedReportViewColumns;

	  /*private List<ReportViewColumnConditionDTO> reportViewColumnConditions;
	  private List<ReportViewColumnConditionalDrillsDTO> reportViewColumnConditionalDrills;

	  private List<DetailReportDTO> detailReports;
	  private ArrayList<ActionsDTO> linkedActionsDTO;  
	  private List<WriteBackActionDTO> linkedWritebActionDTOs;
	  private List<EntityDTO> linkedEntityDTOs;*/
	  
	
	public String getReportId() {
		return reportId;
	}
	public void setReportId(String reportId) {
		this.reportId = reportId;
	}
	public String getReportViewId() {
		return reportViewId;
	}
	public void setReportViewId(String reportViewId) {
		this.reportViewId = reportViewId;
	}
	public String getReportType() {
		return reportType;
	}
	public void setReportType(String reportType) {
		this.reportType = reportType;
	}
	public int getPosition() {
		return Position;
	}
	public void setPosition(int position) {
		Position = position;
	}
	public String getImageGroupId() {
		return imageGroupId;
	}
	public void setImageGroupId(String imageGroupId) {
		this.imageGroupId = imageGroupId;
	}
	public String getDrillTxt() {
		return drillTxt;
	}
	public void setDrillTxt(String drillTxt) {
		this.drillTxt = drillTxt;
	}
	public boolean isGrandTotal() {
		return isGrandTotal;
	}
	public void setGrandTotal(boolean isGrandTotal) {
		this.isGrandTotal = isGrandTotal;
	}
	public String getGrandTotalBGColor() {
		return grandTotalBGColor;
	}
	public void setGrandTotalBGColor(String grandTotalBGColor) {
		this.grandTotalBGColor = grandTotalBGColor;
	}
	public String getGrandTotalTxtColor() {
		return grandTotalTxtColor;
	}
	public void setGrandTotalTxtColor(String grandTotalTxtColor) {
		this.grandTotalTxtColor = grandTotalTxtColor;
	}
	public String getGrandTotalDisplayName() {
		return grandTotalDisplayName;
	}
	public void setGrandTotalDisplayName(String grandTotalDisplayName) {
		this.grandTotalDisplayName = grandTotalDisplayName;
	}
	public String getHelpTxt() {
		return helpTxt;
	}
	public void setHelpTxt(String helpTxt) {
		this.helpTxt = helpTxt;
	}
	public boolean isCalculatedAtDevice() {
		return isCalculatedAtDevice;
	}
	public void setCalculatedAtDevice(boolean isCalculatedAtDevice) {
		this.isCalculatedAtDevice = isCalculatedAtDevice;
	}
	public String getNavigationPageId() {
		return navigationPageId;
	}
	public void setNavigationPageId(String navigationPageId) {
		this.navigationPageId = navigationPageId;
	}
	public boolean isShowDataLabel() {
		return showDataLabel;
	}
	public void setShowDataLabel(boolean showDataLabel) {
		this.showDataLabel = showDataLabel;
	}
	public String getSourceType() {
		return sourceType;
	}
	public void setSourceType(String sourceType) {
		this.sourceType = sourceType;
	}
	public String getxAxisTitle() {
		return xAxisTitle;
	}
	public void setxAxisTitle(String xAxisTitle) {
		this.xAxisTitle = xAxisTitle;
	}
	public String getXyAxisTitle() {
		return xyAxisTitle;
	}
	public void setXyAxisTitle(String xyAxisTitle) {
		this.xyAxisTitle = xyAxisTitle;
	}
	public String getyAxisTitle() {
		return yAxisTitle;
	}
	public void setyAxisTitle(String yAxisTitle) {
		this.yAxisTitle = yAxisTitle;
	}
	public String getStaticFilter() {
		return staticFilter;
	}
	public void setStaticFilter(String staticFilter) {
		this.staticFilter = staticFilter;
	}
	public String getSharedContent() {
		return sharedContent;
	}
	public void setSharedContent(String sharedContent) {
		this.sharedContent = sharedContent;
	}
	public boolean isTapToDrill() {
		return tapToDrill;
	}
	public void setTapToDrill(boolean tapToDrill) {
		this.tapToDrill = tapToDrill;
	}
	public String getGrandTotalType() {
		return grandTotalType;
	}
	public void setGrandTotalType(String grandTotalType) {
		this.grandTotalType = grandTotalType;
	}
	public String getAttribute1() {
		return attribute1;
	}
	public void setAttribute1(String attribute1) {
		this.attribute1 = attribute1;
	}
	public String getAttribute2() {
		return attribute2;
	}
	public void setAttribute2(String attribute2) {
		this.attribute2 = attribute2;
	}
	public String getAttribute3() {
		return attribute3;
	}
	public void setAttribute3(String attribute3) {
		this.attribute3 = attribute3;
	}
	public String getAttribute4() {
		return attribute4;
	}
	public void setAttribute4(String attribute4) {
		this.attribute4 = attribute4;
	}
	public String getAttribute5() {
		return attribute5;
	}
	public void setAttribute5(String attribute5) {
		this.attribute5 = attribute5;
	}
	public String getAttribute6() {
		return attribute6;
	}
	public void setAttribute6(String attribute6) {
		this.attribute6 = attribute6;
	}
	public String getAttribute7() {
		return attribute7;
	}
	public void setAttribute7(String attribute7) {
		this.attribute7 = attribute7;
	}
	public String getAttribute8() {
		return attribute8;
	}
	public void setAttribute8(String attribute8) {
		this.attribute8 = attribute8;
	}
	public String getAttribute9() {
		return attribute9;
	}
	public void setAttribute9(String attribute9) {
		this.attribute9 = attribute9;
	}
	public String getAttribute10() {
		return attribute10;
	}
	public void setAttribute10(String attribute10) {
		this.attribute10 = attribute10;
	}
	public List<ReportViewColumnDTO> getLinkedReportViewColumns() {
		return linkedReportViewColumns;
	}
	public void setLinkedReportViewColumns(
			List<ReportViewColumnDTO> linkedReportViewColumns) {
		this.linkedReportViewColumns = linkedReportViewColumns;
	}
	/*public List<ReportViewColumnConditionDTO> getLinkedReportViewColumnConditions() {
		return reportViewColumnConditions;
	}
	public void setLinkedReportViewColumnConditions(
			List<ReportViewColumnConditionDTO> reportViewColumnConditions) {
		this.reportViewColumnConditions = reportViewColumnConditions;
	}
	public void setLinkedDetailReports(List<DetailReportDTO> detailReports) {
		this.detailReports	=	detailReports;
	}
	public List<DetailReportDTO> getLinkedDetailReports() {
		return detailReports;
	}
	public ArrayList<ActionsDTO> getLinkedActionsDTO() {
		return linkedActionsDTO;
	}
	public void setLinkedActionsDTO(ArrayList<ActionsDTO> linkedActionsDTO) {
		this.linkedActionsDTO = linkedActionsDTO;
	}
	public List<WriteBackActionDTO> getLinkedWritebActionDTOs() {
		return linkedWritebActionDTOs;
	}
	public void setLinkedWritebActionDTOs(
			List<WriteBackActionDTO> linkedWritebActionDTOs) {
		this.linkedWritebActionDTOs = linkedWritebActionDTOs;
	}
	public List<EntityDTO> getLinkedEntityDTOs() {
		return linkedEntityDTOs;
	}
	public void setLinkedEntityDTOs(List<EntityDTO> linkedEntityDTOs) {
		this.linkedEntityDTOs = linkedEntityDTOs;
	}
	public String getFreezeColumns() {
		return freezeColumns;
	}
	public void setFreezeColumns(String freezeColumns) {
		this.freezeColumns = freezeColumns;
	}
	public List<ReportViewColumnConditionalDrillsDTO> getReportViewColumnConditionalDrills() {
		return reportViewColumnConditionalDrills;
	}
	public void setReportViewColumnConditionalDrills(
			List<ReportViewColumnConditionalDrillsDTO> reportViewColumnConditionalDrills) {
		this.reportViewColumnConditionalDrills = reportViewColumnConditionalDrills;
	}*/
	public boolean isShowSuccessMsg() {
		return showSuccessMsg;
	}
	public void setShowSuccessMsg(boolean showSuccessMsg) {
		this.showSuccessMsg = showSuccessMsg;
	}
}
