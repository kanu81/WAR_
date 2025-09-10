<%@ page import="com.es.surfbi.dto.*" %>
<%@ page import="java.util.*" %>
<%@ page import="net.sf.json.JSONObject" %>
<%@ page import="net.sf.json.JSONArray" %>
<%@ page import="net.sf.json.JSONException" %>

<%
	Object territoryListDTO =	request.getAttribute("territoryListDTO");
	Object territoryId =	request.getAttribute("territoryId");
	Object districtManagerListDTO =	request.getAttribute("districtManagerDTO");
	Object regionManagerListDTO =	request.getAttribute("merchandiserDTO");
	Object countryDTO =	request.getAttribute("countryDTO");
	Object territoryInfo = request.getAttribute("territoryInfo");
	
	String territoryList = null;
	if(territoryListDTO != null){
		List<TerritoryDTO> territoryLists  = (List<TerritoryDTO>) territoryListDTO;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(territoryLists.size() > 0)
                {
                	for (TerritoryDTO territoryDTO : territoryLists) {
                        JSONObject territoryJSON = new JSONObject();
                        territoryJSON.put("id", (territoryDTO.getTerritoryId() == 0 )?"":territoryDTO.getTerritoryId());
                        territoryJSON.put("name", (territoryDTO.getTerritoryName()==null )?"":territoryDTO.getTerritoryName());
                        territoryJSON.put("district", (territoryDTO.getDistrictName()==null )?"":territoryDTO.getDistrictName());
                        territoryJSON.put("storesCount", (territoryDTO.getStoreCount()== 0  )?"0":territoryDTO.getStoreCount());
                        territoryJSON.put("rep", (territoryDTO.getRep()== null  )?"":territoryDTO.getRep());
                        territoryJSON.put("noOfMerchstores", (territoryDTO.getMerchStoresCount()== 0  )?"0":territoryDTO.getMerchStoresCount());
                        territoryJSON.put("noOfRemotestores", (territoryDTO.getRemoteStoresCount()== 0  )?"0":territoryDTO.getRemoteStoresCount());
                         jArray.add(territoryJSON);
                    }
                    jObject.put("territoryList", jArray);
                    territoryList	=	jObject.toString();	
                }
                
               
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String districtManagerList = null;
	if(districtManagerListDTO != null){
		List<DistrictManagerDTO> districtManagerLists  = (List<DistrictManagerDTO>) districtManagerListDTO;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(districtManagerLists.size() > 0)
                {
                	for (DistrictManagerDTO districtManagerDTO : districtManagerLists) {
                        JSONObject districtManagerJSON = new JSONObject();
                        districtManagerJSON.put("id", (districtManagerDTO.getDmID() == 0 )?"":districtManagerDTO.getDmID());
                        districtManagerJSON.put("name", (districtManagerDTO.getDmName()==null )?"":districtManagerDTO.getDmName());
                       	jArray.add(districtManagerJSON);
                    }
                    jObject.put("districtManagerList", jArray);
                    districtManagerList	=	jObject.toString();	
                }
                
               
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String countryList = null;
	if(countryDTO != null){
		List<DistrictManagerDTO> districtManagerLists  = (List<DistrictManagerDTO>) countryDTO;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(districtManagerLists.size() > 0)
                {
                	for (DistrictManagerDTO districtManagerDTO : districtManagerLists) {
                        JSONObject districtManagerJSON = new JSONObject();
                        districtManagerJSON.put("id", (districtManagerDTO.getDmID() == 0 )?"":districtManagerDTO.getDmID());
                        districtManagerJSON.put("name", (districtManagerDTO.getDmName()==null )?"":districtManagerDTO.getDmName());
                       	jArray.add(districtManagerJSON);
                    }
                    jObject.put("countryList", jArray);
                    countryList	=	jObject.toString();	
                }
                
               
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String regionManagerList = null;
	if(regionManagerListDTO != null){
		List<DistrictManagerDTO> regionManagerLists  = (List<DistrictManagerDTO>) regionManagerListDTO;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(regionManagerLists.size() > 0)
                {
                	for (DistrictManagerDTO regionManagerDTO : regionManagerLists) {
                        JSONObject regionManagerJSON = new JSONObject();
                        regionManagerJSON.put("id", (regionManagerDTO.getDmID() == 0 )?"":regionManagerDTO.getDmID());
                        regionManagerJSON.put("name", (regionManagerDTO.getDmName()==null )?"":regionManagerDTO.getDmName());
                       	jArray.add(regionManagerJSON);
                    }
                    jObject.put("merchandiserDTO", jArray);
                    regionManagerList	=	jObject.toString();	
                }
                
               
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	
	String territoryInfoStr = null;
	if(territoryInfo != null){
		CreateTerritoryDTO territoryInfoObj  = (CreateTerritoryDTO) territoryInfo;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();

                JSONObject territoryJSON = new JSONObject();
                territoryJSON.put("id", (territoryInfoObj.getId() == 0 )?"":territoryInfoObj.getId());
                territoryJSON.put("name", (territoryInfoObj.getName()==null )?"":territoryInfoObj.getName());
                territoryJSON.put("districtId", (territoryInfoObj.getDistrictId()== 0)?"":territoryInfoObj.getDistrictId());
                territoryJSON.put("merchandiserId", (territoryInfoObj.getMerchandiserId()== 0  )?"":territoryInfoObj.getMerchandiserId());
                territoryJSON.put("code", (territoryInfoObj.getCode()==null )?"":territoryInfoObj.getCode());
                territoryJSON.put("districtManager", (territoryInfoObj.getDistrictName()==null )?"":territoryInfoObj.getDistrictName());
                territoryJSON.put("country", (territoryInfoObj.getCountry()==null )?"":territoryInfoObj.getCountry());
                jArray.add(territoryJSON);
            
                jObject.put("territoryInfoStr", jArray);
                territoryInfoStr	=	jObject.toString();	
            
                
               
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	
	
%>
{
	"success":true,
	"territoryId" : <%= territoryId %>,
	"territoryList" : <%= territoryList %>,
	"districtManagerList" : <%= districtManagerList %>,
	"merchandiserDTO" : <%= regionManagerList %>,
	"countryDTO" : <%= countryList %>,
	"territoryInfo" : <%= territoryInfoStr %>
}
