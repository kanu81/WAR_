package com.es.surfbi.dao;

public interface IExcelStatus {
	/**
	 * 
	 *  STORE INFO CHANGE ERROR MESSAGES
	 */
	String STATE_TERRITORY_CHAIN_ABSENT =  "State @STATE@ or Territory @TERRITORY@ or Chain @CHAIN@ not provided for creation of Store @STORENAME@ :";
	String STATE_INVALID = "Invalid State name @STATE@. Unable to create/update Store @STORENAME@ :";
	String TERRITORY_INVALID = "Invalid Territory name @TERRITORY@. Unable to create/update Store @STORENAME@ :";
	String MERCHANT_INVALID = "Invalid Merchant/Chain @CHAIN@. Unable to create/update Store @STORENAME@ :";
	String STATE_TERRITORY_CHAIN_INVALID = "State @STATE@ or Territory @TERRITORY@ or Chain @CHAIN@ does not exist. Unable to create/update Store @STORENAME@ :";
	String STORE_ABSENT_DELETE = "Store name is not provided for deletion :";
	String STORE_INVALID_STORE_DELETE = "Invalid Store name @STORENAME@. Unable to delete Store :";
	/**
	 * 
	 *  STORE INTERACTIVE CHANGE ERROR MESSAGES
	 */
	String QUANTITY_INVALID_ADD = "Invalid quantity @QUANTITY@ entered for creation of an interactive for Store @STORENAME@. Unable to create/update interactive:";
    String MODEL_INVALID_ADD_INTERACTIVE = "Invalid Model @MODEL@ for creation of interactive for Store @STORENAME@. Unable to create/update interactive:";
    String MODEL_ABSENT_ADD_INTERACTIVE = "Model not provided for creation of interactive for Store @STORENAME@ :";
    String STORE_INVALID_INTERACTIVE_ADD_UPD = "Invalid Store name @STORENAME@. Unable to create/update  Store Interactives:";
    String MODEL_INVALID_UPD_INTERACTIVE = "Invalid Model @MODEL@ or Current Console Serial Number @CONSOLE@. Unable to update interactive for Store @STORENAME@ :";
    String MODEL_ABSENT_UPD_INTERACTIVE = "Model @MODEL@ or Current Console Serial Number @CONSOLE@ is not provided. Unable to update interactive for Store @STORENAME@ :";
    String STORE_INVALID_INTERACTIVE_UPDATE = " Invalid Store name @STORENAME@. Unable to update interactive for Store :";
    String MODEL_INVALID_DEL_INTERACTIVE = "Invalid Model @MODEL@ or Current Console Serial Number @CONSOLE@. Unable to delete interactive for Store @STORENAME@ :";
	String QUANTITY_INVALID_DEL = "Invalid quantity @QUANTITY@ for interactive. Unable to delete interactive for Store @STORENAME@ :";
	String STORE_INVALID_INTERACTIVE_DELETE = "Invalid Store name @STORENAME@. Unable to delete interactive for Store :";
	String MODEL_ABSENT_DEL_INTERACTIVE = "Invalid Model @MODEL@ for creation of interactive for Store @STORENAME@. Unable to delet interactive:";
	// Format exceptions
	String INVALID_QUANTITY = "Invalid quantity @QUANTITY@. Unable to create/update/delete interactive for Store @STORENAME@ :";
	String INVALID_FIXTURE_NAME= "Invalid Fixture Number @FIXTURE@. Unable to create/update/delete Interactive for Store @STORENAME@ :";
	/*
	 * 
	 *  STORE TRANSIT-GEOGRAPHY TRAITS CHANGE ERROR MESSAGES
	 */
	String STORE_ABSENT_TRANSIT_ADD = "Store name not provided for creation of Store Transit-Geographical Trait @CATEGORY@ :";
	String STORE_INVALID_TRANSIT_ADD = "Invalid Store name @STORENAME@. Unable to create/update Store Transit-Geographical Trait @CATEGORY@ :";
	String STORE_ABSENT_TRANSIT_DELETE = "Store name not provided. Unable to delete Store Transit-Geographical Trait @CATEGORY@ :";
	String CATEGORY_INVALID_TRANSIT_DELETE = "Category @CATEGORY@ does not exist. Unable to delete Store Transit-Geographical Trait for Store @STORENAME@ :";
	String STORE_INVALID_TRANSIT_DELETE = "Invalid Store name @STORENAME@ . Unable to delete Store Transit-Geographical Trait @CATEGORY@ :";
	/*
	 * 
	 *  STORE PROFILE TRAITS CHANGE ERROR MESSAGES
	 */
	String STORE_ABSENT_PROFILE_ADD ="Store name not provided for creation of Store Profile Trait @CATEGORY@ :";
	String STORE_INVALID_PROFILE_ADD = "Invalid Store name @STORENAME@ . Unable to create/update Store Profile Trait @CATEGORY@ :";
    String STORE_ABSENT_PROFILE_DELETE = "Store name not provided. Unable to delete Store Profile Trait @CATEGORY@ :";
    String CATEGORY_INVALID_PROFILE_DELETE = "Category @CATEGORY@  does not exist. Unable to delete Store Profile Trait for Store @STORENAME@ :";
	String STORE_INVALID_PROFILE_DELETE = "Invalid Store Name @STORENAME@. Unable to delete Store Profile Trait @CATEGORY@ :";

}
