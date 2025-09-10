package com.es.surfbi.parsers;

import java.util.ArrayList;
import java.util.List;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

import com.es.surfbi.dto.MyAppDTO;

public class MyAppsParser extends DefaultHandler {
	
	private List<MyAppDTO> myApps;
	private MyAppDTO myAppDTO;
	
	public MyAppsParser(){
		myApps = new ArrayList<MyAppDTO>();
	}
	
	public void startElement(String uri, String localName, String element, Attributes attributes) throws SAXException 
	{
		super.startElement(uri, localName, element, attributes);
		if(element.equalsIgnoreCase("MyApp"))
		{
			myAppDTO = new MyAppDTO();
			if(attributes.getValue("appType") != null && attributes.getValue("appType").trim().length() > 0){
				myAppDTO.setAppType(attributes.getValue("appType"));
			}
		}
		
		if(element.equalsIgnoreCase("AppInfo"))
		{
			if(attributes.getValue("detail") != null && attributes.getValue("detail").trim().length() > 0){
				myAppDTO.setDetail(attributes.getValue("detail"));
			}
			if(attributes.getValue("key") != null && attributes.getValue("key").trim().length() > 0){
				myAppDTO.setKey(attributes.getValue("key"));
			}
			if(attributes.getValue("value") != null && attributes.getValue("value").trim().length() > 0){
				myAppDTO.setValue(attributes.getValue("value"));
			}
		}
	}
	public void endElement(String uri, String localName, String element) throws SAXException 
	{
		super.endElement(uri, localName, element);
		
		if(element.equalsIgnoreCase("AppInfo"))
		{
			myApps.add(myAppDTO);
			myAppDTO = null;
		}
		
		
	}
	public void characters(char[] ch, int start, int length) throws SAXException{
		super.characters(ch, start, length);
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

	public List<MyAppDTO> getMyApps() {
		return myApps;
	}

	public void setMyApps(List<MyAppDTO> myApps) {
		this.myApps = myApps;
	}	
}
