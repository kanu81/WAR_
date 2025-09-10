package com.es.surfbi.dto;

import java.io.Serializable;

public class DistrictManagerDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	public int getDmID() {
		return dmID;
	}

	public void setDmID(int dmID) {
		this.dmID = dmID;
	}

	public String getDmName() {
		return dmName;
	}

	public void setDmName(String dmName) {
		this.dmName = dmName;
	}

	private int dmID = 0;
	
	private String dmName = null;

}
