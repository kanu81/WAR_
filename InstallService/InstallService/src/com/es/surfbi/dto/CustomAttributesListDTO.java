package com.es.surfbi.dto;

import java.util.ArrayList;
import java.util.List;

public class CustomAttributesListDTO {

	private List<CustomAttributeDTO> customAttrList = null;
	
	private List<String> customAttrNameList = null;

	public List<CustomAttributeDTO> getCustomAttrList() {
		return customAttrList;
	}

	public void setCustomAttrList(List<CustomAttributeDTO> customAttrList) {
		this.customAttrList = customAttrList;
	}
	
	public void addCustomAttrList(CustomAttributeDTO customAttr) {
		if(this.customAttrList == null)
			this.customAttrList = new ArrayList<CustomAttributeDTO>();
		this.customAttrList.add(customAttr);
	}

	public List<String> getCustomAttrNameList() {
		return customAttrNameList;
	}

	public void setCustomAttrNameList(List<String> customAttrNameList) {
		this.customAttrNameList = customAttrNameList;
	}
	public void addCustomAttrNameList(String customAttrName) {
		if(this.customAttrNameList == null)
			this.customAttrNameList = new ArrayList<String>();
		this.customAttrNameList.add(customAttrName);
	}
	
}
