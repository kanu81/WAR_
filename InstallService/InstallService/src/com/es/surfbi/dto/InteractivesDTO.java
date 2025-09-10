package com.es.surfbi.dto;

import java.io.Serializable;

public class InteractivesDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int pushInteractiveId = 0;
	
	private int storeId = 0;
	
	private int interactiveId = 0;
	
	private String interactiveSerialNo = null;
	
	private String interactiveConsoleName = null;
	
	private String fixtureSerialNo = null;
	
	private String fixtureName = null;
	
	private String firstName = null;
	
	private String lastName = null;
	
	private String comments = null;
	
	private String installDate = null;
	
	private String interactiveName = null;
	
	private String interactiveType = null;

	public String getInteractiveName() {
		return interactiveName;
	}

	public void setInteractiveName(String interactiveName) {
		this.interactiveName = interactiveName;
	}

	public String getInteractiveType() {
		return interactiveType;
	}

	public void setInteractiveType(String interactiveType) {
		this.interactiveType = interactiveType;
	}

	public int getPushInteractiveId() {
		return pushInteractiveId;
	}

	public void setPushInteractiveId(int pushInteractiveId) {
		this.pushInteractiveId = pushInteractiveId;
	}

	public int getStoreId() {
		return storeId;
	}

	public void setStoreId(int storeId) {
		this.storeId = storeId;
	}

	public int getInteractiveId() {
		return interactiveId;
	}

	public void setInteractiveId(int interactiveId) {
		this.interactiveId = interactiveId;
	}

	public String getInteractiveSerialNo() {
		return interactiveSerialNo;
	}

	public void setInteractiveSerialNo(String interactiveSerialNo) {
		this.interactiveSerialNo = interactiveSerialNo;
	}

	public String getInteractiveConsoleName() {
		return interactiveConsoleName;
	}

	public void setInteractiveConsoleName(String interactiveConsoleName) {
		this.interactiveConsoleName = interactiveConsoleName;
	}



	public String getFixtureName() {
		return fixtureName;
	}

	public void setFixtureName(String fixtureName) {
		this.fixtureName = fixtureName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getFixtureSerialNo() {
		return fixtureSerialNo;
	}

	public void setFixtureSerialNo(String fixtureSerialNo) {
		this.fixtureSerialNo = fixtureSerialNo;
	}

	public String getInstallDate() {
		return installDate;
	}

	public void setInstallDate(String installDate) {
		this.installDate = installDate;
	}
	
	
	
	

}
