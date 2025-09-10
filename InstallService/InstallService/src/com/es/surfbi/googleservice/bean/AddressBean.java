package com.es.surfbi.googleservice.bean;

import java.io.Serializable;

public class AddressBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3401786251670611356L;

	
	private String addressType = null;
	private String completeFormattedAddress = null;
	private String streetNumber = null;
	private String streetName = null;
	private String city = null;
	private String county = null;
	private String state = null;
	private String country = null;
	private String zipCode = null;
	private String addressGranularityLevel = null;
	private double latitude = 0;
	private double longitude = 0;
	private String distance = null;
	private String estimatedTime = null;
	
	public String getDistance() {
		return distance;
	}
	public void setDistance(String distance) {
		this.distance = distance;
	}
	public String getEstimatedTime() {
		return estimatedTime;
	}
	public void setEstimatedTime(String estimatedTime) {
		this.estimatedTime = estimatedTime;
	}
	/**
	 * @return the addressType
	 */
	public String getAddressType() {
		return addressType;
	}
	/**
	 * @param addressType the addressType to set
	 */
	public void setAddressType(String addressType) {
		this.addressType = addressType;
	}
	/**
	 * @return the completeFormattedAddress
	 */
	public String getCompleteFormattedAddress() {
		return completeFormattedAddress;
	}
	/**
	 * @param completeFormattedAddress the completeFormattedAddress to set
	 */
	public void setCompleteFormattedAddress(String completeFormattedAddress) {
		this.completeFormattedAddress = completeFormattedAddress;
	}
	/**
	 * @return the streetNumber
	 */
	public String getStreetNumber() {
		return streetNumber;
	}
	/**
	 * @param streetNumber the streetNumber to set
	 */
	public void setStreetNumber(String streetNumber) {
		this.streetNumber = streetNumber;
	}
	/**
	 * @return the streetName
	 */
	public String getStreetName() {
		return streetName;
	}
	/**
	 * @param streetName the streetName to set
	 */
	public void setStreetName(String streetName) {
		this.streetName = streetName;
	}
	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}
	/**
	 * @param city the city to set
	 */
	public void setCity(String city) {
		this.city = city;
	}
	/**
	 * @return the state
	 */
	public String getState() {
		return state;
	}
	/**
	 * @param state the state to set
	 */
	public void setState(String state) {
		this.state = state;
	}
	/**
	 * @return the country
	 */
	public String getCountry() {
		return country;
	}
	/**
	 * @param country the country to set
	 */
	public void setCountry(String country) {
		this.country = country;
	}
	/**
	 * @return the addressGranularityLevel
	 */
	public String getAddressGranularityLevel() {
		return addressGranularityLevel;
	}
	/**
	 * @param addressGranularityLevel the addressGranularityLevel to set
	 */
	public void setAddressGranularityLevel(String addressGranularityLevel) {
		this.addressGranularityLevel = addressGranularityLevel;
	}
	/**
	 * @return the latitude
	 */
	public double getLatitude() {
		return latitude;
	}
	/**
	 * @param latitude the latitude to set
	 */
	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}
	/**
	 * @return the longitude
	 */
	public double getLongitude() {
		return longitude;
	}
	/**
	 * @param longitude the longitude to set
	 */
	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}
	/**
	 * @return the county
	 */
	public String getCounty() {
		return county;
	}
	/**
	 * @param county the county to set
	 */
	public void setCounty(String county) {
		this.county = county;
	}
	/**
	 * @return the zipCode
	 */
	public String getZipCode() {
		return zipCode;
	}
	/**
	 * @param zipCode the zipCode to set
	 */
	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}
}
