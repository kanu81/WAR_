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
		List<String> surveyDTOs  = (List<String>) respObj;
	JSONObject jObject = new JSONObject();
    try {
            JSONArray jArray = new JSONArray();
            int i = 0; 
            for (String surveyName : surveyDTOs) {
                JSONObject surveyJSON = new JSONObject();
                surveyJSON.put("name", surveyName);
                jArray.add(surveyJSON);
            }
            jObject.put("surveyList", jArray);
            msg	=	jObject.toString();
        //    System.out.println("usedSurveyList.jsp : " + msg);
    } catch (JSONException jse) {
        //jse.printStacktrace();
    }}
%>
{
	"success":true,	
	"msg":<%= msg %>	
}