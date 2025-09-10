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
	Object platformModelObj =	request.getAttribute("platformModelDTO");
	Object assignedObj =	request.getAttribute("assignedDTO");
	Object availableObj =	request.getAttribute("availableDTO");
	Object stateTerrObj =	request.getAttribute("stateTerrDTO");
	Object spaceDescObj =	request.getAttribute("spaceDescDTO");
	Object customerTypeObj =	request.getAttribute("customerTypeDTO");
	Object endCapSizeObj =	request.getAttribute("endCapSizeDTO");
	Object endCapDescObj =	request.getAttribute("endCapDescDTO");
	Object storeTypeObj =	request.getAttribute("storeTypeDTO");
	Object cityObj =	request.getAttribute("cityDTO");
	Object respObj 			=	request.getAttribute("projectList");
	Object compProjectObj 			=	request.getAttribute("compProjectList");
	Object storeListObj =	request.getAttribute("storeListDTO");
	Object uiPropertiesObj =	request.getAttribute("uiProperties");
	Object assignedStoreListObj =	request.getAttribute("assignedStoreListDTO");
	Object storeViewObj =	request.getAttribute("storeView");
	Object storeCommentsViewObj =	request.getAttribute("storeCommentsView");
	Object storeInteractiveViewObj =	request.getAttribute("storeInteractiveView");
	Object uploadStatusValuesObj =	request.getAttribute("uploadStatusValues");
	Object uploadedReportInfoObj =	request.getAttribute("uploadedReportInfo");
	Object storeTraitsViewObj =	request.getAttribute("storeTraitsView");
	Object storeCompletedVisitsObj =	request.getAttribute("storeCompletedVisits");
	Object storeUpcomingVisitsObj =	request.getAttribute("storeUpcomingVisits");
	Object compProjectSurveyObj = request.getAttribute("compProjectSurveyList");
	Object storeTraitsGeoObj =	request.getAttribute("storeTraitsGeoView");
	Object storeTraitsIntObj =	request.getAttribute("storeTraitsIntView");
	Object modelTableObj =	request.getAttribute("modelTable");
	Object merchantTableObj =	request.getAttribute("merchantTable");
	
	String merchantTable = null;
	if(merchantTableObj != null){
		List<MerchantDTO> merchantDTOs  = (List<MerchantDTO>) merchantTableObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (MerchantDTO merchantDTO : merchantDTOs) {
                        JSONObject storeJSON = new JSONObject();
                        storeJSON.put("id", (merchantDTO.getMerchantId() == 0 )?"":merchantDTO.getMerchantId());
                        storeJSON.put("merchant", (merchantDTO.getMerchantName() == null )?"":merchantDTO.getMerchantName());
                        storeJSON.put("stores", (merchantDTO.getStoreCount() == null )?"":merchantDTO.getStoreCount());
                        storeJSON.put("date", (merchantDTO.getCreationDate()==null )?"":merchantDTO.getCreationDate());
                        storeJSON.put("status", (merchantDTO.getStatus()==null )?"":merchantDTO.getStatus());
                        jArray.add(storeJSON);
                    }
                    jObject.put("merchantTable", jArray);
                    merchantTable	=	jObject.toString();	
                }
                
             //   // System.out.println("merchantTable.jsp : " + merchantTable);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String modelTable = null;
	if(modelTableObj != null){
		List<ModelDTO> modelDTOs  = (List<ModelDTO>) modelTableObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(modelDTOs.size() > 0)
                {
                	for (ModelDTO modelDTO : modelDTOs) {
                        JSONObject storeJSON = new JSONObject();
                        storeJSON.put("id", (modelDTO.getId() == null )?"":modelDTO.getId());
                        storeJSON.put("pid", (modelDTO.getPlatformId() == null )?"":modelDTO.getPlatformId());
                        storeJSON.put("model", (modelDTO.getModel() == null )?"":modelDTO.getModel());
                        storeJSON.put("platform", (modelDTO.getPlatform() == null )?"":modelDTO.getPlatform());
                        storeJSON.put("date", (modelDTO.getCreationDate()==null )?"":modelDTO.getCreationDate());
                        storeJSON.put("mdate", (modelDTO.getModificationDate()==null )?"":modelDTO.getModificationDate());
                        storeJSON.put("isEditable", (modelDTO.getIsEditable()==null )?"":modelDTO.getIsEditable());
                        jArray.add(storeJSON);
                    }
                    jObject.put("modelTable", jArray);
                    modelTable	=	jObject.toString();	
                }
                
             //   // System.out.println("modelTable.jsp : " + modelTable);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String uploadedReportInfoList = null;
	if(uploadedReportInfoObj != null){
		List<ExcelStatusDTO> excelDTOs  = (List<ExcelStatusDTO>) uploadedReportInfoObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(excelDTOs.size() > 0)
                {
                	for (ExcelStatusDTO excelDTO : excelDTOs) {
                        JSONObject storeJSON = new JSONObject();
                        storeJSON.put("store", (excelDTO.getStoreErr() == null )?"":excelDTO.getStoreErr());
                        storeJSON.put("interactive", (excelDTO.getInteractiveErr() == null )?"":excelDTO.getInteractiveErr());
                        storeJSON.put("profile", (excelDTO.getProfileErr()==null )?"":excelDTO.getProfileErr());
                        storeJSON.put("transit", (excelDTO.getTransitErr()==null )?"":excelDTO.getTransitErr());
                        storeJSON.put("insert", (excelDTO.getInserted() == null )?"":excelDTO.getInserted());
                        storeJSON.put("update", (excelDTO.getUpdated() == null )?"":excelDTO.getUpdated());
                        storeJSON.put("deleted", (excelDTO.getDeleted()==null )?"":excelDTO.getDeleted());
                        storeJSON.put("bug", (excelDTO.getUnprocessed()==null )?"":excelDTO.getUnprocessed());
                       jArray.add(storeJSON);
                    }
                    jObject.put("uploadedReportInfoList", jArray);
                    uploadedReportInfoList	=	jObject.toString();	
                }
                
             //   // System.out.println("uploadedReportInfoList.jsp : " + uploadedReportInfoList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String uploadStatusValuesList = null;
	if(uploadStatusValuesObj != null){
		List<ExcelStatusDTO> excelDTOs  = (List<ExcelStatusDTO>) uploadStatusValuesObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(excelDTOs.size() > 0)
                {
                	for (ExcelStatusDTO excelDTO : excelDTOs) {
                        JSONObject storeJSON = new JSONObject();
                        storeJSON.put("id", (excelDTO.getId() == null )?"":excelDTO.getId());
                        storeJSON.put("fileName", (excelDTO.getFileName() == null )?"":excelDTO.getFileName());
                        storeJSON.put("uploadedBy", (excelDTO.getUploadedBy()==null )?"":excelDTO.getUploadedBy());
                        storeJSON.put("uploadedOn", (excelDTO.getUploadedOn()==null )?"":excelDTO.getUploadedOn());
                        storeJSON.put("status", (excelDTO.getStatus()==null )?"":excelDTO.getStatus());
                       jArray.add(storeJSON);
                    }
                    jObject.put("uploadStatusValuesList", jArray);
                    uploadStatusValuesList	=	jObject.toString();	
                }
                
             //   // System.out.println("uploadStatusValuesList.jsp : " + uploadStatusValuesList);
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
                        if(request.getAttribute("tags") != null ){
                        	Map<String,List<String>> map = (Map<String,List<String>>)request.getAttribute("tags");
                        	List<String> list = map.get("Reporting_Tags");
                        	if(list != null && list.size()>0){
                        		String concatedTags = "";
                        	for(String tag:list){
                        		concatedTags = concatedTags + tag +",";
                        	}
                        	
                        	storeJSON.put("reportingTags",concatedTags.substring(0,concatedTags.length()-1));
                        	}
                        	list = map.get("Product_Tags");
                        	if(list != null && list.size()>0){
                        		String concatedTags = "";
                        	for(String tag:list){
                        		concatedTags = concatedTags + tag +",";
                        	}
                        	
                        	storeJSON.put("productTags",concatedTags.substring(0,concatedTags.length()-1));
                        	}
                        }
                        // To add additional TAG attributes for Survey
                        /* if(uiProperties.size() > 3){
                         if(uiProperties.get(10) != null && !uiProperties.get(9).isEmpty()){
                        	storeJSON.put("reportingTags", (uiProperties.get(3)+","+uiProperties.get(4)+","+uiProperties.get(5)+","+uiProperties.get(6)+","+uiProperties.get(7)+","+uiProperties.get(8)+","+uiProperties.get(9)+","+uiProperties.get(10)));
                        }else{
                        	//storeJSON.put("tags", (uiProperties.get(3)+","+uiProperties.get(4)+","+uiProperties.get(5)+","+uiProperties.get(6)+","+uiProperties.get(7)+","+uiProperties.get(8)+","+uiProperties.get(9)));
                        	storeJSON.put("reportingTags", (uiProperties.get(3)+","+uiProperties.get(4)+","+uiProperties.get(5)+","+uiProperties.get(6)+
                        			","+uiProperties.get(7)+","+uiProperties.get(8)+","+uiProperties.get(10))+","+uiProperties.get(11)+
                        			","+uiProperties.get(12)+","+uiProperties.get(13)+
                        			","+uiProperties.get(14)+","+uiProperties.get(15)+","+uiProperties.get(16)+","+uiProperties.get(17)+","+uiProperties.get(18)+
                        			","+uiProperties.get(19)+","+uiProperties.get(20)+","+uiProperties.get(21)+","+uiProperties.get(22)+","+uiProperties.get(23)+
                        			","+uiProperties.get(24)+","+uiProperties.get(25)+","+uiProperties.get(26)+","+uiProperties.get(27)+","+uiProperties.get(28)+
                        			","+uiProperties.get(29)+","+uiProperties.get(30)+","+uiProperties.get(31)+","+uiProperties.get(32)+","+uiProperties.get(33)+
                        			","+uiProperties.get(34)+","+uiProperties.get(35)+","+uiProperties.get(36)+","+uiProperties.get(37)+","+uiProperties.get(38)+
                        			","+uiProperties.get(39)+","+uiProperties.get(40)+","+uiProperties.get(41)+","+uiProperties.get(42)+","+uiProperties.get(43)+
                        			","+uiProperties.get(44)+","+uiProperties.get(45)+","+uiProperties.get(46));
                        } 
                     } */
                    jArray.add(storeJSON);
                    jObject.put("uiPropertiesList", jArray);
                    uiPropertiesList	=	jObject.toString();	
                }
                
             //  System.out.println("storeValuesList.jsp : " + storeValuesList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String intTraitsStoreList = null;
	if(storeTraitsIntObj != null){
		List<StoreViewDTO> storeViewDTOs  = (List<StoreViewDTO>) storeTraitsIntObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(storeViewDTOs.size() > 0)
                {
                	for (StoreViewDTO storeViewDTO : storeViewDTOs) {
                        JSONObject storeJSON = new JSONObject();
                        storeJSON.put("id", (storeViewDTO.getId() == null )?"":storeViewDTO.getId());
                        storeJSON.put("intName", (storeViewDTO.getInteractiveName() == null )?"":storeViewDTO.getInteractiveName());
                        storeJSON.put("comment", (storeViewDTO.getComments()==null )?"":storeViewDTO.getComments());
                        storeJSON.put("conSerNo", (storeViewDTO.getConSerialNum() == null )?"":storeViewDTO.getConSerialNum());
                        storeJSON.put("conSerName", (storeViewDTO.getConSerialName()==null )?"":storeViewDTO.getConSerialName());
                        storeJSON.put("fixSerNo", (storeViewDTO.getFixSerialNum()==null )?"":storeViewDTO.getFixSerialNum());
                        storeJSON.put("installDate", (storeViewDTO.getInstallDate()==null )?"":storeViewDTO.getInstallDate());
                        storeJSON.put("name", (storeViewDTO.getTraitName()==null )?"":storeViewDTO.getTraitName());
                        storeJSON.put("intId", (storeViewDTO.getInteractiveId()==null )?"":storeViewDTO.getInteractiveId());
                        storeJSON.put("mac", (storeViewDTO.getMacAddress() == null )?"":storeViewDTO.getMacAddress());
                        storeJSON.put("ip", (storeViewDTO.getIpAddress()==null )?"":storeViewDTO.getIpAddress());
                        storeJSON.put("hardwired", (storeViewDTO.getHardwired() == null )?"":storeViewDTO.getHardwired());
                        storeJSON.put("language", (storeViewDTO.getLanguage()==null )?"":storeViewDTO.getLanguage());
                        storeJSON.put("notes", (storeViewDTO.getNotes()==null )?"":storeViewDTO.getNotes());
                        storeJSON.put("nat", (storeViewDTO.getNatType()==null )?"":storeViewDTO.getNatType());
                        storeJSON.put("system", (storeViewDTO.getSytemName()==null )?"":storeViewDTO.getSytemName());
                        storeJSON.put("firmware", (storeViewDTO.getFirmwareVersion()==null )?"":storeViewDTO.getFirmwareVersion());
                       jArray.add(storeJSON);
                    }
                    jObject.put("intTraitsStoreList", jArray);
                    intTraitsStoreList	=	jObject.toString();	
                }
                
             //   // System.out.println("intTraitsStoreList.jsp : " + intTraitsStoreList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String geoTraitsStoreList = null;
	if(storeTraitsGeoObj != null){
		List<StoreViewDTO> storeViewDTOs  = (List<StoreViewDTO>) storeTraitsGeoObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(storeViewDTOs.size() > 0)
                {
                	for (StoreViewDTO storeViewDTO : storeViewDTOs) {
                        JSONObject storeJSON = new JSONObject();
                        storeJSON.put("traitName", (storeViewDTO.getTraitName() == null )?"":storeViewDTO.getTraitName());
                        storeJSON.put("traitType", (storeViewDTO.getTraitType()==null )?"":storeViewDTO.getTraitType());
                        storeJSON.put("id", (storeViewDTO.getId()==null )?"":storeViewDTO.getId());
                       jArray.add(storeJSON);
                    }
                    jObject.put("geoTraitsStoreList", jArray);
                    geoTraitsStoreList	=	jObject.toString();	
                }
                
             //   // System.out.println("geoTraitsStoreList.jsp : " + geoTraitsStoreList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	
	String upcomingVistsStoreList = null;
	if(storeUpcomingVisitsObj != null){
		List<StoreViewDTO> storeViewDTOs  = (List<StoreViewDTO>) storeUpcomingVisitsObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(storeViewDTOs.size() > 0)
                {
                	for (StoreViewDTO storeViewDTO : storeViewDTOs) {
                        JSONObject storeJSON = new JSONObject();
                        storeJSON.put("visitDate", (storeViewDTO.getMeetingDate() == null )?"":storeViewDTO.getMeetingDate());
                        storeJSON.put("repName", (storeViewDTO.getPlayStationRep()==null )?"":storeViewDTO.getPlayStationRep());
                        storeJSON.put("comment", (storeViewDTO.getVisitComment()==null )?"":storeViewDTO.getVisitComment());
                       jArray.add(storeJSON);
                    }
                    jObject.put("upcomingVistsStoreList", jArray);
                    upcomingVistsStoreList	=	jObject.toString();	
                }
                
              //  // System.out.println("upcomingVistsStoreList.jsp : " + upcomingVistsStoreList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	
	
	
	String completedVistsStoreList = null;
	if(storeCompletedVisitsObj != null){
		List<StoreViewDTO> storeViewDTOs  = (List<StoreViewDTO>) storeCompletedVisitsObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(storeViewDTOs.size() > 0)
                {
                	for (StoreViewDTO storeViewDTO : storeViewDTOs) {
                        JSONObject storeJSON = new JSONObject();
                        storeJSON.put("repName", (storeViewDTO.getCompletedVisitName() == null )?"":storeViewDTO.getCompletedVisitName());
                        storeJSON.put("visitDate", (storeViewDTO.getCompletedVisitDate()==null )?"":storeViewDTO.getCompletedVisitDate());
                        
                       jArray.add(storeJSON);
                    }
                    jObject.put("completedVistsStoreList", jArray);
                    completedVistsStoreList	=	jObject.toString();	
                }
                
              //  // System.out.println("completedVistsStoreList.jsp : " + completedVistsStoreList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	
	String traitsStoreList = null;
	if(storeTraitsViewObj != null){
		List<StoreViewDTO> storeViewDTOs  = (List<StoreViewDTO>) storeTraitsViewObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(storeViewDTOs.size() > 0)
                {
                	for (StoreViewDTO storeViewDTO : storeViewDTOs) {
                        JSONObject storeJSON = new JSONObject();
                        storeJSON.put("traitName", (storeViewDTO.getTraitName() == null )?"":storeViewDTO.getTraitName());
                        storeJSON.put("traitType", (storeViewDTO.getTraitType()==null )?"":storeViewDTO.getTraitType());
                        storeJSON.put("id", (storeViewDTO.getId()==null )?"":storeViewDTO.getId());
                       jArray.add(storeJSON);
                    }
                    jObject.put("traitsStoreList", jArray);
                    traitsStoreList	=	jObject.toString();	
                }
                
             //   // System.out.println("traitsStoreList.jsp : " + traitsStoreList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	
	String storeCommentList = null;
	if(storeCommentsViewObj != null){
		List<StoreViewDTO> storeViewDTOs  = (List<StoreViewDTO>) storeCommentsViewObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(storeViewDTOs.size() > 0)
                {
                	for (StoreViewDTO storeViewDTO : storeViewDTOs) {
                        JSONObject storeJSON = new JSONObject();
                        storeJSON.put("comment", (storeViewDTO.getStoreComment() == null )?"":storeViewDTO.getStoreComment());
                        storeJSON.put("commentDate", (storeViewDTO.getCommentDate()==null )?"":storeViewDTO.getCommentDate());
                        
                       jArray.add(storeJSON);
                    }
                    jObject.put("storeCommentList", jArray);
                    storeCommentList	=	jObject.toString();	
                }
                
             //   // System.out.println("storeCommentList.jsp : " + storeCommentList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String interactiveStoreList = null;
	if(storeInteractiveViewObj != null){
		List<StoreViewDTO> storeViewDTOs  = (List<StoreViewDTO>) storeInteractiveViewObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(storeViewDTOs.size() > 0)
                {
                	for (StoreViewDTO storeViewDTO : storeViewDTOs) {
                        JSONObject storeJSON = new JSONObject();
                        storeJSON.put("interName", (storeViewDTO.getInteractiveName() == null )?"":storeViewDTO.getInteractiveName());
                        storeJSON.put("interType", (storeViewDTO.getInteractiveType()==null )?"":storeViewDTO.getInteractiveType());
                        
                       jArray.add(storeJSON);
                    }
                    jObject.put("interactiveStoreList", jArray);
                    interactiveStoreList	=	jObject.toString();	
                }
                
           //     // System.out.println("interactiveStoreList.jsp : " + interactiveStoreList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String storeViewList = null;
	if(storeViewObj != null){
		List<StoreViewDTO> storeViewDTOs  = (List<StoreViewDTO>) storeViewObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(storeViewDTOs.size() > 0)
                {
                	for (StoreViewDTO storeViewDTO : storeViewDTOs) {
                		JSONObject storeJSON = new JSONObject();
                        storeJSON.put("storeName", (storeViewDTO.getStoreName() == null )?"":storeViewDTO.getStoreName());
                        storeJSON.put("storeAddress", (storeViewDTO.getAddress()==null )?"":storeViewDTO.getAddress());
                        storeJSON.put("storeZipCode", (storeViewDTO.getZip()==null) ?"":storeViewDTO.getZip());
                        storeJSON.put("storePhone", (storeViewDTO.getPhone()==null) ?"":storeViewDTO.getPhone());
                        storeJSON.put("storeState", (storeViewDTO.getState()==null) ?"":storeViewDTO.getState());
                        storeJSON.put("storeCity", (storeViewDTO.getCity()==null) ?"":storeViewDTO.getCity());
                        storeJSON.put("storeMerchant", (storeViewDTO.getMerchant()==null) ?"":storeViewDTO.getMerchant());
                        storeJSON.put("storeType", (storeViewDTO.getStoreType()==null) ?"":storeViewDTO.getStoreType());
                        /* storeJSON.put("endDate", (projectDTO.getEndDate()==null) ?"":projectDTO.getEndDate());
                        storeJSON.put("status", (projectDTO.getStatus()==null) ?"":projectDTO.getStatus()); */
                   
                        jArray.add(storeJSON);
                	}
                  
                    jObject.put("storeViewList", jArray);
                    storeViewList	=	jObject.toString();	
                }
                           
            //   // System.out.println("storeViewList.jsp : " + storeViewList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String projectList = null;
	if(respObj != null){
		List<ProjectDTO> projectDTOs  = (List<ProjectDTO>) respObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(projectDTOs.size() > 0)
                {
                	for (ProjectDTO projectDTO : projectDTOs) {
                        JSONObject projectJSON = new JSONObject();
                        projectJSON.put("projectId", (projectDTO.getProjectNumber() == 0 )?"":projectDTO.getProjectNumber());
                        projectJSON.put("projectName", (projectDTO.getProjectName()==null )?"":projectDTO.getProjectName());
                        projectJSON.put("noOfStores", (projectDTO.getNumberOfStores()==0) ?"":projectDTO.getNumberOfStores());
                        projectJSON.put("completionPercentage", (projectDTO.getCompletionPercentage()==null) ?"":projectDTO.getCompletionPercentage());
                        projectJSON.put("createdOn", (projectDTO.getCreatedOn()==null) ?"":projectDTO.getCreatedOn());
                        projectJSON.put("createdBy", (projectDTO.getCreatedBy()==null) ?"":projectDTO.getCreatedBy());
                        projectJSON.put("startDate", (projectDTO.getStartDate()==null) ?"":projectDTO.getStartDate());
                        projectJSON.put("endDate", (projectDTO.getEndDate()==null) ?"":projectDTO.getEndDate());
                        projectJSON.put("status", (projectDTO.getStatus()==null) ?"":projectDTO.getStatus());
                   /*      projectJSON.put("instructions", (projectDTO.getInstructions()==null) ?"":projectDTO.getInstructions());
                        projectJSON.put("boxUrl", (projectDTO.getBoxUrl()==null) ?"":projectDTO.getBoxUrl());
                        projectJSON.put("projectType", (projectDTO.getCycleType()==null) ?"":projectDTO.getCycleType());
                        projectJSON.put("boxUrlPublicAccess", (projectDTO.getBoxPublicAccess()==null) ?"":projectDTO.getBoxPublicAccess()); */
                        jArray.add(projectJSON);
                    }
                    jObject.put("projectList", jArray);
                    projectList	=	jObject.toString();	
                }
                
           //     // System.out.println("projectStoreList.jsp : " + projectList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String compProjectSurveyList = null;
	if(compProjectSurveyObj != null){
		List<StoreProjectSurveyDTO> projectDTOs  = (List<StoreProjectSurveyDTO>) compProjectSurveyObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(projectDTOs.size() > 0)
                {
                	for (StoreProjectSurveyDTO projectDTO : projectDTOs) {
                        JSONObject projectJSON = new JSONObject();
                        projectJSON.put("name", (projectDTO.getName() == null )?"":projectDTO.getName());
                        projectJSON.put("createdOn", (projectDTO.getCreatedDate()==null )?"":projectDTO.getCreatedDate());
                        projectJSON.put("question", (projectDTO.getQuestion()== null) ?"":projectDTO.getQuestion());
                        projectJSON.put("answer", (projectDTO.getAnswer()==null) ?"":projectDTO.getAnswer());
                        
                        jArray.add(projectJSON);
                    }
                    jObject.put("compProjectSurveyList", jArray);
                    compProjectSurveyList	=	jObject.toString();	
                }
                
            //    // System.out.println("compProjectSurveyList.jsp : " + compProjectList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String compProjectList = null;
	if(compProjectObj != null){
		List<ProjectDTO> projectDTOs  = (List<ProjectDTO>) compProjectObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(projectDTOs.size() > 0)
                {
                	for (ProjectDTO projectDTO : projectDTOs) {
                        JSONObject projectJSON = new JSONObject();
                        projectJSON.put("projectId", (projectDTO.getProjectNumber() == 0 )?"":projectDTO.getProjectNumber());
                        projectJSON.put("projectName", (projectDTO.getProjectName()==null )?"":projectDTO.getProjectName());
                        projectJSON.put("noOfStores", (projectDTO.getNumberOfStores()==0) ?"":projectDTO.getNumberOfStores());
                        projectJSON.put("completionPercentage", (projectDTO.getCompletionPercentage()==null) ?"":projectDTO.getCompletionPercentage());
                        projectJSON.put("createdOn", (projectDTO.getCreatedOn()==null) ?"":projectDTO.getCreatedOn());
                        projectJSON.put("createdBy", (projectDTO.getCreatedBy()==null) ?"":projectDTO.getCreatedBy());
                        projectJSON.put("startDate", (projectDTO.getStartDate()==null) ?"":projectDTO.getStartDate());
                        projectJSON.put("endDate", (projectDTO.getEndDate()==null) ?"":projectDTO.getEndDate());
                        
                   /*      projectJSON.put("instructions", (projectDTO.getInstructions()==null) ?"":projectDTO.getInstructions());
                        projectJSON.put("boxUrl", (projectDTO.getBoxUrl()==null) ?"":projectDTO.getBoxUrl());
                        projectJSON.put("projectType", (projectDTO.getCycleType()==null) ?"":projectDTO.getCycleType());
                        projectJSON.put("boxUrlPublicAccess", (projectDTO.getBoxPublicAccess()==null) ?"":projectDTO.getBoxPublicAccess()); */
                        jArray.add(projectJSON);
                    }
                    jObject.put("compProjectList", jArray);
                    compProjectList	=	jObject.toString();	
                }
                
            //    // System.out.println("compProjectList.jsp : " + compProjectList);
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
                
         //       // System.out.println("projectList.jsp : " + merchantList);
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
                
                // // System.out.println("merchantList.jsp : " + merchandiserList);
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
                
                // // System.out.println("stateList.jsp : " + stateList);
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
	
	String platformModelList = null;
	if(platformModelObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) platformModelObj;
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
                    jObject.put("platformModelList", jArray);
                    platformModelList	=	jObject.toString();	
                }
                
                // System.out.println("platformModelList.jsp : " + modelList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	} 
	
	String assignedList = null;
	if(assignedObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) assignedObj;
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
                    jObject.put("assignedList", jArray);
                    assignedList	=	jObject.toString();	
                }
                
                // System.out.println("assignedList.jsp : " + assignedList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	String availableList = null;
	if(availableObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) availableObj;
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
                    jObject.put("availableList", jArray);
                    availableList	=	jObject.toString();	
                }
                
                // System.out.println("availableList.jsp : " + availableList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	String stateTerrList = null;
	if(stateTerrObj != null){
		List<DropDownDTO> merchantDTOs  = (List<DropDownDTO>) stateTerrObj;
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
                    jObject.put("stateTerrList", jArray);
                    stateTerrList	=	jObject.toString();	
                }
                
                // System.out.println("stateTerrList.jsp : " + stateTerrList);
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
                        merchantJSON.put("merchant", (merchantDTO.getRetailer()==null )?"":merchantDTO.getRetailer());
                        merchantJSON.put("storeName", (merchantDTO.getStoreName()==null )?"":merchantDTO.getStoreName());
                        merchantJSON.put("address", (merchantDTO.getAddress()==null )?"":merchantDTO.getAddress());
                        merchantJSON.put("address2", (merchantDTO.getAddress2()==null )?"":merchantDTO.getAddress2());
                        merchantJSON.put("city", (merchantDTO.getCity()==null )?"":merchantDTO.getCity());
                        merchantJSON.put("stateAbbr", (merchantDTO.getStateAbbr()==null )?"":merchantDTO.getStateAbbr());
                        merchantJSON.put("zip", (merchantDTO.getZip()==null )?"":merchantDTO.getZip());
                        merchantJSON.put("status", (merchantDTO.getStatus()==null )?"":merchantDTO.getStatus());
                        merchantJSON.put("phone", (merchantDTO.getPhone()==null )?"":merchantDTO.getPhone());
                        merchantJSON.put("territory", (merchantDTO.getTerritory()==null )?"":merchantDTO.getTerritory());
                        merchantJSON.put("rep", (merchantDTO.getRepName()==null )?"":merchantDTO.getRepName());
                        merchantJSON.put("territoryStatus", (merchantDTO.getTerritoryStatus() == null  )? "":merchantDTO.getTerritoryStatus());
                        merchantJSON.put("dm", (merchantDTO.getDm() == null  )? "":merchantDTO.getDm());
                        merchantJSON.put("rm", (merchantDTO.getRm() == null  )? "":merchantDTO.getRm());
                        merchantJSON.put("stateName", (merchantDTO.getState() == null  )? "":merchantDTO.getState());
                        merchantJSON.put("rating", (merchantDTO.getRating() == null  )? "":merchantDTO.getRating());
                        merchantJSON.put("storeNumber", (merchantDTO.getStoreNumber() == null  )? "":merchantDTO.getStoreNumber());
                    	merchantJSON.put("merchantId", (merchantDTO.getMerchantId() == 0 )?"":merchantDTO.getMerchantId());
                      	merchantJSON.put("territoryId", (merchantDTO.getTerritoryId() == 0 )?"":merchantDTO.getTerritoryId());
                      	merchantJSON.put("stateId", (merchantDTO.getStateId() == 0 )?"":merchantDTO.getStateId());
                      	merchantJSON.put("lat", (merchantDTO.getLatitude() == null )?"":merchantDTO.getLatitude());
                      	merchantJSON.put("long", (merchantDTO.getLongitude() == null )?"":merchantDTO.getLongitude());
                        merchantJSON.put("storeType", (merchantDTO.getStoreType() == null )?"":merchantDTO.getStoreType());
                        jArray.add(merchantJSON);

                    }
                    jObject.put("storeList", jArray);
                    storeList	=	jObject.toString();	
                }
                
                // System.out.println("storeList.jsp 2 : " + storeList);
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
	"merchantList":<%= merchantList %>,
	"merchandiserList":<%= merchandiserList %>,
	"stateList":<%= stateList %>,
	"territoryList":<%= territoryList %>,
	"territoryStatusList":<%= territoryStatusList %>,
	"platformList":<%= platformList %>,
	"modelList":<%= modelList %>,
	"platformModelList":<%= platformModelList %>,
	"assignedList":<%= assignedList %>,
	"availableList":<%= availableList %>,
	"stateTerrList":<%= stateTerrList %>,
	"spaceDescList":<%= spaceDescList %>,
	"customerTypeList":<%= customerTypeList %>,
	"endCapSizeList":<%= endCapSizeList %>,
	"endCapDescList":<%= endCapDescList %>,
	"storeTypeList":<%= storeTypeList %>,
	"cityList":<%= cityList %>,
	"storeList" : <%= storeList %>,
	"projectList":<%= projectList %>,
	"assignedStoreList" : <%= assignStoreList %>,
	"uiPropertiesList" : <%= uiPropertiesList %>,
	"uploadStatusValuesList" : <%= uploadStatusValuesList %>,
	"modelTable" : <%= modelTable %>,
	"merchantTable" : <%= merchantTable %>,
	"uploadedReportInfoList" : <%= uploadedReportInfoList %>,
	"storeViewList" : <%= storeViewList %>,
	"storeCommentList" : <%= storeCommentList %>,
	"interactiveStoreList" : <%= interactiveStoreList %>,
	"traitsStoreList" : <%= traitsStoreList %>,
	"completedVistsStoreList" : <%= completedVistsStoreList %>,
	"upcomingVistsStoreList" : <%= upcomingVistsStoreList %>,
	"geoTraitsStoreList" : <%= geoTraitsStoreList %>,
	"intTraitsStoreList" : <%= intTraitsStoreList %>,
	"compProjectList" : <%= compProjectList %>,
	"compProjectSurveyList" : <%= compProjectSurveyList %>
}
