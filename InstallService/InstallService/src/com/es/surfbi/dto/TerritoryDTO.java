package com.es.surfbi.dto;

import java.io.Serializable;

public class TerritoryDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private int territoryId = 0;
	
	private String territoryName = null;
	
	private String districtName = null;
	
	private int storeCount = 0;
	
	private String rep = null;
	
    private int merchStoresCount = 0;
    
    private int remoteStoresCount = 0;

	public int getTerritoryId() {
		return territoryId;
	}

	public void setTerritoryId(int territoryId) {
		this.territoryId = territoryId;
	}

	public String getTerritoryName() {
		return territoryName;
	}

	public void setTerritoryName(String territoryName) {
		this.territoryName = territoryName;
	}

	public String getDistrictName() {
		return districtName;
	}

	public void setDistrictName(String districtName) {
		this.districtName = districtName;
	}

	public int getStoreCount() {
		return storeCount;
	}

	public void setStoreCount(int storeCount) {
		this.storeCount = storeCount;
	}

	public String getRep() {
		return rep;
	}

	public void setRep(String rep) {
		this.rep = rep;
	}

    public int getMerchStoresCount() {
        return merchStoresCount;
    }

    public void setMerchStoresCount(int merchStoresCount) {
        this.merchStoresCount = merchStoresCount;
    }

    public int getRemoteStoresCount() {
        return remoteStoresCount;
    }

    public void setRemoteStoresCount(int remoteStoresCount) {
        this.remoteStoresCount = remoteStoresCount;
    }
	
	}