package com.es.surfbi.documents;

import java.util.ArrayList;
import java.util.HashMap;

public class UserDocument extends BaseDocument{

	public String userName;
	  public String password;
	  public String firstName;
	  public String middleName;
	  public String lastName;
	  public String emailId;
	  public String resourceId;
	  public String primaryContactNumber;
	  public String jobCode;
	  public ArrayList<String> assignedOrgIds;
	  public ArrayList<String> assignedRoleIds;
	  public HashMap<String, String> collaborationIdList;
	  public HashMap<String, ArrayList<String>> orgDisplayPreferences;
	  public ArrayList<String> reportPreferences;
	  public String getName(){
		  String employeeName = "";
		         employeeName += lastName + ", " + firstName;
		  
		  return employeeName;
	  }

}
