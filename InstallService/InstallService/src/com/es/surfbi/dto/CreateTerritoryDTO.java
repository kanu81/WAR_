package com.es.surfbi.dto;

import java.io.Serializable;

public class CreateTerritoryDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int id = 0;
	
	private String code = "";
	
	private String name = "";
	
	private int districtId = 0;;
	
	private int merchandiserId = 0;
	
	private String country = "";
	
	private int territoryType = 0;
	
	private String createdBy = "";
	
	private String districtName = "";
	
    private int storeId = 0;
			

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getDistrictId() {
		return districtId;
	}

	public void setDistrictId(int districtId) {
		this.districtId = districtId;
	}

	public int getMerchandiserId() {
		return merchandiserId;
	}

	public void setMerchandiserId(int merchandiserId) {
		this.merchandiserId = merchandiserId;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public int getTerritoryType() {
		return territoryType;
	}

	public void setTerritoryType(int territoryType) {
		this.territoryType = territoryType;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getDistrictName() {
		return districtName;
	}

	public void setDistrictName(String districtName) {
		this.districtName = districtName;
	}
	
    public int getStoreId() {
        return storeId;
    }

    public void setStoreId(int storeId) {
        this.storeId = storeId;
    }

}
