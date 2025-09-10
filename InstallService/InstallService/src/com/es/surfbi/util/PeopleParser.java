package com.es.surfbi.util;

import java.util.ArrayList;
import java.util.List;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

public class PeopleParser extends DefaultHandler {
	
	//private List<PeopleDTO> peopleDTOs	=	null;
	private String userId = null;
	private	String eleVal	=	null;
	
	public PeopleParser() {
		// TODO Auto-generated constructor stub
	//	peopleDTOs	=	new ArrayList<PeopleDTO>();
	}

	public void startElement(String uri, String localName, String element, Attributes attributes) throws SAXException 
	{
		super.startElement(uri, localName, element, attributes);
		eleVal	=	null;
		
		if(element != null && element.contains("user_id")) {
			userId = new String();
		} 
		
	}	

	public void endElement(String uri, String localName, String element) throws SAXException 
	{
		super.endElement(uri, localName, element);
		if (element.contains("user_id")) {
			userId = eleVal;
		}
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
	
	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}


}
