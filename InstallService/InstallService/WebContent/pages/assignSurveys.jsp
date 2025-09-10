<%@ page import="com.es.surfbi.dto.*" %>
<%@ page import="java.util.*" %>
<%@ page import="net.sf.json.JSONObject" %>
<%@ page import="net.sf.json.JSONArray" %>
<%@ page import="net.sf.json.JSONException" %>

<%
	Object merchantListObj =	request.getAttribute("merchantDTO");
	Object merchandierListObj =	request.getAttribute("merchandiserDTO");
	Object stateObj =	request.getAttribute("stateDTO");
	Object territoryObj =	request.getAttribute("territoryDTO");
	Object territoryStatusObj =	request.getAttribute("territoryStatusDTO");
	Object platformObj =	request.getAttribute("platformDTO");
	Object modelObj =	request.getAttribute("modelDTO");
	Object spaceDescObj =	request.getAttribute("spaceDescDTO");
	Object customerTypeObj =	request.getAttribute("customerTypeDTO");
	Object endCapSizeObj =	request.getAttribute("endCapSizeDTO");
	Object endCapDescObj =	request.getAttribute("endCapDescDTO");
	Object storeTypeObj =	request.getAttribute("storeTypeDTO");
	Object cityObj =	request.getAttribute("cityDTO");
	
	Object storeListObj =	request.getAttribute("storeListDTO");
	Object assignedStoreListObj =	request.getAttribute("assignedStoreListDTO");
	
	
	
	String merchantList = null;
	if(merchantListObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) merchantListObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (DropDownDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("id", (merchantDTO.getId() == 0 )?"":merchantDTO.getId());
                        merchantJSON.put("value", (merchantDTO.getValue()==null )?"":merchantDTO.getValue());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("merchantList", jArray);
                    merchantList	=	jObject.toString();	
                }
                
                // System.out.println("projectList.jsp : " + merchantList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String merchandiserList = null;
	if(merchandierListObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) merchandierListObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (DropDownDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("id", (merchantDTO.getId() == 0 )?"":merchantDTO.getId());
                        merchantJSON.put("value", (merchantDTO.getValue()==null )?"":merchantDTO.getValue());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("merchandiserList", jArray);
                    merchandiserList	=	jObject.toString();	
                }
                
                // System.out.println("merchantList.jsp : " + merchandiserList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	
	String stateList = null;
	if(stateObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) stateObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (DropDownDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("id", (merchantDTO.getId() == 0 )?"":merchantDTO.getId());
                        merchantJSON.put("value", (merchantDTO.getValue()==null )?"":merchantDTO.getValue());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("stateList", jArray);
                    stateList	=	jObject.toString();	
                }
                
                // System.out.println("stateList.jsp : " + stateList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	String territoryList = null;
	if(territoryObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) territoryObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (DropDownDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("id", (merchantDTO.getId() == 0 )?"":merchantDTO.getId());
                        merchantJSON.put("value", (merchantDTO.getValue()==null )?"":merchantDTO.getValue());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("territoryList", jArray);
                    territoryList	=	jObject.toString();	
                }
                
                // System.out.println("territoryList.jsp : " + stateList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	String territoryStatusList = null;
	if(territoryStatusObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) territoryStatusObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (DropDownDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("id", (merchantDTO.getId() == 0 )?"":merchantDTO.getId());
                        merchantJSON.put("value", (merchantDTO.getValue()==null )?"":merchantDTO.getValue());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("territoryStatusList", jArray);
                    territoryStatusList	=	jObject.toString();	
                }
                
                // System.out.println("territoryStatusList.jsp : " + stateList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	String platformList = null;
	if(platformObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) platformObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (DropDownDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("id", (merchantDTO.getId() == 0 )?"":merchantDTO.getId());
                        merchantJSON.put("value", (merchantDTO.getValue()==null )?"":merchantDTO.getValue());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("platformList", jArray);
                    platformList	=	jObject.toString();	
                }
                
                // System.out.println("platformList.jsp : " + platformList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	String modelList = null;
	if(modelObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) modelObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (DropDownDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("id", (merchantDTO.getId() == 0 )?"":merchantDTO.getId());
                        merchantJSON.put("value", (merchantDTO.getValue()==null )?"":merchantDTO.getValue());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("modelList", jArray);
                    modelList	=	jObject.toString();	
                }
                
                // System.out.println("modelList.jsp : " + modelList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	
	String spaceDescList = null;
	if(spaceDescObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) spaceDescObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (DropDownDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("id", (merchantDTO.getId() == 0 )?"":merchantDTO.getId());
                        merchantJSON.put("value", (merchantDTO.getValue()==null )?"":merchantDTO.getValue());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("spaceDescList", jArray);
                    spaceDescList	=	jObject.toString();	
                }
                
                // System.out.println("spaceDescList.jsp : " + spaceDescList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	String customerTypeList = null;
	if(customerTypeObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) customerTypeObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (DropDownDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("id", (merchantDTO.getId() == 0 )?"":merchantDTO.getId());
                        merchantJSON.put("value", (merchantDTO.getValue()==null )?"":merchantDTO.getValue());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("customerTypeList", jArray);
                    customerTypeList	=	jObject.toString();	
                }
                
                // System.out.println("customerTypeList.jsp : " + customerTypeList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	String endCapSizeList = null;
	if(endCapSizeObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) endCapSizeObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (DropDownDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("id", (merchantDTO.getId() == 0 )?"":merchantDTO.getId());
                        merchantJSON.put("value", (merchantDTO.getValue()==null )?"":merchantDTO.getValue());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("endCapSizeList", jArray);
                    endCapSizeList	=	jObject.toString();	
                }
                
                // System.out.println("endCapSizeList.jsp : " + endCapSizeList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	String endCapDescList = null;
	if(endCapDescObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) endCapDescObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (DropDownDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("id", (merchantDTO.getId() == 0 )?"":merchantDTO.getId());
                        merchantJSON.put("value", (merchantDTO.getValue()==null )?"":merchantDTO.getValue());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("endCapDescList", jArray);
                    endCapDescList	=	jObject.toString();	
                }
                
                // System.out.println("endCapDescList.jsp : " + endCapDescList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	
	String storeTypeList = null;
	if(storeTypeObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) storeTypeObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (DropDownDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("id", (merchantDTO.getId() == 0 )?"":merchantDTO.getId());
                        merchantJSON.put("value", (merchantDTO.getValue()==null )?"":merchantDTO.getValue());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("storeTypeList", jArray);
                    storeTypeList	=	jObject.toString();	
                }
                
                // System.out.println("storeTypeList.jsp : " + storeTypeList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	
	String cityList = null;
	if(cityObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) cityObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (DropDownDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("id", (merchantDTO.getId() == 0 )?"":merchantDTO.getId());
                        merchantJSON.put("value", (merchantDTO.getValue()==null )?"":merchantDTO.getValue());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("cityList", jArray);
                    cityList	=	jObject.toString();	
                }
                
                // System.out.println("cityList.jsp : " + cityList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	String storeList = null;
	if(storeListObj != null){
		List<StoreListDTO> merchantDTOs  = (List<StoreListDTO>) storeListObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (StoreListDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("storeId", (merchantDTO.getStoreId() == 0 )?"":merchantDTO.getStoreId());
                        merchantJSON.put("storeName", (merchantDTO.getStoreName()==null )?"":merchantDTO.getStoreName());
                        merchantJSON.put("address", (merchantDTO.getAddress()==null )?"":merchantDTO.getAddress());
                        merchantJSON.put("city", (merchantDTO.getCity()==null )?"":merchantDTO.getCity());
                        merchantJSON.put("state", (merchantDTO.getState()==null )?"":merchantDTO.getState());
                        merchantJSON.put("zip", (merchantDTO.getZip()==null )?"":merchantDTO.getZip());
                        merchantJSON.put("phone", (merchantDTO.getPhone()==null )?"":merchantDTO.getPhone());
                        merchantJSON.put("territory", (merchantDTO.getTerritory()==null )?"":merchantDTO.getTerritory());
                        merchantJSON.put("rep", (merchantDTO.getRepName()==null )?"":merchantDTO.getRepName());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("storeList", jArray);
                    storeList	=	jObject.toString();	
                }
                
                // System.out.println("storeList.jsp : " + storeList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String assignStoreList = null;
	if(assignedStoreListObj != null){
		List<StoreListDTO> merchantDTOs  = (List<StoreListDTO>) assignedStoreListObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (StoreListDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("storeId", (merchantDTO.getStoreId() == 0 )?"":merchantDTO.getStoreId());
                        merchantJSON.put("storeName", (merchantDTO.getStoreName()==null )?"":merchantDTO.getStoreName());
                        merchantJSON.put("address", (merchantDTO.getAddress()==null )?"":merchantDTO.getAddress());
                        merchantJSON.put("city", (merchantDTO.getCity()==null )?"":merchantDTO.getCity());
                        merchantJSON.put("state", (merchantDTO.getState()==null )?"":merchantDTO.getState());
                        merchantJSON.put("zip", (merchantDTO.getZip()==null )?"":merchantDTO.getZip());
                        merchantJSON.put("phone", (merchantDTO.getPhone()==null )?"":merchantDTO.getPhone());
                        merchantJSON.put("territory", (merchantDTO.getTerritory()==null )?"":merchantDTO.getTerritory());
                        merchantJSON.put("rep", (merchantDTO.getRepName()==null )?"":merchantDTO.getRepName());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("assignStoreList", jArray);
                    assignStoreList	=	jObject.toString();	
                }
                
                // System.out.println("assignStoreList.jsp : " + assignStoreList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
%>
{
	"success":true,
	"merchantList":<%= merchantList %>,
	"merchandiserList":<%= merchandiserList %>,
	"stateList":<%= stateList %>,
	"territoryList":<%= territoryList %>,
	"territoryStatusList":<%= territoryStatusList %>,
	"platformList":<%= platformList %>,
	"modelList":<%= modelList %>,
	"spaceDescList":<%= spaceDescList %>,
	"customerTypeList":<%= customerTypeList %>,
	"endCapSizeList":<%= endCapSizeList %>,
	"endCapDescList":<%= endCapDescList %>,
	"storeTypeList":<%= storeTypeList %>,
	"cityList":<%= cityList %>,
	"storeList" : <%= storeList %>,
	"assignedStoreList" : <%= assignStoreList %>
}
