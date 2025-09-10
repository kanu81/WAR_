package com.es.surfbi.dto;

import java.io.Serializable;

public class TransitGeographyDTO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String storeName = null;
	private String transitGeographyCategory = null;
	private String trait = null;
	private String action = null;
	public String getStoreName() {
		return storeName;
	}
	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}
	public String getTransitGeographyCategory() {
		return transitGeographyCategory;
	}
	public void setTransitGeographyCategory(String transitGeographyCategory) {
		this.transitGeographyCategory = transitGeographyCategory;
	}
	public String getTrait() {
		return trait;
	}
	public void setTrait(String trait) {
		this.trait = trait;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	

}
