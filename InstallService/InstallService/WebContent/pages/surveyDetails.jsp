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
		SurveyDTO surveyDTO = (SurveyDTO) respObj;
		JSONObject jObject = new JSONObject();
		
        try {
        		if(surveyDTO!=null)
        		{
        			jObject.put("id", surveyDTO.getId());
            		jObject.put("surveyName", surveyDTO.getName());
            		jObject.put("startDate", surveyDTO.getCreatedDate());
            		jObject.put("endDate", surveyDTO.getActiveUntilDate());
            		jObject.put("templateName", surveyDTO.getTemplateName());
            		jObject.put("templateId", surveyDTO.getTemplateId());
            		jObject.put("comments", surveyDTO.getComments());
            		jObject.put("dmEnabled", surveyDTO.getDmCheck());
            		msg	=	jObject.toString();
        		}
        		
               // System.out.println("surveyDetails.jsp : " + msg);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"msg":<%= msg %>	
}