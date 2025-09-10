package com.es.surfbi.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class StoreHeaderDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String Chain = "";
	
	private String Status = "";
	
	private String MATSSequenceID = "";
	
	private String StoreNum = "";
	
	private String StoreName = "";
	
	private String Address = "";
	
	private String Address2 = "";
	
	private String City = "";
	
	private String State = "";
	
	private String Zip = "";
	
	private String Phone = "";
	
	private String Territory = "";
	
	private String TID = "";
	
	private String RepFirstName = "";
	
	private String RepLastName = "";
	
	private String RepSTATUS = "";
	
	private String repId = "";
	
	private String DmFirstName = "";
	
	private String DmLastName = "";
	
	private String DmLocation = "";
	
	private String RmLocation = "";
	
	private String RMfisrtName = "";
	
	private String RMlastName = "";
	
	private String ACV = "";
	
	private List<StoreItemsDTO> storeItemsDTO = new ArrayList<StoreItemsDTO>();
	
	private StoreProfileArchwayDTO storeProfileDTO =  new StoreProfileArchwayDTO();

	


	public String getChain() {
		return Chain;
	}

	public void setChain(String chain) {
		Chain = chain;
	}

	public String getStatus() {
		return Status;
	}

	public void setStatus(String status) {
		Status = status;
	}

	public String getMATSSequenceID() {
		return MATSSequenceID;
	}

	public void setMATSSequenceID(String mATSSequenceID) {
		MATSSequenceID = mATSSequenceID;
	}

	public String getStoreNum() {
		return StoreNum;
	}

	public void setStoreNum(String storeNum) {
		StoreNum = storeNum;
	}

	public String getStoreName() {
		return StoreName;
	}

	public void setStoreName(String storeName) {
		StoreName = storeName;
	}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		Address = address;
	}

	public String getAddress2() {
		return Address2;
	}

	public void setAddress2(String address2) {
		Address2 = address2;
	}

	public String getCity() {
		return City;
	}

	public void setCity(String city) {
		City = city;
	}

	public String getState() {
		return State;
	}

	public void setState(String state) {
		State = state;
	}

	public String getZip() {
		return Zip;
	}

	public void setZip(String zip) {
		Zip = zip;
	}

	public String getPhone() {
		return Phone;
	}

	public void setPhone(String phone) {
		Phone = phone;
	}

	public String getTerritory() {
		return Territory;
	}

	public void setTerritory(String territory) {
		Territory = territory;
	}

	public String getTID() {
		return TID;
	}

	public void setTID(String tID) {
		TID = tID;
	}

	public String getRepFirstName() {
		return RepFirstName;
	}

	public void setRepFirstName(String repFirstName) {
		RepFirstName = repFirstName;
	}

	public String getRepLastName() {
		return RepLastName;
	}

	public void setRepLastName(String repLastName) {
		RepLastName = repLastName;
	}

	public String getRepSTATUS() {
		return RepSTATUS;
	}

	public void setRepSTATUS(String repSTATUS) {
		RepSTATUS = repSTATUS;
	}

	public String getRepId() {
		return repId;
	}

	public void setRepId(String repId) {
		this.repId = repId;
	}

	public String getDmFirstName() {
		return DmFirstName;
	}

	public void setDmFirstName(String dmFirstName) {
		DmFirstName = dmFirstName;
	}

	public String getDmLastName() {
		return DmLastName;
	}

	public void setDmLastName(String dmLastName) {
		DmLastName = dmLastName;
	}

	public String getDmLocation() {
		return DmLocation;
	}

	public void setDmLocation(String dmLocation) {
		DmLocation = dmLocation;
	}

	public String getRmLocation() {
		return RmLocation;
	}

	public void setRmLocation(String rmLocation) {
		RmLocation = rmLocation;
	}

	public String getRMfisrtName() {
		return RMfisrtName;
	}

	public void setRMfisrtName(String rMfisrtName) {
		RMfisrtName = rMfisrtName;
	}

	public String getRMlastName() {
		return RMlastName;
	}

	public void setRMlastName(String rMlastName) {
		RMlastName = rMlastName;
	}

	public String getACV() {
		return ACV;
	}

	public void setACV(String aCV) {
		ACV = aCV;
	}

	public List<StoreItemsDTO> getStoreItemsDTO() {
		return storeItemsDTO;
	}

	public void setStoreItemsDTO(List<StoreItemsDTO> storeItemsDTO) {
		this.storeItemsDTO = storeItemsDTO;
	}

	public StoreProfileArchwayDTO getStoreProfileDTO() {
		return storeProfileDTO;
	}

	public void setStoreProfileDTO(StoreProfileArchwayDTO storeProfileDTO) {
		this.storeProfileDTO = storeProfileDTO;
	}
	
	

}
