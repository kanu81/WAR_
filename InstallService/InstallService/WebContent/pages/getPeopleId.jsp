<%@ page import="com.es.surfbi.dto.*" %>
<%@ page import="java.util.*" %>
<%@ page import="net.sf.json.JSONObject" %>
<%@ page import="net.sf.json.JSONArray" %>
<%@ page import="net.sf.json.JSONException" %>

<%
	Object respObj 			=	request.getAttribute("success");
	Object errObj 			=	request.getAttribute("error");
	String userName 		=	(String)request.getAttribute("userName");
	String message 		=	(String)request.getAttribute("message");
		
	String msg = "hello.....";
	if(respObj != null){
		Integer peopleId  = (Integer) respObj;
		String error = (String) errObj;
		JSONObject jObject = new JSONObject();
        try {
        		jObject.put("id", peopleId);
        		jObject.put("error", errObj);
        		jObject.put("message", message);
                msg	=	jObject.toString();
                System.out.println("getPeopleId.jsp : " + msg);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"msg":<%= msg %>	
}