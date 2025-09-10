package com.es.surfbi.dao;

import java.io.IOException;
import java.util.ArrayList;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import com.es.surfbi.dto.BoxItemDTO;
import com.es.surfbi.parsers.BoxDataParser;

public class BoxDataDAO {
	
	private JSONObject jObject;
	private JSONArray jArray;
	
	public BoxDataDAO(String accToken) throws IOException {
		jObject = new JSONObject();
		jArray	=	new JSONArray();
		//fetchBoxData(accToken, "0", true);
	}
	
	public String getBoxData(){
		jArray.add(jObject);
		JSONObject jo	=	new JSONObject();
		jo.put("Root", jArray);
		return jo.toString();
	}
	
	private JSONArray fetchBoxData(String accToken, String folderId, boolean isRoot) throws IOException {
		
		//System.out.println("json : 1 : " + str);
		BoxDataParser bdp	=	new BoxDataParser();
		bdp.parseBoxData(getDataFromServer(accToken, folderId));
		ArrayList<BoxItemDTO> boxItemDTOs	=	bdp.getBoxItemsList();
		
		JSONArray itemArray = new JSONArray();
		
		if(boxItemDTOs != null && boxItemDTOs.size() > 0) {
			//System.out.println("json : folder id : " + folderId + ", data size : " + boxItemDTOs.size());
			for (BoxItemDTO boxItemDTO : boxItemDTOs) {
				JSONObject itemJSON =	getItemJsonObject(boxItemDTO);
				if(boxItemDTO.getType() != null && boxItemDTO.getType().equalsIgnoreCase("folder") && boxItemDTO.getId() != null && !boxItemDTO.getId().equalsIgnoreCase("")) {
					//System.out.println("inside folder checking......++++++++++++++++++++++++++");
					itemJSON.put("ChildSubSet", fetchBoxData(accToken, boxItemDTO.getId(), false));
					itemJSON.put("folder", true);
				}
				else {
					itemJSON.put("folder", false);
				}
				itemArray.add(itemJSON);
			}
		}
		if(isRoot) {
			jObject.put("ChildSubSet", itemArray);	
			jObject.put("folder", true);
			jObject.put("Name", "Root");
			jObject.put("id", "123456");
		}
		return itemArray;
	}
	
	public String getDataFromServer(String accToken, String folderId) throws IOException {
		IBoxDAO boxDAO = DataAccessFactory.instance().getBoxDAO();
		String str	=	boxDAO.fetchFoldersAndFiles(accToken, folderId);
		return str;
	}
	
	public String getBoxUserName(String accToken) {
		IBoxDAO boxDAO = DataAccessFactory.instance().getBoxDAO();
		String str	=	boxDAO.getBoxUserName(accToken);
		return str;
	}
	
	private JSONObject getItemJsonObject(BoxItemDTO boxItemDTO) {
		JSONObject itemJSON = new JSONObject();
		itemJSON.put("type", (boxItemDTO.getType()==null)?"":boxItemDTO.getType());
		itemJSON.put("id", (boxItemDTO.getId()==null)?"":boxItemDTO.getId());
		itemJSON.put("sequence_id", (boxItemDTO.getSequence_id()==null)?"":boxItemDTO.getSequence_id());
		itemJSON.put("etag", (boxItemDTO.getEtag()==null)?"":boxItemDTO.getEtag());
		itemJSON.put("Name", (boxItemDTO.getName()==null)?"":boxItemDTO.getName());
		itemJSON.put("sha1", (boxItemDTO.getSha1()==null)?"":boxItemDTO.getSha1());
		
		return itemJSON;
	}
	
	public String fetchFoldersAndFilesForPublicUrl(String boxApiKey, String folderOrFileId, String boxPublicUrl) throws IOException {
		IBoxDAO boxDAO = DataAccessFactory.instance().getBoxDAO();
		String str	=	boxDAO.fetchFoldersAndFilesForPublicUrl(boxApiKey, folderOrFileId, boxPublicUrl);
		return str;
	}
	
}
