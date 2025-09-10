<%@ page import="com.es.surfbi.dto.*" %>
<%@ page import="java.util.*" %>
<%@ page import="net.sf.json.JSONObject" %>
<%@ page import="net.sf.json.JSONArray" %>
<%@ page import="net.sf.json.JSONException" %>

<%
	Object merchantListObj =	request.getAttribute("merchantDTO");
	Object merchandierListObj =	request.getAttribute("merchandiserDTO");
	Object stateObj =	request.getAttribute("stateDTO");
	Object stateabbrObj =	request.getAttribute("stateabbrDTO");
	Object territoryObj =	request.getAttribute("territoryDTO");
	Object territoryStatusObj =	request.getAttribute("territoryStatusDTO");
	Object platformObj =	request.getAttribute("platformDTO");
	Object modelPlatformObj =	request.getAttribute("modelPlatformDTO");
	Object modelObj =	request.getAttribute("modelDTO");
	Object spaceDescObj =	request.getAttribute("spaceDescDTO");
	Object customerTypeObj =	request.getAttribute("customerTypeDTO");
	Object endCapSizeObj =	request.getAttribute("endCapSizeDTO");
	Object endCapDescObj =	request.getAttribute("endCapDescDTO");
	Object storeTypeObj =	request.getAttribute("storeTypeDTO");
	Object cityObj =	request.getAttribute("cityDTO");
	
	Object storeListObj =	request.getAttribute("storeListDTO");
	Object assignedStoreListObj =	request.getAttribute("assignedStoreListDTO");
	Object displayAreaObj =	request.getAttribute("displayAreaDTO");
	Object promoListObj =	request.getAttribute("promoListDTO");
	Object productListObj =	request.getAttribute("productListDTO");
	Object typeListObj =	request.getAttribute("typeListDTO");
	Object titleListObj =	request.getAttribute("titleListDTO");
	Object displayFeatureListObj =	request.getAttribute("displayFeatureListDTO");
	Object partListObj =	request.getAttribute("partListDTO");
	
	Object dmListObj =	request.getAttribute("dmListDTO");
	Object terRepListObj =	request.getAttribute("terRepListDTO");
	Object interactiveObj =	request.getAttribute("interactiveDTO");
	Object repOnlyListObj =	request.getAttribute("repOnlyListDTO");
	Object uiPropertiesObj =	request.getAttribute("uiProperties");
	
	
	String interactiveList = null;
	if(interactiveObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) interactiveObj;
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
                    jObject.put("interactiveList", jArray);
                    interactiveList	=	jObject.toString();	
                }
                
                // System.out.println("interactiveList.jsp : " + dmList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String uiPropertiesList = null;
	if(uiPropertiesObj != null){
		List<String> uiProperties  = (List<String>) uiPropertiesObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(uiProperties.size() > 0)
                {
                	
                        JSONObject storeJSON = new JSONObject();
                        storeJSON.put("stateName", (uiProperties.get(0)));
                        storeJSON.put("zipName", (uiProperties.get(1)));
                        storeJSON.put("zipFormat", (uiProperties.get(2)));
                       jArray.add(storeJSON);
                    jObject.put("uiPropertiesList", jArray);
                    uiPropertiesList	=	jObject.toString();	
                }
                
             //  System.out.println("storeValuesList.jsp : " + storeValuesList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	
	String repOnlyList = null;
	if(repOnlyListObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) repOnlyListObj;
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
                    jObject.put("repOnlyList", jArray);
                    repOnlyList	=	jObject.toString();	
                }
                
                // System.out.println("dmList.jsp : " + dmList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	
	String terRepList = null;
	if(terRepListObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) terRepListObj;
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
                    jObject.put("terRepList", jArray);
                    terRepList	=	jObject.toString();	
                }
                
                // System.out.println("dmList.jsp : " + dmList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	
	String dmList = null;
	if(dmListObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) dmListObj;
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
                    jObject.put("dmList", jArray);
                    dmList	=	jObject.toString();	
                }
                
                // System.out.println("dmList.jsp : " + dmList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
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
	
	
	String displayFeatureList = null;
	if(displayFeatureListObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) displayFeatureListObj;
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
                    jObject.put("displayFeatureList", jArray);
                    displayFeatureList	=	jObject.toString();	
                }
                
                // System.out.println("displayFeatureList.jsp : " + displayFeatureList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String partList = null;
	if(partListObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) partListObj;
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
                    jObject.put("partList", jArray);
                    partList	=	jObject.toString();	
                }
                
                // System.out.println("partList.jsp : " + partList);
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
	
	String stateabbrList = null;
	if(stateabbrObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) stateabbrObj;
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
                    jObject.put("stateabbrList", jArray);
                    stateabbrList	=	jObject.toString();	
                }
                
                // System.out.println("stateabbrList.jsp : " + stateabbrList);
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
	
	
	String modelPlatformList = null;
	if(modelPlatformObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) modelPlatformObj;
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
                    jObject.put("modelPlatformList", jArray);
                    modelPlatformList	=	jObject.toString();	
                }
                
                // System.out.println("modelPlatformList.jsp : " + modelPlatformList);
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
	
	String displayAreaList = null;
	if(displayAreaObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) displayAreaObj;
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
                    jObject.put("displayAreaList", jArray);
                    displayAreaList	=	jObject.toString();	
                }
                
                // System.out.println("displayArea.jsp : " + displayAreaList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	String titleList = null;
	if(titleListObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) titleListObj;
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
                    jObject.put("titleList", jArray);
                    titleList	=	jObject.toString();	
                }
                
                // System.out.println("titleList.jsp : " + titleList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	
	String promoList = null;
	if(promoListObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) promoListObj;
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
                    jObject.put("promoList", jArray);
                    promoList	=	jObject.toString();	
                }
                
                // System.out.println("promoList.jsp : " + promoList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	String productList = null;
	if(productListObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) productListObj;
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
                    jObject.put("productList", jArray);
                    productList	=	jObject.toString();	
                }
                
                // System.out.println("promoList.jsp : " + promoList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	String typeList = null;
	if(typeListObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) typeListObj;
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
                    jObject.put("typeList", jArray);
                    typeList	=	jObject.toString();	
                }
                
                // System.out.println("typeList.jsp : " + typeList);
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
                        merchantJSON.put("visited", (merchantDTO.getIsVisits() == 0  )? "":merchantDTO.getIsVisits());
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
	"repOnlyList":<%= repOnlyList == null ? new ArrayList() : repOnlyList%>,
	"interactiveList":<%= interactiveList == null ? new ArrayList() : interactiveList%>,
	"terRepList":<%= terRepList == null ? new ArrayList() : terRepList%>,
	"dmList":<%= dmList == null ? new ArrayList() : dmList%>,
	"merchantList":<%= merchantList == null ? new ArrayList() : merchantList%>,
	"merchandiserList":<%=  merchandiserList == null ? new ArrayList() : merchandiserList %>,
	"stateList":<%= stateList == null ? new ArrayList() : stateList %>,
	"stateabbrList":<%= stateabbrList == null ? new ArrayList() : stateabbrList %>,
	"territoryList":<%= territoryList == null ? new ArrayList() : territoryList %>,
	"territoryStatusList":<%= territoryStatusList == null ? new ArrayList() : territoryStatusList %>,
	"platformList":<%= platformList == null ? new ArrayList() : platformList%>,
	"modelPlatformList":<%= modelPlatformList == null ? new ArrayList() : modelPlatformList%>,
	"modelList":<%= modelList == null ? new ArrayList() : modelList%>,
	"spaceDescList":<%= spaceDescList == null ? new ArrayList() : spaceDescList%>,
	"customerTypeList":<%= customerTypeList == null ? new ArrayList() : customerTypeList %>,
	"endCapSizeList":<%= endCapSizeList == null ? new ArrayList() : endCapSizeList %>,
	"endCapDescList":<%= endCapDescList == null ? new ArrayList() : endCapDescList%>,
	"storeTypeList":<%= storeTypeList == null ? new ArrayList() : storeTypeList%>,
	"cityList":<%= cityList == null ? new ArrayList() : cityList%>,
	"storeList" : <%= storeList == null ? new ArrayList() : storeList %>,
	"assignedStoreList" : <%= assignStoreList == null ? new ArrayList() : assignStoreList%>,
	"displayAreaList" : <%= displayAreaList == null ? new ArrayList() : displayAreaList %>,
	"productList" : <%= productList == null ? new ArrayList() : productList %>,
	"promoList" : <%= promoList == null ? new ArrayList() : promoList%>,
	"typeList" : <%= typeList == null ? new ArrayList() : typeList%>,
	"titleList" : <%= titleList == null ? new ArrayList() : titleList%>,
	"uiPropertiesList" : <%= uiPropertiesList %>,
	"displayFeatureList" : <%= displayFeatureList == null ? new ArrayList() : displayFeatureList %>,
	"partList" : <%= partList == null ? new ArrayList() : displayFeatureList %>
	
}
