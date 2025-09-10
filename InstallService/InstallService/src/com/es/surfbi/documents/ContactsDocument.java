package com.es.surfbi.documents;

public class ContactsDocument  extends BaseDocument {
	//public String id;
	public String firstName;
    public String middleName;
    public String lastName;
    public String position;
    public String cellPhone;
    public String faceTime;
    public String email1;
    public String email2;
    public String skype;
    public String fullName;
    public String prefix;
    public String suffix;
    public String companyName;
    public String initial;
    public String shortName;
    public String phone1;
    public String phone2;
    public String fax;
    public String URL1;
    public String URL2;
    public String pager;
	public String sourceContactId;
	public String contactType;
	public String lineOfBusiness;
	
	public String toString(){
		String contactname = companyName + " - ";
		if((firstName != null && !"".equals(firstName)) || (lastName != null && !"".equals(lastName))){
			if(firstName != null && !"".equals(firstName))
				contactname += firstName;
			if(lastName != null && !"".equals(lastName))
				contactname += " " + lastName;
		}else{
			if(shortName != null)
				contactname += shortName;
		}
		return contactname;	
	}

	public String getFullName(){
		String name = "";
		name = name
				+ (prefix == null ? ""
						: prefix);
		name = name
				+ " "
				+ (initial == null ? ""
						: initial);
		name = name + " " + (firstName == null ? ""
				: firstName);
		name = name
				+ " "
				+ (middleName == null ? ""
						: middleName);
		name = name + " " + (lastName == null ? ""
				: lastName);
		name = name
				+ " "
				+ (suffix == null ? ""
						: suffix);
		return name;
	}
}
