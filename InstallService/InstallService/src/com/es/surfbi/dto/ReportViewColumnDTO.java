package com.es.surfbi.dto;

import java.io.Serializable;
import java.util.List;

public class ReportViewColumnDTO implements Serializable {

	private static final long serialVersionUID = 6034805070147228519L;
	
	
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
	  private String axisDirection;
	  private String backgroundColor;
	  private String basedOnMeasureId;
	  private String basedOnPivotRowId;
	  private String calculationformula;
	  private String calloutReportId;
	  private String columnType;
	  private String columnWidth;
	  private String currency;
	  private String dataFormat;
	  private String dataType;
	  private String displayCharCount;
	  private String displayName;
	  private String drillDownPageIds;
	  private String drillPathNames;
	  private String fontColor;
	  private String fontSize;
	  private String hAlign;
	  private String hasSubtotal;
	  private String reportViewColumnId;
	  private String isAxis;
	  private String isCalPivotColumn;
	  private String isEnabled;
	  private String isHierarchy;
	  private String isLine;
	  private String isPivotXColumn;
	  private String isPivotYColumn;
	  private String isRadialAxis;
	  private String isSeries;
	  private String isSeriesGenerator;
	  private String isSuppress;
	  private String isXAxis;
	  private String isYAxis;
	  private String onMobileShowAs;
	  private String physicalColumnName;
	  private String pivotRowAtRight;
	  private String refreshRequired;
	  private String sourceValueColumnId;
	  private String sourceKeyColumnId;
	  private String sourceEntityId;
	  private String sourceEntityColumnId;
	  private String subTotalBgColor;
	  private String subTotalTxtColor;
	  private String targetReportIds;
	  private String totalingAggrRule;
	  private List<ReportViewColumnOptionsDTO> linkedOptionDTOs;
	  
	  //Writebak Attributes
	  private String controlType;
	  private String controlSubType;
	  private String selectionType;
	  private String constrainBy;
	  
	  private String sourceReportId;
	  private String sourceViewId;
	  private String sourceColumnId;
	  private String defaultValue;
	  private String targetEntityColumnId;
	  private String targetEntityKeyColumnId;
	  private String targetEntityId;
	  private String defaultEntityColumnId;
	  private String defaultEntityId;
	  private String defaultEntityKeyColumnId ;
	 
	private String isEditable;
	  //For Dynamic Writeback
	  private String splProperty;
	  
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
	public String getAxisDirection() {
		return axisDirection;
	}
	public void setAxisDirection(String axisDirection) {
		this.axisDirection = axisDirection;
	}
	public String getBackgroundColor() {
		return backgroundColor;
	}
	public void setBackgroundColor(String backgroundColor) {
		this.backgroundColor = backgroundColor;
	}
	public String getBasedOnMeasureId() {
		return basedOnMeasureId;
	}
	public void setBasedOnMeasureId(String basedOnMeasureId) {
		this.basedOnMeasureId = basedOnMeasureId;
	}
	public String getBasedOnPivotRowId() {
		return basedOnPivotRowId;
	}
	public void setBasedOnPivotRowId(String basedOnPivotRowId) {
		this.basedOnPivotRowId = basedOnPivotRowId;
	}
	public String getCalculationformula() {
		return calculationformula;
	}
	public void setCalculationformula(String calculationformula) {
		this.calculationformula = calculationformula;
	}
	public String getCalloutReportId() {
		return calloutReportId;
	}
	public void setCalloutReportId(String calloutReportId) {
		this.calloutReportId = calloutReportId;
	}
	public String getColumnType() {
		return columnType;
	}
	public void setColumnType(String columnType) {
		this.columnType = columnType;
	}
	public String getColumnWidth() {
		return columnWidth;
	}
	public void setColumnWidth(String columnWidth) {
		this.columnWidth = columnWidth;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getDataFormat() {
		return dataFormat;
	}
	public void setDataFormat(String dataFormat) {
		this.dataFormat = dataFormat;
	}
	public String getDataType() {
		return dataType;
	}
	public void setDataType(String dataType) {
		this.dataType = dataType;
	}
	public String getDisplayCharCount() {
		return displayCharCount;
	}
	public void setDisplayCharCount(String displayCharCount) {
		this.displayCharCount = displayCharCount;
	}
	public String getDisplayName() {
		return displayName;
	}
	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}
	public String getDrillDownPageIds() {
		return drillDownPageIds;
	}
	public void setDrillDownPageIds(String drillDownPageIds) {
		this.drillDownPageIds = drillDownPageIds;
	}
	public String getDrillPathNames() {
		return drillPathNames;
	}
	public void setDrillPathNames(String drillPathNames) {
		this.drillPathNames = drillPathNames;
	}
	public String getFontColor() {
		return fontColor;
	}
	public void setFontColor(String fontColor) {
		this.fontColor = fontColor;
	}
	public String getFontSize() {
		return fontSize;
	}
	public void setFontSize(String fontSize) {
		this.fontSize = fontSize;
	}
	public String gethAlign() {
		return hAlign;
	}
	public void sethAlign(String hAlign) {
		this.hAlign = hAlign;
	}
	public String getHasSubtotal() {
		return hasSubtotal;
	}
	public void setHasSubtotal(String hasSubtotal) {
		this.hasSubtotal = hasSubtotal;
	}
	public String getReportViewColumnId() {
		return reportViewColumnId;
	}
	public void setReportViewColumnId(String reportViewColumnId) {
		this.reportViewColumnId = reportViewColumnId;
	}
	public String getIsAxis() {
		return isAxis;
	}
	public void setIsAxis(String isAxis) {
		this.isAxis = isAxis;
	}
	public String getIsCalPivotColumn() {
		return isCalPivotColumn;
	}
	public void setIsCalPivotColumn(String isCalPivotColumn) {
		this.isCalPivotColumn = isCalPivotColumn;
	}
	public String getIsEnabled() {
		return isEnabled;
	}
	public void setIsEnabled(String isEnabled) {
		this.isEnabled = isEnabled;
	}
	public String getIsHierarchy() {
		return isHierarchy;
	}
	public void setIsHierarchy(String isHierarchy) {
		this.isHierarchy = isHierarchy;
	}
	public String getIsLine() {
		return isLine;
	}
	public void setIsLine(String isLine) {
		this.isLine = isLine;
	}
	public String getIsPivotXColumn() {
		return isPivotXColumn;
	}
	public void setIsPivotXColumn(String isPivotXColumn) {
		this.isPivotXColumn = isPivotXColumn;
	}
	public String getIsPivotYColumn() {
		return isPivotYColumn;
	}
	public void setIsPivotYColumn(String isPivotYColumn) {
		this.isPivotYColumn = isPivotYColumn;
	}
	public String getIsRadialAxis() {
		return isRadialAxis;
	}
	public void setIsRadialAxis(String isRadialAxis) {
		this.isRadialAxis = isRadialAxis;
	}
	public String getIsSeries() {
		return isSeries;
	}
	public void setIsSeries(String isSeries) {
		this.isSeries = isSeries;
	}
	public String getIsSeriesGenerator() {
		return isSeriesGenerator;
	}
	public void setIsSeriesGenerator(String isSeriesGenerator) {
		this.isSeriesGenerator = isSeriesGenerator;
	}
	public String getIsSuppress() {
		return isSuppress;
	}
	public void setIsSuppress(String isSuppress) {
		this.isSuppress = isSuppress;
	}
	public String getIsXAxis() {
		return isXAxis;
	}
	public void setIsXAxis(String isXAxis) {
		this.isXAxis = isXAxis;
	}
	public String getIsYAxis() {
		return isYAxis;
	}
	public void setIsYAxis(String isYAxis) {
		this.isYAxis = isYAxis;
	}
	public String getOnMobileShowAs() {
		return onMobileShowAs;
	}
	public void setOnMobileShowAs(String onMobileShowAs) {
		this.onMobileShowAs = onMobileShowAs;
	}
	public String getPhysicalColumnName() {
		return physicalColumnName;
	}
	public void setPhysicalColumnName(String physicalColumnName) {
		this.physicalColumnName = physicalColumnName;
	}
	public String getPivotRowAtRight() {
		return pivotRowAtRight;
	}
	public void setPivotRowAtRight(String pivotRowAtRight) {
		this.pivotRowAtRight = pivotRowAtRight;
	}
	public String getRefreshRequired() {
		return refreshRequired;
	}
	public void setRefreshRequired(String refreshRequired) {
		this.refreshRequired = refreshRequired;
	}
	public String getSourceValueColumnId() {
		return sourceValueColumnId;
	}
	public void setSourceValueColumnId(String sourceValueColumnId) {
		this.sourceValueColumnId = sourceValueColumnId;
	}
	public String getSourceEntityId() {
		return sourceEntityId;
	}
	public void setSourceEntityId(String sourceEntityId) {
		this.sourceEntityId = sourceEntityId;
	}
	public String getSubTotalBgColor() {
		return subTotalBgColor;
	}
	public void setSubTotalBgColor(String subTotalBgColor) {
		this.subTotalBgColor = subTotalBgColor;
	}
	public String getSubTotalTxtColor() {
		return subTotalTxtColor;
	}
	public void setSubTotalTxtColor(String subTotalTxtColor) {
		this.subTotalTxtColor = subTotalTxtColor;
	}
	public String getTargetReportIds() {
		return targetReportIds;
	}
	public void setTargetReportIds(String targetReportIds) {
		this.targetReportIds = targetReportIds;
	}
	public String getTotalingAggrRule() {
		return totalingAggrRule;
	}
	public void setTotalingAggrRule(String totalingAggrRule) {
		this.totalingAggrRule = totalingAggrRule;
	}
	
	public List<ReportViewColumnOptionsDTO> getLinkedOptionDTOs() {
			return linkedOptionDTOs;
	}
	public void setLinkedOptionDTOs(List<ReportViewColumnOptionsDTO> linkedOptionDTOs) {
			this.linkedOptionDTOs = linkedOptionDTOs;
	}
	public String getControlType() {
		return controlType;
	}
	public void setControlType(String controlType) {
		this.controlType = controlType;
	}
	public String getControlSubType() {
		return controlSubType;
	}
	public void setControlSubType(String controlSubType) {
		this.controlSubType = controlSubType;
	}
	public String getSelectionType() {
		return selectionType;
	}
	public void setSelectionType(String selectionType) {
		this.selectionType = selectionType;
	}
	public String getSourceKeyColumnId() {
		return sourceKeyColumnId;
	}
	public void setSourceKeyColumnId(String sourceKeyColumnId) {
		this.sourceKeyColumnId = sourceKeyColumnId;
	}
	public String getSourceReportId() {
		return sourceReportId;
	}
	public void setSourceReportId(String sourceReportId) {
		this.sourceReportId = sourceReportId;
	}
	public String getSourceViewId() {
		return sourceViewId;
	}
	public void setSourceViewId(String sourceViewId) {
		this.sourceViewId = sourceViewId;
	}  
	public String getSourceColumnId() {
		return sourceColumnId;
	}
	public void setSourceColumnId(String sourceColumnId) {
		this.sourceColumnId = sourceColumnId;
	}
	public String getDefaultValue() {
		return defaultValue;
	}
	public void setDefaultValue(String defaultValue) {
		this.defaultValue = defaultValue;
	}
	public String getSourceEntityColumnId() {
		return sourceEntityColumnId;
	}
	public void setSourceEntityColumnId(String sourceEntityColumnId) {
		this.sourceEntityColumnId = sourceEntityColumnId;
	}
	public String getTargetEntityColumnId() {
		return targetEntityColumnId;
	}
	public void setTargetEntityColumnId(String targetEntityColumnId) {
		this.targetEntityColumnId = targetEntityColumnId;
	}
	public String getTargetEntityId() {
		return targetEntityId;
	}
	public void setTargetEntityId(String targetEntityId) {
		this.targetEntityId = targetEntityId;
	}
	public String getSplProperty() {
		return splProperty;
	}
	public void setSplProperty(String splProperty) {
		this.splProperty = splProperty;
	}
	public String getIsEditable() {
		return isEditable;
	}
	public void setIsEditable(String isEditable) {
		this.isEditable = isEditable;
	}
	public String getTargetEntityKeyColumnId() {
		return targetEntityKeyColumnId;
	}
	public void setTargetEntityKeyColumnId(String targetEntityKeyColumnId) {
		this.targetEntityKeyColumnId = targetEntityKeyColumnId;
	}
	public String getDefaultEntityColumnId() {
		return defaultEntityColumnId;
	}
	public void setDefaultEntityColumnId(String defaultEntityColumnId) {
		this.defaultEntityColumnId = defaultEntityColumnId;
	}
	public String getDefaultEntityId() {
		return defaultEntityId;
	}
	public void setDefaultEntityId(String defaultEntityId) {
		this.defaultEntityId = defaultEntityId;
	}
	public String getDefaultEntityKeyColumnId() {
		return defaultEntityKeyColumnId;
	}
	public void setDefaultEntityKeyColumnId(String defaultEntityKeyColumnId) {
		this.defaultEntityKeyColumnId = defaultEntityKeyColumnId;
	}
	public String getConstrainBy() {
		return constrainBy;
	}
	public void setConstrainBy(String constrainBy) {
		this.constrainBy = constrainBy;
	}
}
