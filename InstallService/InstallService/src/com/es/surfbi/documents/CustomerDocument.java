package com.es.surfbi.documents;

import java.util.ArrayList;

public class CustomerDocument extends BaseDocument  {
	
	public String id;
	public String sourceCustomerAccountId;
	public String sourceSystem;
	public String customerAccountNumber;
	public String customerName;
	public String customerAddress;
	public LocationDocument customerLocation;
	public String customerCategory;
	public String customerType;
	public LocationDocument billingLocation;
	public LocationDocument shippingLocation;
	public String schedulingArea;
	public String primaryCustomerPhone;
	public String customerPhone2;
	public String customerPhone3;
	public Double creditLimit;
    public String creditLimitCurrency;
    public Double pendingInvoiceAmount;
    public String priceListName;
    public String priceListId;
    public Double availedCreditLimitPercentage;
	public String customerWebsite;
	public String customerEmail;
	public String customerRating;
	public String customerRepName;
	public String sourceCustomerRepId;
	public String customerRepId;
	public String taxable;
	public String notes1;
	public String parentCustomerName;
	public String termName;
	public String onHold;
	public String taxID;
	public boolean isPerson;
	
	public ArrayList<String> customerLocations;
	public ArrayList<String> billingLocations;
	public ArrayList<String> shippingLocations;
	public String sourceCustomerId;
	public String parentCustomerId;
	public String parentSourceCustomerId;
	public String currency;
	public String serviceLead;
	public String serviceLeadId;
	public String shippingMethod;
	public String description;
	public String getCustomerAddress() {
		return customerAddress;
	}
	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}
	public void setCustomerLocation(LocationDocument customerLocation) {
		this.customerLocation = customerLocation;
	}
	public void setBillingLocation(LocationDocument billingLocation) {
		this.billingLocation = billingLocation;
	}
	public void setShippingLocation(LocationDocument shippingLocation) {
		this.shippingLocation = shippingLocation;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getSourceCustomerAccountId() {
		return sourceCustomerAccountId;
	}
	public void setSourceCustomerAccountId(String sourceCustomerAccountId) {
		this.sourceCustomerAccountId = sourceCustomerAccountId;
	}
	public String getSourceSystem() {
		return sourceSystem;
	}
	public void setSourceSystem(String sourceSystem) {
		this.sourceSystem = sourceSystem;
	}
	public String getCustomerAccountNumber() {
		return customerAccountNumber;
	}
	public void setCustomerAccountNumber(String customerAccountNumber) {
		this.customerAccountNumber = customerAccountNumber;
	}
	public String getCustomerName() {
		return customerName;
	}
	public LocationDocument getCustomerLocation() {
		return customerLocation;
	}
	public LocationDocument getBillingLocation() {
		return billingLocation;
	}
	public LocationDocument getShippingLocation() {
		return shippingLocation;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
		
	
	public String getCustomerCategory() {
		return customerCategory;
	}
	public void setCustomerCategory(String customerCategory) {
		this.customerCategory = customerCategory;
	}
	
	public String getSchedulingArea() {
		return schedulingArea;
	}
	public void setSchedulingArea(String schedulingArea) {
		this.schedulingArea = schedulingArea;
	}
	public String getPrimaryCustomerPhone() {
		return primaryCustomerPhone;
	}
	public void setPrimaryCustomerPhone(String primaryCustomerPhone) {
		this.primaryCustomerPhone = primaryCustomerPhone;
	}
	public String getCustomerPhone2() {
		return customerPhone2;
	}
	public void setCustomerPhone2(String customerPhone2) {
		this.customerPhone2 = customerPhone2;
	}
	public String getCustomerPhone3() {
		return customerPhone3;
	}
	public void setCustomerPhone3(String customerPhone3) {
		this.customerPhone3 = customerPhone3;
	}
	public String getCustomerLocationId() {
		if(customerLocations != null && customerLocations.size() > 0)
			return customerLocations.get(0);
		return null;
	}
	public String getShippingLocationId() {
		if(shippingLocations != null && shippingLocations.size() > 0)
				return shippingLocations.get(0);
		return null;
	}
	public String getBillingLocationId() {
		if(billingLocations != null && billingLocations.size() > 0)
			return billingLocations.get(0);
		return null;
	}
	
	
	public String getShippingAddress() {
		if(shippingLocation != null)
			return shippingLocation.toString();
		return null;
	}
	
	public String getBillingAddress() {
		if(shippingLocation != null)
			return shippingLocation.toString();
		return null;
	}

}
