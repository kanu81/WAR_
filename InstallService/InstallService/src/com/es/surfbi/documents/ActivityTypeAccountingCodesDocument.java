package com.es.surfbi.documents;

public class ActivityTypeAccountingCodesDocument extends BaseDocument {

  public String activityTypeId;
  public String sourceActivityTypeId;
  public String sourceActivityTypeCode;
  public String accountingClassCode;
  public String accountId;
  public String description;
  public String accountCode;
  public String projectCode;
  public String projectActivity;
  public String defaultDepartment;
  public Boolean defaultAccount;
  
  public String getDefaultDepartment() {
	  if(defaultDepartment != null && defaultDepartment.toLowerCase().indexOf("x") != -1){
		  return defaultDepartment.substring(0, defaultDepartment.toLowerCase().indexOf("x"));
	  }
	return defaultDepartment;
  }
  public void setDefaultDepartment(String defaultDepartment) {
	 this.defaultDepartment = defaultDepartment;
  }
}
