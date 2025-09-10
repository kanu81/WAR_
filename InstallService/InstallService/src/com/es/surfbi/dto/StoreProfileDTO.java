package com.es.surfbi.dto;

import java.io.Serializable;

public class StoreProfileDTO implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String storeName = null;
	private String action = null;
	private String storeProfileCategory = null;
	private String trait = null;
	public String getStoreName() {
		return storeName;
	}
	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}
	public String getStoreProfileCategory() {
		return storeProfileCategory;
	}
	public void setStoreProfileCategory(String storeProfileCategory) {
		this.storeProfileCategory = storeProfileCategory;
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
