package com.es.surfbi.dto;

import java.io.Serializable;

public class StoreItemsDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String AttributeCategory = "";
	
	private String Model = "";
	
	private String Qty = "";
	
	private String Comments = "";
	
	private String ConsoleSerialNumber = "";
	
	private String ConsoleName = "";
	
	private String FixtureSerialNumber = "";
	
	private String FixtureName = "";

	public String getAttributeCategory() {
		return AttributeCategory;
	}

	public void setAttributeCategory(String attributeCategory) {
		AttributeCategory = attributeCategory;
	}

	public String getModel() {
		return Model;
	}

	public void setModel(String model) {
		Model = model;
	}

	public String getQty() {
		return Qty;
	}

	public void setQty(String qty) {
		Qty = qty;
	}

	public String getComments() {
		return Comments;
	}

	public void setComments(String comments) {
		Comments = comments;
	}

	public String getConsoleSerialNumber() {
		return ConsoleSerialNumber;
	}

	public void setConsoleSerialNumber(String consoleSerialNumber) {
		ConsoleSerialNumber = consoleSerialNumber;
	}

	public String getConsoleName() {
		return ConsoleName;
	}

	public void setConsoleName(String consoleName) {
		ConsoleName = consoleName;
	}

	public String getFixtureSerialNumber() {
		return FixtureSerialNumber;
	}

	public void setFixtureSerialNumber(String fixtureSerialNumber) {
		FixtureSerialNumber = fixtureSerialNumber;
	}

	public String getFixtureName() {
		return FixtureName;
	}

	public void setFixtureName(String fixtureName) {
		FixtureName = fixtureName;
	}
	
}
