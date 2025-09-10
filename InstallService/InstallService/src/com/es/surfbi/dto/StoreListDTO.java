package com.es.surfbi.dto;

import java.io.Serializable;

public class StoreListDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int storeId = 0;
	
	private String retailer = null;
	
	private String storeName = null;
	
	private String address = null;
	
	private String address2 = null;
	
	private String city = null;
	
	private String state = null;
	
	private int stateId = 0;
	
	private String zip = null;
	
	private String territory  = null;
	
	private int territoryId = 0;
	
	private String repName = null;
	
	private int merchantId = 0;
	
	private String phone = null;
	
	private String territoryStatus  = null;
	
	private int isVisits = 0;
	
	private String dm = null;
	
	private String rm = null;
	
	private String stateAbbr = null;
	
	private String rating = null;
	
	private String StoreNumber = null; 
	
	private String status = null;
	
	private String latitude = null;
	
	private String longitude = null;
   
    private String storeType = null;
	
	public int getStoreId() {
		return storeId;
	}

	public void setStoreId(int storeId) {
		this.storeId = storeId;
	}

	public String getStoreName() {
		return storeName;
	}

	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getZip() {
		return zip;
	}

	public void setZip(String zip) {
		this.zip = zip;
	}

	public String getTerritory() {
		return territory;
	}

	public void setTerritory(String territory) {
		this.territory = territory;
	}

	public String getRepName() {
		return repName;
	}

	public void setRepName(String repName) {
		this.repName = repName;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public int getIsVisits() {
		return isVisits;
	}

	public void setIsVisits(int isVisits) {
		this.isVisits = isVisits;
	}

	public String getRetailer() {
		return retailer;
	}

	public void setRetailer(String retailer) {
		this.retailer = retailer;
	}

	

	public void setPm(String dm) {
		this.dm = dm;
	}

	public String getRm() {
		return rm;
	}

	public void setRm(String rm) {
		this.rm = rm;
	}

	public String getTerritoryStatus() {
		return territoryStatus;
	}

	public void setTerritoryStatus(String territoryStatus) {
		this.territoryStatus = territoryStatus;
	}

	public String getDm() {
		return dm;
	}

	public void setDm(String dm) {
		this.dm = dm;
	}

	public String getStateAbbr() {
		return stateAbbr;
	}

	public void setStateAbbr(String stateAbbr) {
		this.stateAbbr = stateAbbr;
	}

	public String getRating() {
		return rating;
	}

	public void setRating(String rating) {
		this.rating = rating;
	}

	public String getStoreNumber() {
		return StoreNumber;
	}

	public void setStoreNumber(String storeNumber) {
		StoreNumber = storeNumber;
	}

	public int getStateId() {
		return stateId;
	}

	public void setStateId(int stateId) {
		this.stateId = stateId;
	}

	public int getTerritoryId() {
		return territoryId;
	}

	public void setTerritoryId(int territoryId) {
		this.territoryId = territoryId;
	}

	public int getMerchantId() {
		return merchantId;
	}

	public void setMerchantId(int merchantId) {
		this.merchantId = merchantId;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getLatitude() {
		return latitude;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	} 
    public String getStoreType() {
        return storeType;
    }

    public void setStoreType(String storeType) {
        this.storeType = storeType;
    } 

}
