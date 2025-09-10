package com.es.surfbi.documents;

import java.util.ArrayList;

import com.es.surfbi.dto.Tags;


public class MetersDocument extends BaseDocument{
	 public String sourceMeterId;
	    public String meterName;
	    public String meterNumber;
	    public String meterDescription;
	    public String meterStatusCode;
	    public String meterManufacturer;
	    public String meterType;
	    public String meterSize;
	    public String meterLocation;
	    public ArrayList<Tags> tags;
	    public Boolean isCumulative;
}
