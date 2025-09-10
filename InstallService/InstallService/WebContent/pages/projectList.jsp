<%@ page import="com.es.surfbi.dto.*" %>
<%@ page import="java.util.*" %>
<%@ page import="net.sf.json.JSONObject" %>
<%@ page import="net.sf.json.JSONArray" %>
<%@ page import="net.sf.json.JSONException" %>

<%
	Object respObj 			=	request.getAttribute("projectList");
	Object merchantListObj 			=	request.getAttribute("merchantList");
	Object merchandierListObj 			=	request.getAttribute("merchandiserList");
	Object InProgress 			= (Integer)	request.getAttribute("InProgress");
	Object ScheduledToRun 			= (Integer)	request.getAttribute("ScheduledToRun");
	Object Closed 			= (Integer)	request.getAttribute("Closed");
	Object displaySos 			= (String)	request.getAttribute("displaySos");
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
                        projectJSON.put("modifiedBy", (projectDTO.getModifiedBy()==null) ?projectDTO.getCreatedBy():projectDTO.getModifiedBy());
                        projectJSON.put("startDate", (projectDTO.getStartDate()==null) ?"":projectDTO.getStartDate());
                        projectJSON.put("endDate", (projectDTO.getEndDate()==null) ?"":projectDTO.getEndDate());
                        projectJSON.put("status", (projectDTO.getStatus()==null) ?"":projectDTO.getStatus());
                        projectJSON.put("instructions", (projectDTO.getInstructions()==null) ?"":projectDTO.getInstructions());
                        projectJSON.put("boxUrl", (projectDTO.getBoxUrl()==null) ?"":projectDTO.getBoxUrl());
                        projectJSON.put("projectType", (projectDTO.getCycleType()==null) ?"":projectDTO.getCycleType());
                        projectJSON.put("boxUrlPublicAccess", (projectDTO.getBoxPublicAccess()==null) ?"":projectDTO.getBoxPublicAccess());
                        jArray.add(projectJSON);
                    }
                    jObject.put("projectList", jArray);
                    projectList	=	jObject.toString();	
                }
                
                // // System.out.println("projectList.jsp : " + projectList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	String merchantList = null;
	if(merchantListObj != null){
		List<MerchantDTO> merchantDTOs  = (List<MerchantDTO>) merchantListObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchantDTOs.size() > 0)
                {
                	for (MerchantDTO merchantDTO : merchantDTOs) {
                        JSONObject merchantJSON = new JSONObject();
                        merchantJSON.put("id", (merchantDTO.getMerchantId() == 0 )?"":merchantDTO.getMerchantId());
                        merchantJSON.put("value", (merchantDTO.getMerchantName()==null )?"":merchantDTO.getMerchantName());
                       jArray.add(merchantJSON);
                    }
                    jObject.put("merchantList", jArray);
                    merchantList	=	jObject.toString();	
                }
                
                // // System.out.println("projectList.jsp : " + merchantList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String merchandiserList = null;
	if(merchandierListObj != null){
		List<MerchandiserDTO> merchandiserDTOs  = (List<MerchandiserDTO>) merchandierListObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(merchandiserDTOs.size() > 0)
                {
                	for (MerchandiserDTO merchandiserDTO : merchandiserDTOs) {
                        JSONObject merchandiserJSON = new JSONObject();
                        merchandiserJSON.put("id", (merchandiserDTO.getMerchandiserId() == 0 )?"":merchandiserDTO.getMerchandiserId());
                        merchandiserJSON.put("value", (merchandiserDTO.getMerchandiserName()==null )?"":merchandiserDTO.getMerchandiserName());
                       jArray.add(merchandiserJSON);
                    }
                    jObject.put("merchandiserList", jArray);
                    merchandiserList	=	jObject.toString();	
                }
                
                // System.out.println("projectList.jsp : " + merchandiserList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"projectList":<%= projectList %>,
	"merchantList":<%= merchantList %>,
	"merchandiserList":<%= merchandiserList %>,
	"progress":<%= InProgress %>,
	"scheduledToRun":<%= ScheduledToRun %>,
	"closed":<%= Closed %>,
	"displaySos":"<%= displaySos %>"
}