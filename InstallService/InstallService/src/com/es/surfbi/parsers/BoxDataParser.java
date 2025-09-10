package com.es.surfbi.parsers;

import java.util.ArrayList;
import java.util.Iterator;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import com.es.surfbi.dto.BoxItemDTO;

public class BoxDataParser {
	//private static final String TAG	=	"BoxDataParser";
	ArrayList<BoxItemDTO> boxDataList	=	null;
	
	public BoxDataParser() {
		boxDataList	=	new ArrayList<BoxItemDTO>();
	}
	
	public void parseBoxData(String barsRespString) {
		try {
			JSONParser jsonParser = new JSONParser();
			JSONObject jsonObject = (JSONObject) jsonParser.parse(barsRespString);
			JSONArray entries= (JSONArray) jsonObject.get("entries");
			Iterator i = entries.iterator();
				 
            // take each value from the json array separately
            while (i.hasNext()) {
            	
            	BoxItemDTO boxItemDTO	=	new BoxItemDTO();
            	
                JSONObject innerObj = (JSONObject) i.next();
                
                if(innerObj.get("type") != null && !innerObj.get("type").toString().equalsIgnoreCase("")) {
                	boxItemDTO.setType(innerObj.get("type").toString());
                }
                
                if(innerObj.get("id") != null && !innerObj.get("id").toString().equalsIgnoreCase("")) {
                	boxItemDTO.setId(innerObj.get("id").toString());
                }
                
                if(innerObj.get("sequence_id") != null && !innerObj.get("sequence_id").toString().equalsIgnoreCase("")) {
                	boxItemDTO.setSequence_id(innerObj.get("sequence_id").toString());
                }
                
                if(innerObj.get("etag") != null && !innerObj.get("etag").toString().equalsIgnoreCase("")) {
                	boxItemDTO.setEtag(innerObj.get("etag").toString());
                }
                
                if(innerObj.get("name") != null && !innerObj.get("name").toString().equalsIgnoreCase("")) {
                	boxItemDTO.setName(innerObj.get("name").toString());
                }
                
                if(innerObj.get("sha1") != null && !innerObj.get("sha1").toString().equalsIgnoreCase("")) {
                	boxItemDTO.setSha1(innerObj.get("sha1").toString());
                }
                
                boxDataList.add(boxItemDTO);
                //System.out.println("type : "+ innerObj.get("type"));
            }
						
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ArrayList<BoxItemDTO> getBoxItemsList() {
		return boxDataList;
	}
}
