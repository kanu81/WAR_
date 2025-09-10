package com.es.surfbi.parsers;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

import com.es.surfbi.dto.UserDTO;

public class LoginParser extends DefaultHandler {
	
	private UserDTO userDTO	=	null;
	String eleVal	=	null;
	
	public LoginParser() {
		userDTO	=	new UserDTO();
	}

	public void startElement(String uri, String localName, String element, Attributes attributes) throws SAXException 
	{
		super.startElement(uri, localName, element, attributes);
		eleVal	=	null;
	}

	public void endElement(String uri, String localName, String element) throws SAXException 
	{
		super.endElement(uri, localName, element);
		//System.out.println("element : " + element + " - " + eleVal);
		if (element.contains("message")) {
			userDTO.setMessage(eleVal);
		}
		if (element.contains("success")) {
			userDTO.setSuccess(eleVal);
		}
		if (element.contains("firstTimeLogin")) {
			userDTO.setFirstTimeLogin(eleVal);
		}
		if (element.contains("install_id")) {
			userDTO.setInstallId(eleVal);
		}
		if (element.contains("role_id")) {
			userDTO.setRoleId(eleVal);
		}
		
		if (element.contains("first_name")) {
			userDTO.setFirstName(eleVal);
		}
		if (element.contains("last_name")) {
			userDTO.setLastName(eleVal);
		}
		
		if (element.contains("upgrade")) {
			userDTO.setUpgrade(eleVal);
		}
		if (element.contains("user_id")) {
			userDTO.setUserId(Integer.parseInt(eleVal));
		}			
		if (element.contains("androidLoc")) {
			userDTO.setAndroidLoc(eleVal);
		}
		if (element.contains("authType")) {
			userDTO.setAuthType(eleVal);
		}
		if (element.contains("companyName")) {
			userDTO.setCompanyName(eleVal);
		}
		if (element.contains("eed")) {
			userDTO.setEed(eleVal);
		}
		if (element.contains("esd")) {
			userDTO.setEsd(eleVal);
		}	
		if (element.contains("email_id")) {
			userDTO.setEmail_id(eleVal);
		}
		if (element.contains("phoneNumber")) {
			userDTO.setPhoneNumber(eleVal);
		}
		if (element.contains("status")) {
			userDTO.setStatus(eleVal);
		}
		if (element.contains("tenantName")) {
			userDTO.setTenantName(eleVal);
		}
		if (element.contains("unAcceptedLicFiles")) {
			userDTO.setUnAcceptedLicFiles(eleVal);
		}	
		if (element.contains("url")) {
			userDTO.setUrl(eleVal);
		}
		if (element.contains("userType")) {
			userDTO.setUserType(eleVal);
		}
		if (element.contains("errorCode")) {
			userDTO.setErrorCode(eleVal);
		}	
		if (element.contains("userName")) {
			userDTO.setUserName(eleVal);
		}
		if (element.contains("session_id")) {
			userDTO.setSession_id(eleVal);
		}
		if (element.contains("show_changePassword")) {
			userDTO.setShow_changePassword(eleVal);
		}
		if (element.contains("roleName")) {
			userDTO.setRoleName(eleVal);
		}
		
	}

	public UserDTO getUserDTO() {
		return userDTO;
	}

	public void setUserDTO(UserDTO userDTO) {
		this.userDTO = userDTO;
	}
	
	public void characters(char[] ch, int start, int length) throws SAXException {
		super.characters(ch, start, length);
		eleVal = new String(ch, start, length);
	}

	public void warning(SAXParseException exception) {
		System.err.println("[Warning]: " + exception.getMessage());
		return;
	}

	public void error(SAXParseException exception) {
		System.err.println("[Error]: " + exception.getMessage());
		return;
	}

	public void fatalError(SAXParseException exception) throws SAXException {
		System.err.println("[Fatal Error]: " + exception.getMessage());
		throw exception;
	}
}
