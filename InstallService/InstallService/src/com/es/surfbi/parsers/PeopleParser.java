package com.es.surfbi.parsers;

import java.util.ArrayList;
import java.util.List;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

import com.es.surfbi.dto.PeopleDTO;
import com.es.surfbi.dto.RoleDTO;
import com.es.surfbi.util.SurfBIUtil;


public class PeopleParser extends DefaultHandler {
	
	//private List<PeopleDTO> peopleDTOs	=	null;
	private PeopleDTO peopleDTO	=	null;
	private List<RoleDTO> roleDTOs = null;
	private RoleDTO roleDTO = null;
	String eleVal	=	null;
	
	public PeopleParser() {
		// TODO Auto-generated constructor stub
	//	peopleDTOs	=	new ArrayList<PeopleDTO>();
	}

	public void startElement(String uri, String localName, String element, Attributes attributes) throws SAXException 
	{
		super.startElement(uri, localName, element, attributes);
		eleVal	=	null;
		
		if(element != null && element.contains("return")) {
			peopleDTO	=	new PeopleDTO();
		} 
		if(element != null && element.endsWith("roleDTOs")) {
			roleDTOs = new ArrayList<RoleDTO>();
		}
		if(element != null && element.endsWith("roleDTO")) {
			roleDTO = new RoleDTO();
		}
		
	}	

	public void endElement(String uri, String localName, String element) throws SAXException 
	{
		super.endElement(uri, localName, element);
		//System.out.println("element : " + element + " - " + eleVal);
		if (element.contains("authType")) {
			peopleDTO.setAuthType(eleVal);
		}
		if (element.contains("password")) {
			 
			try {
				peopleDTO.setPassword((eleVal != null && eleVal.length() > 0) ? SurfBIUtil.decrypt(eleVal) : null);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
		if (element.contains("sourceId")) {
			peopleDTO.setSourceId(eleVal);
		}
		
		if(element != null && element.endsWith("roleName")) {
			if(roleDTO != null && eleVal != null) {
				roleDTO.setRoleName(eleVal);
			}
		}
		
		if (element.endsWith("roleDTO")) {
			roleDTOs.add(roleDTO);
			roleDTO = null;
		}
		
		if (element.endsWith("roleDTOs")) {
			peopleDTO.setRoleDTOs(roleDTOs);
		}
		
	}

		
	public PeopleDTO getPeopleDTO() {
		return peopleDTO;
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
