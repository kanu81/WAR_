package com.es.surfbi.parsers;

import java.util.ArrayList;
import java.util.List;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

import com.es.surfbi.dto.DataSourceDTO;


public class DataSourcesParser extends DefaultHandler {
	
	private List<DataSourceDTO> dataSourceDTOs	=	null;
	private DataSourceDTO dataSourceDTO	=	null;
	String eleVal	=	null;
	
	public DataSourcesParser() {
		dataSourceDTOs	=	new ArrayList<DataSourceDTO>();
	}

	public void startElement(String uri, String localName, String element, Attributes attributes) throws SAXException 
	{
		super.startElement(uri, localName, element, attributes);
		eleVal	=	null;
		if(element != null && element.contains("return")) {
			dataSourceDTO	=	new DataSourceDTO();
		}
	}

	public void endElement(String uri, String localName, String element) throws SAXException 
	{
		super.endElement(uri, localName, element);
		//System.out.println("element : " + element + " - " + eleVal);
		if (element.contains("SOURCE_STRING")) {
			dataSourceDTO.setSourceString(eleVal);
		}
		if (element.contains("SOURCE_TYPE")) {
			dataSourceDTO.setSourceType(eleVal);
		}
		if (element.contains("source_id")) {
			dataSourceDTO.setSourceId(eleVal);
		}
		
		if(element.contains("return")) {
			dataSourceDTOs.add(dataSourceDTO);
		}
		
	}

		
	public List<DataSourceDTO> getDataSourceDTO() {
		return dataSourceDTOs;
	}

	public void setDataSourceDTO(List<DataSourceDTO> dataSourceDTO) {
		this.dataSourceDTOs = dataSourceDTO;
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
