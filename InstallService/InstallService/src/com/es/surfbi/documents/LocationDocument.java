package com.es.surfbi.documents;

import java.util.ArrayList;

import com.es.surfbi.util.GeoAPI;



public class LocationDocument extends BaseDocument {

  public String sourceLocationId;
  public String address1;
  public String address2;
  public String address3;
  public String address4;
  public String city;
  public String zip;
  public String state;
  public String country = "US"; //default value
  public Double latitude;
  public Double longitude;
  public String label;
  public String isTaxable;
  public String taxID;
  public String approveStatus;
  public ArrayList<String> contactIds;
  public String masterAddress;
public String address;
  public void defaultForInsert(String tenantId) {
	    // get geo location if not already known
	    if (latitude == null || longitude == null) {
	      LocationDocument newDocument = GeoAPI.getGeoCode((LocationDocument)
	              this, tenantId);
	      this.latitude = newDocument.latitude;
	      this.longitude = newDocument.longitude;
	    }
	  }
  private String addAddress(String completeAddress, String addressPart, String delimeter){
	  if(addressPart !=null && !"".equals(addressPart)){
		  addressPart = addressPart.replace("'", "").replace("&", "and");
		  if (!"".equals(completeAddress)) {
			completeAddress = completeAddress + delimeter + addressPart;
		  }else{
			  completeAddress = addressPart;
		  }
		}
	  return completeAddress;
  }
  @Override
	public String toString() {
		// TODO Auto-generated method stub
		String completeAddress = "";
		/*if(userDefined != null && userDefined.size() > 0){
			Object object = userDefined.get("approvalStatus");
			if(object instanceof String){
				if("New".equalsIgnoreCase((String) object))
					completeAddress = "*";
			}
		}*/
		// completeAddress = addAddress(completeAddress, label, " - ");
		completeAddress = addAddress(completeAddress, address1, ", ");
		completeAddress = addAddress(completeAddress, address2, ", ");
		completeAddress = addAddress(completeAddress, city, ", ");
		completeAddress = addAddress(completeAddress, state, ", ");
		completeAddress = addAddress(completeAddress, country, ", ");
		completeAddress = addAddress(completeAddress, zip, " - ");
		
	  	return completeAddress;
	}

}
