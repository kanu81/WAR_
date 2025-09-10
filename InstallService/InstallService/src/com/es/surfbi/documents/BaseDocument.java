package com.es.surfbi.documents;

import java.util.HashMap;

import com.fasterxml.jackson.annotation.JsonAnySetter;




public class BaseDocument {

  public String id;
  public String tenantId;
  public String sourceSystem = "ESCloud";
  public String comments;
  public Boolean active = true;
  public String effectiveStartDate;
  public String effectiveEndDate;
  protected Boolean masterRecordOverrideFlag = false;
  public HashMap<String, Object> userDefined;
  public String createDate;
  public String createdBy;
  public String lastUpdateDate;
  public String lastUpdatedBy;
  private String createLoginIPAddress;
  private String updateLoginIPAddress;
  public String isPosted;
  public String isProcessed;
  public String errorMessage;
  public Integer retryCount;
  
  public BaseDocument() {
    userDefined = new HashMap<String, Object>();
  }
  public BaseDocument(BaseDocument doc) {
    this.inherit(doc);
    userDefined = new HashMap<String, Object>();
  }
  
  public String getStatus(){
	  return this.active!= null && this.active ? "Active" : "Inactive";
  }

  public void inherit(BaseDocument doc) {
	setId(doc.id);
	setComments(doc.comments);
    setTenantId(doc.tenantId);
    setSourceSystem(doc.sourceSystem);
    setCreateDate(doc.createDate);
    setCreatedBy(doc.createdBy);
    setLastUpdateDate(doc.lastUpdateDate);
    setLastUpdatedBy(doc.lastUpdatedBy);
    setCreateLoginIPAddress(doc.createLoginIPAddress);
    setUpdateLoginIPAddress(doc.updateLoginIPAddress);
    setActive(doc.active);
    setEffectiveStartDate(doc.effectiveStartDate);
    setEffectiveEndDate(doc.effectiveEndDate);
    setMasterRecordOverrideFlag(doc.masterRecordOverrideFlag);
  }

  public String getId() {
    return this.id;
  }

  public void setId(String id) {
    this.id = id;
  }
  
  public String getComments() {
	    return this.comments;
	  }

  public void setComments(String comments) {
	    this.comments = comments;
	  }

  public String getTenantId() {
    return this.tenantId;
  }

  public void setTenantId(String id) {
    this.tenantId = id;
  }

  public String getCreateDate() {
    return this.createDate;
  }

  public void setCreateDate(String date) {
    this.createDate = date;
  }

  public String getCreatedBy() {
    return this.createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public String getLastUpdateDate() {
    return this.lastUpdateDate;
  }

  public void setLastUpdateDate(String date) {
    this.lastUpdateDate = date;
  }

  public String getLastUpdatedBy() {
    return this.lastUpdatedBy;
  }

  public void setLastUpdatedBy(String user) {
    this.lastUpdatedBy = user;
  }

  public String getCreateLoginIPAddress() {
    return this.createLoginIPAddress;
  }

  public void setCreateLoginIPAddress(String ip) {
    this.createLoginIPAddress = ip;
  }

  public String getUpdateLoginIPAddress() {
    return this.updateLoginIPAddress;
  }

  public void setUpdateLoginIPAddress(String ip) {
    this.updateLoginIPAddress = ip;
  }

  public Boolean getActive() {
    return this.active;
  }

  public void setActive(Boolean active) {
    this.active = active;
  }

  public String getEffectiveStartDate() {
    return this.effectiveStartDate;
  }

  public void setEffectiveStartDate(String date) {
    this.effectiveStartDate = date;
  }

  public String getEffectiveEndDate() {
    return this.effectiveEndDate;
  }

  public void setEffectiveEndDate(String date) {
    this.effectiveEndDate = date;
  }

  public String getSourceSystem() {
    return this.sourceSystem;
  }

  public void setSourceSystem(String system) {
    this.sourceSystem = system;
  }

  public boolean getMasterRecordOverrideFlag() {
    return this.masterRecordOverrideFlag;
  }

  public void setMasterRecordOverrideFlag(Boolean flag) {
    this.masterRecordOverrideFlag = flag;
  }

  public void setUserDefined(String key, Object value) {
    userDefined.put(key, value);
  }

  public Object getUserDefined(String key) {

    if (userDefined.containsKey(key))
      return userDefined.get(key);

    return null;
  }

  @JsonAnySetter
  public void handleUnknown(String key, Object value) {
    
  }

}
