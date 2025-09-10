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
		List<String> nameList  = (List<String>) respObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                for (String name : nameList) {
                    JSONObject surveyJSON = new JSONObject();
                    String[] dms = name.split(":`:");
                    surveyJSON.put("name", (dms[0]));
                    surveyJSON.put("id", (dms[1]));
                    jArray.add(surveyJSON);
                }
                jObject.put("list", jArray);
                msg	=	jObject.toString();
                // System.out.println("getDMList.jsp : " + msg);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"msg":<%= msg %>	
}