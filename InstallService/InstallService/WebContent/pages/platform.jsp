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
		List<String> platforms  = (List<String>) respObj; 
		JSONObject jObject = new JSONObject();
        try {
        	 	//jObject.put("usedInSurvey", "Y");
                JSONArray jArray = new JSONArray();
                int i = 0; 
                for (String platform : platforms) {
                    JSONObject surveyJSON = new JSONObject();
                    surveyJSON.put("platform", (platform==null)?"":platform);
                   jArray.add(surveyJSON);
                }
                jObject.put("platforms", jArray);
                msg	=	jObject.toString();
                // System.out.println("platform.jsp : " + msg);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"msg":<%= msg %>	
}