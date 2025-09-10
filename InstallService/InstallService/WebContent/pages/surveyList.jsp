<%@ page import="com.es.surfbi.dto.*" %>
<%@ page import="java.util.*" %>
<%@ page import="net.sf.json.JSONObject" %>
<%@ page import="net.sf.json.JSONArray" %>
<%@ page import="net.sf.json.JSONException" %>

<%
	Object respObj 			=	request.getAttribute("success");
	String userName 		=	(String)request.getAttribute("userName");
		
	String msg = "hello.....";
	if(respObj != null){
		List<SurveyDTO> surveyDTOs  = (List<SurveyDTO>) respObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                for (SurveyDTO surveyDTO : surveyDTOs) {
                    JSONObject surveyJSON = new JSONObject();
                    surveyJSON.put("activeUntiDate", (surveyDTO.getActiveUntilDate()==null)?"":surveyDTO.getActiveUntilDate());
                    surveyJSON.put("createdDate", (surveyDTO.getCreatedDate()==null)?"":surveyDTO.getCreatedDate());
                    surveyJSON.put("startDate", (surveyDTO.getStartDate()==null)?"":surveyDTO.getStartDate());
                    surveyJSON.put("name", (surveyDTO.getName()==null)?"":surveyDTO.getName());
                    surveyJSON.put("responses", (surveyDTO.getResponses()==null)?"":surveyDTO.getResponses());
                    surveyJSON.put("status", (surveyDTO.getStatus()==null)?"":surveyDTO.getStatus());
                    surveyJSON.put("id", (surveyDTO.getId()==null)?"":surveyDTO.getId());
                    surveyJSON.put("surveyActiveCount", (surveyDTO.getSurvyeActiveCount()==null)?"":surveyDTO.getSurvyeActiveCount());
                    surveyJSON.put("surveyPublishCount", (surveyDTO.getSurveyPublishCount()==null)?"":surveyDTO.getSurveyPublishCount());
                    surveyJSON.put("projectUsedCount", (surveyDTO.getUsedInProjectCount()== null)?"0": surveyDTO.getUsedInProjectCount());
                    surveyJSON.put("modifiedBy", (surveyDTO.getModifiedBy() == null)?"":surveyDTO.getModifiedBy());
                    jArray.add(surveyJSON);
                }
                jObject.put("surveyList", jArray);
                msg	=	jObject.toString();
              //  System.out.println("surveyList.jsp : " + msg);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"msg":<%= msg %>	
}