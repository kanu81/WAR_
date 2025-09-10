package com.es.surfbi.mail;

import java.io.Serializable;

public class OneTimeURLDTO implements Serializable{

	
	private static final long serialVersionUID = -350870164156664446L;
	String token;
	String emailId;
	String isLinkUsed;
	String woID;
	String mailSentTime;

	String tokenExpiryTime;
	int expiryDuration;
	String regionWO;
	String operatingAreaWO;
	String submissionDate;
	String requestedDate;
	int orgId;
	String sourceWorkOrderType;
	String sourceWorkOrderId;
	String slotTimeZone;
	String name;
	String status;
	String worOrderStatus;
	String address;
	String customerPhone;
	String contactId;
	public String getCustomerPhone() {
		return customerPhone!=null ? customerPhone : "";
	}
	public void setCustomerPhone(String customerPhone) {
		this.customerPhone = customerPhone;
	}
	public String getAddress() {
		return address!=null? address : "";
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getName() {
		return name!=null ? name : "";
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getWorOrderStatus() {
		return worOrderStatus;
	}
	public void setWorOrderStatus(String worOrderStatus) {
		this.worOrderStatus = worOrderStatus;
	}
	public String getNotes() {
		return notes!=null? notes : "";
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	
	String notes;
	
	
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getEmailId() {
		return emailId!=null ? emailId : "";
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getIsLinkUsed() {
		return isLinkUsed;
	}
	public void setIsLinkUsed(String isLinkUsed) {
		this.isLinkUsed = isLinkUsed;
	}
	public String getWoID() {
		return woID;
	}
	public void setWoID(String woID) {
		this.woID = woID;
	}
	public String getMailSentTime() {
		return mailSentTime;
	}
	public void setMailSentTime(String mailSentTime) {
		this.mailSentTime = mailSentTime;
	}
	public String getTokenExpiryTime() {
		return tokenExpiryTime;
	}
	public void setTokenExpiryTime(String tokenExpiryTime) {
		this.tokenExpiryTime = tokenExpiryTime;
	}
	public int getExpiryDuration() {
		return expiryDuration;
	}
	public void setExpiryDuration(int expiryDuration) {
		this.expiryDuration = expiryDuration;
	}
	public String getRegionWO() {
		return regionWO;
	}
	public void setRegionWO(String regionWO) {
		this.regionWO = regionWO;
	}
	public String getOperatingAreaWO() {
		return operatingAreaWO;
	}
	public void setOperatingAreaWO(String operatingAreaWO) {
		this.operatingAreaWO = operatingAreaWO;
	}
	public String getSubmissionDate() {
		return submissionDate;
	}
	public void setSubmissionDate(String submissionDate) {
		this.submissionDate = submissionDate;
	}
	public String getRequestedDate() {
		return requestedDate;
	}
	public void setRequestedDate(String requestedDate) {
		this.requestedDate = requestedDate;
	}
	public int getOrgId() {
		return orgId;
	}
	public void setOrgId(int orgId) {
		this.orgId = orgId;
	}
	public String getSourceWorkOrderType() {
		return sourceWorkOrderType!=null ? sourceWorkOrderType : "";
	}
	public void setSourceWorkOrderType(String sourceWorkOrderType) {
		this.sourceWorkOrderType = sourceWorkOrderType;
	}
	public String getSourceWorkOrderId() {
		return sourceWorkOrderId!=null ? sourceWorkOrderId : "";
	}
	public void setSourceWorkOrderId(String sourceWorkOrderId) {
		this.sourceWorkOrderId = sourceWorkOrderId;
	}
	public String getSlotTimeZone() {
		return slotTimeZone;
	}
	public void setSlotTimeZone(String slotTimeZone) {
		this.slotTimeZone = slotTimeZone;
	}
	public void setContactId(String contactId){
		this.contactId = contactId;
	}
	public String getContactId(){
		return this.contactId;
	}

}
