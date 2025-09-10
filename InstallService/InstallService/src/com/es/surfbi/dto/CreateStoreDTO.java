package com.es.surfbi.dto;

import java.io.Serializable;

public class CreateStoreDTO implements Serializable {
	
private static final long serialVersionUID = 1L;
	
	private int merchantAssociation = 0; 
	private int storeNumber = 0;
	private String storeName = null;
	private String address = null;
	private String address2= null;
	private String city = null;
	private String zipCode = null;
	private int stateOrProv = 0;
	private String phone  = null;
	private String storeRating  = null;
	private int territory = 0;
	private String territoryName = null;
	private String merchandiserName = null;
	private String latitude = null;
	private String longitude = null;
    private String storeType = null;    
	
	
	public int getMerchantAssociation() {
		return merchantAssociation;
	}
	public void setMerchantAssociation(int merchantAssociation) {
		this.merchantAssociation = merchantAssociation;
	}
	public int getStoreNumber() {
		return storeNumber;
	}
	public void setStoreNumber(int storeNumber) {
		this.storeNumber = storeNumber;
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
	public String getAddress2() {
		return address2;
	}
	public void setAddress2(String address2) {
		this.address2 = address2;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getZipCode() {
		return zipCode;
	}
	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}
	public int getStateOrProv() {
		return stateOrProv;
	}
	public void setStateOrProv(int stateOrProv) {
		this.stateOrProv = stateOrProv;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getStoreRating() {
		return storeRating;
	}
	public void setStoreRating(String storeRating) {
		this.storeRating = storeRating;
	}
	public int getTerritory() {
		return territory;
	}
	public void setTerritory(int territory) {
		this.territory = territory;
	}
	public String getTerritoryName() {
		return territoryName;
	}
	public void setTerritoryName(String territoryName) {
		this.territoryName = territoryName;
	}
	public String getMerchandiserName() {
		return merchandiserName;
	}
	public void setMerchandiserName(String merchandiserName) {
		this.merchandiserName = merchandiserName;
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
